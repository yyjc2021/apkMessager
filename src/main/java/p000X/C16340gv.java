package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.0gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16340gv {
    public C0XS A00;
    public String A01;
    public String A02;
    public WeakReference A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C16340gv) {
                C16340gv c16340gv = (C16340gv) obj;
                if (!C24750yX.areEqual(this.A03, c16340gv.A03) || !C24750yX.areEqual(this.A02, c16340gv.A02) || !C24750yX.areEqual(this.A01, c16340gv.A01) || this.A00 != c16340gv.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, this.A03.hashCode() * 31)) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NewShareableFileParams(context=");
        sbA0k.append(this.A03);
        sbA0k.append(", fileName=");
        sbA0k.append(this.A02);
        sbA0k.append(", extension=");
        sbA0k.append(this.A01);
        sbA0k.append(", storagePath=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
