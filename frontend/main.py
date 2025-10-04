import flet as ft
from pages.login_page import LoginPage
from pages.register_page import RegisterPage
from pages.dashboard_page import DashboardPage
from utils.snack import show_snack

# This is the main entry point for the Flet application.
def main(page: ft.Page):
    """
    Main function to initialize the Flet page and set up routing.
    """
    page.title = "Flet + Spring Boot JWT"
    page.window_width = 480
    page.window_height = 640

    # Handles route changes, dynamically loading the correct page view.
    def route_change(route):
        page.views.clear()
        
        if page.route in ("/", "/login"):
            page.views.append(LoginPage(page))
        elif page.route == "/register":
            page.views.append(RegisterPage(page))
        elif page.route == "/dashboard":
            page.views.append(DashboardPage(page))
        
        page.update()

    # Handles view popping, allowing navigation back.
    def view_pop(view):
        page.go(page.views[-1].route)
        
    page.on_route_change = route_change
    page.on_view_pop = view_pop
    
    # Check for an existing token and redirect to dashboard if found.
    # This provides a better user experience for returning users.
    if page.client_storage.get("jwt_token"):
        page.go("/dashboard")
    else:
        page.go(page.route)


if __name__ == "__main__":
    ft.app(target=main,view=ft.WEB_BROWSER)
