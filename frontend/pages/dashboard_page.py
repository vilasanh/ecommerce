import flet as ft
from api.auth_api import get_profile_api
from utils.snack import show_snack
from utils.storage import get_token, clear_token

def DashboardPage(page: ft.Page):
    """
    Creates the Flet View for the dashboard page.
    """
    token = get_token(page)
    if not token:
        page.go("/login")
        return ft.View() # Return an empty view to prevent errors

    profile = get_profile_api(page)
    if not profile:
        page.go("/login")
        return ft.View() # Return an empty view to prevent errors

    # Handles the logout action.
    def do_logout(e=None):
        clear_token(page)
        page.session.clear()
        page.go("/login")
    
    return ft.View(
        "/dashboard",
        [
            ft.AppBar(title=ft.Text("Dashboard"), actions=[ft.TextButton("Logout", on_click=do_logout)]),
            ft.Column(
                [
                    ft.Text(f"สวัสดี {profile['name']}", size=20),
                    ft.Text(f"Email: {profile['email']}"),
                    ft.ElevatedButton("Logout", on_click=do_logout)
                ],
                spacing=20,
            )
        ],
    )
