import flet as ft

# This file provides a simple utility function for showing snack bar messages.
# This avoids code duplication across different page files.

def show_snack(page: ft.Page, msg: str):
    """
    Displays a snack bar with a message.
    """
    page.snack_bar = ft.SnackBar(ft.Text(msg))
    page.snack_bar.open = True
    page.update()
