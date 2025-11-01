package p000X;

import java.util.List;

/* renamed from: X.9I4 */
/* loaded from: classes5.dex */
public final class C9I4 extends C0JW implements InterfaceC21880Abz {
    public InterfaceC22286Aj6 A00;
    public InterfaceC22286Aj6 A01;
    public Boolean A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9I4) {
                C9I4 c9i4 = (C9I4) obj;
                if (!C24750yX.areEqual(this.A03, c9i4.A03) || !C24750yX.areEqual(this.A00, c9i4.A00) || !C24750yX.areEqual(this.A01, c9i4.A01) || !C24750yX.areEqual(this.A02, c9i4.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A00, C18N.A06(this.A03)) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HaloDrawerPagerViewState(activePlugins=");
        sbA0k.append(this.A03);
        sbA0k.append(", currentPlugin=");
        sbA0k.append(this.A00);
        sbA0k.append(", previousPlugin=");
        sbA0k.append(this.A01);
        sbA0k.append(", goingForward=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
