package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.BSt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23956BSt extends C0JW {

    /* renamed from: $t */
    public final int f1091$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23956BSt(int i) {
        this.f1091$t = i;
        int i2 = 1 - i != 0 ? 2 : 1;
        this.f1091$t = i2;
        this((EnumC25995CMp) null, CMG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, (String) null, (String) null, (String) null, i2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        String str;
        String str2;
        int i;
        switch (this.f1091$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23956BSt)) {
                    return false;
                }
                C23956BSt c23956BSt = (C23956BSt) obj;
                if (c23956BSt.f1091$t != 0 || this.A00 != c23956BSt.A00 || !C24750yX.areEqual(this.A04, c23956BSt.A04) || !C24750yX.areEqual(this.A01, c23956BSt.A01) || this.A05 != c23956BSt.A05 || !C24750yX.areEqual(this.A03, c23956BSt.A03)) {
                    return false;
                }
                str = this.A02;
                str2 = c23956BSt.A02;
                return !C24750yX.areEqual(str, str2);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (obj instanceof C23956BSt) {
                    return false;
                }
                C23956BSt c23956BSt2 = (C23956BSt) obj;
                if (c23956BSt2.f1091$t != i || this.A01 != c23956BSt2.A01 || this.A00 != c23956BSt2.A00 || !C24750yX.areEqual(this.A03, c23956BSt2.A03) || !C24750yX.areEqual(this.A02, c23956BSt2.A02) || this.A05 != c23956BSt2.A05) {
                    return false;
                }
                str = this.A04;
                str2 = c23956BSt2.A04;
                if (!C24750yX.areEqual(str, str2)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof C23956BSt) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        String str;
        switch (this.f1091$t) {
            case 0:
                iA01 = (AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A04, AnonymousClass001.A00(this.A00) * 31)), this.A05) + C18P.A05(this.A03)) * 31;
                str = this.A02;
                break;
            case 1:
            case 2:
                iA01 = AbstractC56782gY.A01((((((C18N.A06(this.A01) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31, this.A05);
                str = this.A04;
                break;
            default:
                return super.hashCode();
        }
        return iA01 + AbstractC93734aB.A04(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23956BSt(EnumC25995CMp enumC25995CMp, CMG cmg, String str, String str2, String str3, int i, int i2) {
        boolean z;
        String str4;
        int i3;
        String str5 = str2;
        String str6 = str;
        EnumC25995CMp enumC25995CMp2 = enumC25995CMp;
        CMG cmg2 = cmg;
        this.f1091$t = i2;
        int i4 = i & 1;
        if (1 - i2 != 0) {
            cmg2 = i4 != 0 ? CMG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : cmg2;
            enumC25995CMp2 = (i & 2) != 0 ? null : enumC25995CMp2;
            str6 = (i & 4) != 0 ? null : str6;
            str5 = (i & 8) != 0 ? null : str5;
            z = false;
            str4 = (i & 32) == 0 ? str3 : null;
            i3 = 2;
        } else {
            cmg2 = i4 != 0 ? CMG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : cmg2;
            enumC25995CMp2 = (i & 2) != 0 ? null : enumC25995CMp2;
            str6 = (i & 4) != 0 ? null : str6;
            str5 = (i & 8) != 0 ? null : str5;
            z = false;
            str4 = (i & 32) == 0 ? str3 : null;
            i3 = 1;
        }
        this(enumC25995CMp2, cmg2, str6, str5, str4, i3, z);
    }

    public C23956BSt(String str, String str2, Function1 function1) {
        this.f1091$t = 0;
        this.A00 = null;
        this.A04 = str;
        this.A01 = function1;
        this.A05 = false;
        this.A03 = str2;
        this.A02 = null;
    }

    public C23956BSt(EnumC25995CMp enumC25995CMp, CMG cmg, String str, String str2, String str3, int i, boolean z) {
        this.f1091$t = i;
        C24750yX.A0G(cmg, 1);
        this.A01 = cmg;
        this.A00 = enumC25995CMp;
        this.A03 = str;
        this.A02 = str2;
        this.A05 = z;
        this.A04 = str3;
    }
}
