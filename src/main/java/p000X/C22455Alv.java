package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.Alv */
/* loaded from: classes6.dex */
public final class C22455Alv extends C0JW {

    /* renamed from: $t */
    public final int f927$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22455Alv(int i) {
        this();
        this.f927$t = i;
    }

    public static /* synthetic */ C22455Alv A00(C22455Alv c22455Alv, String str, String str2, List list, List list2, List list3, List list4, int i) {
        List list5 = list4;
        List list6 = list2;
        List list7 = list;
        List list8 = list3;
        String str3 = str2;
        String str4 = str;
        if ((i & 1) != 0) {
            str4 = c22455Alv.A04;
        }
        if ((i & 2) != 0) {
            str3 = c22455Alv.A05;
        }
        if ((i & 4) != 0) {
            list7 = (List) c22455Alv.A02;
        }
        if ((i & 8) != 0) {
            list6 = (List) c22455Alv.A03;
        }
        if ((i & 16) != 0) {
            list8 = (List) c22455Alv.A01;
        }
        if ((i & 32) != 0) {
            list5 = (List) c22455Alv.A00;
        }
        AbstractC93764aE.A0k(2, list7, list6, list8);
        C24750yX.A0G(list5, 5);
        return new C22455Alv(str4, str3, list7, list6, list8, list5);
    }

    public static /* synthetic */ C22455Alv A01(C22455Alv c22455Alv, List list, List list2, int i) {
        return A00(c22455Alv, null, null, null, list, list2, null, i);
    }

    @NeverInline
    public static boolean A02(Iterable iterable, C0WC c0wc) {
        Object value = c0wc.getValue();
        return c0wc.AH4(value, A01((C22455Alv) value, null, AbstractC12100Xa.A0m(iterable), 47));
    }

    @NeverInline
    public static boolean A03(Iterable iterable, C0WC c0wc) {
        Object value = c0wc.getValue();
        return c0wc.AH4(value, A01((C22455Alv) value, AbstractC12100Xa.A0m(iterable), null, 55));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0093 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        int i;
        switch (this.f927$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22455Alv)) {
                    return false;
                }
                C22455Alv c22455Alv = (C22455Alv) obj;
                if (c22455Alv.f927$t != 0 || !C24750yX.areEqual(this.A04, c22455Alv.A04) || !C24750yX.areEqual(this.A05, c22455Alv.A05) || !C24750yX.areEqual(this.A02, c22455Alv.A02) || !C24750yX.areEqual(this.A03, c22455Alv.A03) || !C24750yX.areEqual(this.A01, c22455Alv.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c22455Alv.A00;
                return !C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (obj instanceof C22455Alv) {
                    return false;
                }
                C22455Alv c22455Alv2 = (C22455Alv) obj;
                if (c22455Alv2.f927$t != i || !C24750yX.areEqual(this.A05, c22455Alv2.A05) || !C24750yX.areEqual(this.A01, c22455Alv2.A01) || this.A00 != c22455Alv2.A00 || !C24750yX.areEqual(this.A03, c22455Alv2.A03) || this.A02 != c22455Alv2.A02) {
                    return false;
                }
                obj2 = this.A04;
                obj3 = c22455Alv2.A04;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof C22455Alv) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        switch (this.f927$t) {
            case 0:
                iA03 = AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, ((C18P.A05(this.A04) * 31) + AbstractC93734aB.A04(this.A05)) * 31)));
                iHashCode = this.A00.hashCode();
                break;
            case 1:
            case 2:
                iA03 = AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A05)))));
                iHashCode = this.A04.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iA03 + iHashCode;
    }

    public C22455Alv(Uri uri, Uri uri2, EnumC118355hZ enumC118355hZ, EnumC118355hZ enumC118355hZ2, String str, String str2, int i) {
        this.f927$t = i;
        AbstractC22363AkO.A1U(str, uri, enumC118355hZ, uri2);
        C24750yX.A0G(enumC118355hZ2, 5);
        this.A05 = str;
        this.A01 = uri;
        this.A00 = enumC118355hZ;
        this.A03 = uri2;
        this.A02 = enumC118355hZ2;
        this.A04 = str2;
    }

    public C22455Alv(String str, String str2, List list, List list2, List list3, List list4) {
        this.f927$t = 0;
        this.A04 = str;
        this.A05 = str2;
        this.A02 = list;
        this.A03 = list2;
        this.A01 = list3;
        this.A00 = list4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22455Alv() {
        this.f927$t = 0;
        C17700kr c17700kr = C17700kr.A00;
        this(null, null, c17700kr, c17700kr, c17700kr, c17700kr);
    }
}
