package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.Gnm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35227Gnm implements InterfaceC89444Fd {
    public C0X0 A00;

    @Override // p000X.InterfaceC89444Fd
    public Fragment Akg() {
        return this.A00.A0a(C18M.A00(87));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C35227Gnm) && C24750yX.areEqual(this.A00, ((C35227Gnm) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C0X0 c0x0 = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InlineHomeDrawerFragmentLocator(fragmentManager=");
        return AnonymousClass001.A0a(c0x0, sbA0k);
    }
}
