package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QQn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53595QQn {
    public static final C53595QQn A03;
    public float A00;
    public int A01;
    public int A02;

    static {
        C53595QQn c53595QQn = new C53595QQn();
        c53595QQn.A00 = -1.0f;
        c53595QQn.A02 = 17;
        c53595QQn.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53595QQn;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53595QQn) {
                C53595QQn c53595QQn = (C53595QQn) obj;
                if (Float.compare(this.A00, c53595QQn.A00) != 0 || this.A02 != c53595QQn.A02 || this.A01 != c53595QQn.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.A00) * 31) + this.A02) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LineHeightStyle(alignment=");
        sbA0k.append((Object) QQT.A00(this.A00));
        sbA0k.append(", trim=");
        int i = this.A02;
        sbA0k.append((Object) (i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid"));
        sbA0k.append(",mode=");
        sbA0k.append((Object) AbstractC10760Rg.A0R("Mode(value=", ')', this.A01));
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
