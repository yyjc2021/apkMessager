package p000X;

import android.net.Uri;

/* renamed from: X.BSp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23952BSp extends C0JW {

    /* renamed from: $t */
    public final int f1087$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23952BSp(int i) {
        this();
        this.f1087$t = i;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f1087$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23952BSp)) {
                    return false;
                }
                C23952BSp c23952BSp = (C23952BSp) obj;
                if (c23952BSp.f1087$t != 0 || !C24750yX.areEqual(this.A03, c23952BSp.A03) || !C24750yX.areEqual(this.A01, c23952BSp.A01) || !C24750yX.areEqual(this.A04, c23952BSp.A04)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c23952BSp.A02;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23952BSp)) {
                    return false;
                }
                C23952BSp c23952BSp2 = (C23952BSp) obj;
                if (c23952BSp2.f1087$t != 1 || !C24750yX.areEqual(this.A02, c23952BSp2.A02) || !C24750yX.areEqual(this.A01, c23952BSp2.A01) || this.A04 != c23952BSp2.A04 || this.A00 != c23952BSp2.A00) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = c23952BSp2.A03;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA03;
        int iA02;
        switch (this.f1087$t) {
            case 0:
                iA03 = (AnonymousClass002.A03(this.A01, C18N.A06(this.A03)) + AnonymousClass001.A00(this.A04)) * 31;
                iA02 = AbstractC93734aB.A02(this.A02);
                break;
            case 1:
                iA02 = (AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A01, C18N.A06(this.A02))) + this.A00) * 31;
                iA03 = AnonymousClass001.A00(this.A03);
                break;
            default:
                return super.hashCode();
        }
        return iA03 + iA02;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23952BSp(C22645Ap7 c22645Ap7, C22645Ap7 c22645Ap72) {
        this(null, null, c22645Ap7, c22645Ap72);
        this.f1087$t = 0;
    }

    public C23952BSp(Uri uri, Uri uri2, C22645Ap7 c22645Ap7, C22645Ap7 c22645Ap72) {
        this.f1087$t = 0;
        this.A03 = c22645Ap7;
        this.A01 = c22645Ap72;
        this.A04 = uri;
        this.A02 = uri2;
        this.A00 = AbstractC10760Rg.A0Z(c22645Ap7.A0F, c22645Ap72.A0F).hashCode();
    }

    public C23952BSp() {
        this.f1087$t = 1;
        C17700kr c17700kr = C17700kr.A00;
        EnumC39796Iv3 enumC39796Iv3 = EnumC39796Iv3.A02;
        this.f1087$t = 1;
        C24750yX.A0G(c17700kr, 1);
        this.A02 = c17700kr;
        this.A01 = c17700kr;
        this.A04 = enumC39796Iv3;
        this.A00 = 0;
        this.A03 = null;
    }
}
