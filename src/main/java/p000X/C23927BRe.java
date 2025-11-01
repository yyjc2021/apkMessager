package p000X;

/* renamed from: X.BRe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23927BRe extends C0JW {

    /* renamed from: $t */
    public final int f1061$t;
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C23927BRe(String str, int i, String str2, String str3, boolean z) {
        this.f1061$t = i;
        if (i != 0) {
            C24750yX.A0G(str, 1);
            this.A02 = str;
            this.A00 = str2;
            this.A01 = str3;
        } else {
            AbstractC93764aE.A0j(1, str, str2, str3);
            this.A01 = str;
            this.A02 = str2;
            this.A00 = str3;
        }
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this.f1061$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23927BRe)) {
            return false;
        }
        C23927BRe c23927BRe = (C23927BRe) obj;
        return c23927BRe.f1061$t == 0 && C24750yX.areEqual(this.A01, c23927BRe.A01) && C24750yX.areEqual(this.A02, c23927BRe.A02) && C24750yX.areEqual(this.A00, c23927BRe.A00) && this.A03 == c23927BRe.A03;
    }

    public int hashCode() {
        if (this.f1061$t != 0) {
            return super.hashCode();
        }
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01))), this.A03);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23927BRe(String str, String str2, String str3) {
        this(str, 1, str2, str3, false);
        this.f1061$t = 1;
    }
}
