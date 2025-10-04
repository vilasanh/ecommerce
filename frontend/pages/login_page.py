import flet as ft
from api.auth_api import login_api
from utils.snack import show_snack
from utils.storage import save_token
import logging

def LoginPage(page: ft.Page):
    """
    Creates the Flet View for the login page.
    """
    username = ft.TextField(label="username", width=380)
    password = ft.TextField(label="Password", password=True, can_reveal_password=True, width=380)

    # Handles the login action.
    def do_login(e):
        data = login_api(username.value, password.value)
        logging.debug(f"Login response: {data}")
        if data and "token" in data:
            save_token(page, data["token"])
            page.client_storage.set("jwt_token", data["token"])
            page.client_storage.set("user",
                                    {
                                        "id": data["id"],
                                        "username": data["username"],
                                        "email": data["email"],
                                        "roles": data["roles"]
                                    })
            show_snack(page, "Login success")
            logging.info(f"User {data['username']} logged in.")
            page.go("/dashboard")

    return ft.View(
        "/login",
        [
            ft.AppBar(title=ft.Text("Login")),
            ft.Column(
                [
                    ft.Text("เข้าสู่ระบบ", size=20),
                    username,
                    password,
                    ft.Row(
                        [
                            ft.ElevatedButton("Login", on_click=do_login),
                            ft.TextButton("Register", on_click=lambda e: page.go("/register"))
                        ],
                        alignment="center"
                    )
                ],
                horizontal_alignment="center",
                alignment="center",
                spacing=20,
            ),
        ],
    )
