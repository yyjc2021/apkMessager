package p000X;

import java.util.Iterator;

/* renamed from: X.BSm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23949BSm extends C0JW {

    /* renamed from: $t */
    public final int f1084$t;
    public final Object A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C23949BSm(Object obj, String str, String str2, int i, boolean z) {
        this.f1084$t = i;
        this.A01 = str;
        this.A00 = obj;
        this.A02 = str2;
        this.A03 = z;
    }

    public static C58472je A00(Iterator it) {
        C23949BSm c23949BSm = (C23949BSm) it.next();
        C58472je c58472je = new C58472je(155);
        c58472je.A0A("plugin_type", c23949BSm.A00.toString());
        c58472je.A07("is_enabled", Boolean.valueOf(c23949BSm.A03));
        return c58472je;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C23949BSm c23949BSm;
        String str;
        String str2;
        switch (this.f1084$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23949BSm)) {
                    return false;
                }
                c23949BSm = (C23949BSm) obj;
                if (c23949BSm.f1084$t != 0 || !C24750yX.areEqual(this.A02, c23949BSm.A02)) {
                    return false;
                }
                str = this.A01;
                str2 = c23949BSm.A01;
                if (C24750yX.areEqual(str, str2) || this.A00 != c23949BSm.A00) {
                }
                return this.A03 != c23949BSm.A03;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23949BSm)) {
                    return false;
                }
                c23949BSm = (C23949BSm) obj;
                if (c23949BSm.f1084$t != 1 || !C24750yX.areEqual(this.A01, c23949BSm.A01)) {
                    return false;
                }
                str = this.A02;
                str2 = c23949BSm.A02;
                return C24750yX.areEqual(str, str2) ? false : false;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23949BSm)) {
                    return false;
                }
                c23949BSm = (C23949BSm) obj;
                if (c23949BSm.f1084$t != 2 || !C24750yX.areEqual(this.A01, c23949BSm.A01) || !C24750yX.areEqual(this.A00, c23949BSm.A00) || !C24750yX.areEqual(this.A02, c23949BSm.A02)) {
                    return false;
                }
                if (this.A03 != c23949BSm.A03) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        int iA032;
        Object obj;
        switch (this.f1084$t) {
            case 0:
                iA032 = (AbstractC93734aB.A03(this.A02) + C18P.A05(this.A01)) * 31;
                obj = this.A00;
                iA03 = C18N.A07(obj, iA032);
                return AbstractC93734aB.A00(iA03 * 31, this.A03);
            case 1:
                iA032 = (AbstractC93734aB.A03(this.A01) + C18P.A05(this.A02)) * 31;
                obj = this.A00;
                iA03 = C18N.A07(obj, iA032);
                return AbstractC93734aB.A00(iA03 * 31, this.A03);
            case 2:
                iA03 = ((AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
                return AbstractC93734aB.A00(iA03 * 31, this.A03);
            default:
                return super.hashCode();
        }
    }

    public C23949BSm(CMC cmc, String str, String str2, boolean z) {
        this.f1084$t = 0;
        C18P.A1J(str, cmc);
        this.A02 = str;
        this.A01 = str2;
        this.A00 = cmc;
        this.A03 = z;
    }

    public C23949BSm(CME cme, String str, String str2, boolean z) {
        this.f1084$t = 1;
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A02 = str2;
        this.A00 = cme;
        this.A03 = z;
    }
}
