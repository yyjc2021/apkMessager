package p000X;

/* renamed from: X.Tap, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58677Tap implements InterfaceC56034Rui {
    public int A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
                if (this.A00 != ((C58677Tap) obj).A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC36439HSu.A0r("AndroidPointerIcon(type=", this.A00);
    }
}
