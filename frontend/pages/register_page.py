import flet as ft
from api.auth_api import register_api
from utils.snack import show_snack

def RegisterPage(page: ft.Page):
    """
    Creates the Flet View for the registration page.
    """
    name = ft.TextField(label="Name", width=380)
    email = ft.TextField(label="Email", width=380)
    password = ft.TextField(label="Password", password=True, can_reveal_password=True, width=380)

    # Handles the registration action.
    def do_register(e):
        if register_api(name.value, email.value, password.value):
            show_snack(page, "Register success! Please login.")
            page.go("/login")

    return ft.View(
        "/register",
        [
            ft.AppBar(title=ft.Text("Register")),
            ft.Column(
                [
                    ft.Text("สมัครสมาชิกใหม่", size=20),
                    name,
                    email,
                    password,
                    ft.Row(
                        [
                            ft.ElevatedButton("Register", on_click=do_register),
                            ft.TextButton("Back to Login", on_click=lambda e: page.go("/login"))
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
