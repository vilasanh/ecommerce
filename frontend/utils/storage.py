import flet as ft

# This file handles all client-side storage operations for the JWT token.

def save_token(page: ft.Page, token: str):
    """
    Saves the JWT token to the client's storage.
    """
    page.client_storage.set("jwt_token", token)

def get_token(page: ft.Page) -> str | None:
    """
    Retrieves the JWT token from the client's storage.
    """
    return page.client_storage.get("jwt_token")

def clear_token(page: ft.Page):
    """
    Removes the JWT token from the client's storage.
    """
    if page.client_storage.contains_key("jwt_token"):
        page.client_storage.remove("jwt_token")
