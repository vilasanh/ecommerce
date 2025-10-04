import requests
from utils.snack import show_snack
import flet as ft

API_URL = "http://localhost:8080/api/user"

# This file contains all the functions for interacting with the authentication API.
# Separating this logic makes it easier to manage and update API endpoints.

def login_api(username: str, password: str):
    """
    Makes a POST request to the login endpoint.
    """
    try:
        r = requests.post(f"{API_URL}/login", json={"username": username, "password": password})
        if r.status_code == 200:
            return r.json()
        else:
            print(f"Login failed: {r.text}")
    except Exception as e:
        print(f"Error: {e}")
    return None

def register_api(username: str, email: str, password: str):
    """
    Makes a POST request to the register endpoint.
    """
    try:
        r = requests.post(f"{API_URL}/register", json={"username": username, "email": email, "password": password})
        if r.status_code == 200:
            return True
        else:
            print(f"Register failed: {r.text}")
    except Exception as e:
        print(f"Error: {e}")
    return False

def get_profile_api(page: ft.Page):
    """
    Makes a GET request to the user profile endpoint with the JWT token.
    """
    token = page.client_storage.get("jwt_token")
    if not token:
        show_snack(page, "No token found, please log in.")
        return None
    try:
        r = requests.get("http://localhost:8080/api/user/me",
                         headers={"Authorization": f"Bearer {token}"})
        if r.status_code == 200:
            return r.json()
        else:
            show_snack(page, "Unauthorized")
    except Exception as e:
        show_snack(page, f"Error: {e}")
    return None
