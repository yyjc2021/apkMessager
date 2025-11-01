package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61642qt extends C0JW {

    /* renamed from: $t */
    public final int f95$t;
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;

    public C61642qt(int i) {
        this.f95$t = i;
        this.f95$t = 0;
        this.f95$t = 0;
        this.A06 = null;
        this.A07 = null;
        this.A00 = null;
        this.A05 = null;
        this.A01 = null;
        this.A03 = null;
        this.A04 = null;
        this.A02 = null;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f95$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C61642qt)) {
                    return false;
                }
                C61642qt c61642qt = (C61642qt) obj;
                if (c61642qt.f95$t != 0 || !C24750yX.areEqual(this.A06, c61642qt.A06) || !C24750yX.areEqual(this.A07, c61642qt.A07) || !C24750yX.areEqual(this.A00, c61642qt.A00) || !C24750yX.areEqual(this.A05, c61642qt.A05) || !C24750yX.areEqual(this.A01, c61642qt.A01) || !C24750yX.areEqual(this.A03, c61642qt.A03) || !C24750yX.areEqual(this.A04, c61642qt.A04)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c61642qt.A02;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C61642qt)) {
                    return false;
                }
                C61642qt c61642qt2 = (C61642qt) obj;
                if (c61642qt2.f95$t != 1 || !C24750yX.areEqual(this.A01, c61642qt2.A01) || !C24750yX.areEqual(this.A04, c61642qt2.A04) || !C24750yX.areEqual(this.A00, c61642qt2.A00)) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = c61642qt2.A03;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        Object obj;
        switch (this.f95$t) {
            case 0:
                Object obj2 = this.A06;
                iHashCode = 0;
                int iHashCode3 = (obj2 == null ? 0 : obj2.hashCode()) * 31;
                Object obj3 = this.A07;
                int iHashCode4 = (iHashCode3 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
                Object obj4 = this.A00;
                int iHashCode5 = (iHashCode4 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
                Object obj5 = this.A05;
                int iHashCode6 = (iHashCode5 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
                Object obj6 = this.A01;
                int iHashCode7 = (iHashCode6 + (obj6 == null ? 0 : obj6.hashCode())) * 31;
                Object obj7 = this.A03;
                int iHashCode8 = (iHashCode7 + (obj7 == null ? 0 : obj7.hashCode())) * 31;
                Object obj8 = this.A04;
                iHashCode2 = (iHashCode8 + (obj8 == null ? 0 : obj8.hashCode())) * 31;
                obj = this.A02;
                break;
            case 1:
                iHashCode = 0;
                iHashCode2 = (((C18N.A06(this.A01) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
                obj = this.A03;
                break;
            default:
                return super.hashCode();
        }
        if (obj != null) {
            iHashCode = obj.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public String toString() {
        if (this.f95$t != 0) {
            return super.toString();
        }
        String strA0Z = C24750yX.areEqual(this.A00, true) ? AbstractC10760Rg.A0Z("", "Mobile;") : "";
        if (C24750yX.areEqual(this.A07, true)) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "Wifi;");
        }
        if (C24750yX.areEqual(this.A05, true)) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "Roaming;");
        }
        if (C24750yX.areEqual(this.A06, true)) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "VPN;");
        }
        if (C24750yX.areEqual(this.A01, true)) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "Enterprise;");
        }
        if (C24750yX.areEqual(this.A03, true)) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "Metered;");
        }
        if (C24750yX.areEqual(this.A04, true)) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "Validated;");
        }
        return C24750yX.areEqual(this.A02, true) ? AbstractC10760Rg.A0Z(strA0Z, "Captive;") : strA0Z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C61642qt(Context context) {
        this(context, null, null, null);
        this.f95$t = 1;
    }

    public C61642qt() {
        this.f95$t = 0;
        this.f95$t = 0;
        this.A06 = null;
        this.A07 = null;
        this.A00 = null;
        this.A05 = null;
        this.A01 = null;
        this.A03 = null;
        this.A04 = null;
        this.A02 = null;
    }

    public C61642qt(Context context, InterfaceC12540aG interfaceC12540aG, C4JT c4jt, C4DV c4dv) {
        this.f95$t = 1;
        this.A01 = context;
        this.A04 = interfaceC12540aG;
        this.A00 = c4dv;
        this.A03 = c4jt;
    }
}
