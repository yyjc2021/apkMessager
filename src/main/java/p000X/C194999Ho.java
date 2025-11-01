package p000X;

import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.9Ho */
/* loaded from: classes5.dex */
public final class C194999Ho extends C0JW {

    /* renamed from: $t */
    public final int f674$t;
    public int A00;
    public Object A01;
    public Object A02;

    public C194999Ho(Integer num) {
        this.f674$t = 4;
        C24750yX.A0G(num, 1);
        this.A02 = num;
        this.A01 = null;
        this.A00 = 0;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C194999Ho) && ((C194999Ho) obj).f674$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C194999Ho c194999Ho;
        C194999Ho c194999Ho2;
        Object obj2;
        Object obj3;
        C194999Ho c194999Ho3;
        switch (this.f674$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                c194999Ho = (C194999Ho) obj;
                if (this.A00 != c194999Ho.A00 || !C24750yX.areEqual(this.A02, c194999Ho.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c194999Ho.A01;
                return !C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                c194999Ho2 = (C194999Ho) obj;
                if (this.A00 != c194999Ho2.A00 || !C24750yX.areEqual(this.A01, c194999Ho2.A01)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c194999Ho2.A02;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                c194999Ho = (C194999Ho) obj;
                if (this.A02 != c194999Ho.A02 || this.A00 != c194999Ho.A00) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c194999Ho.A01;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                c194999Ho3 = (C194999Ho) obj;
                if (this.A02 != c194999Ho3.A02) {
                    return false;
                }
                return this.A00 != c194999Ho3.A00;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                c194999Ho3 = (C194999Ho) obj;
                if (this.A02 != c194999Ho3.A02 || !C24750yX.areEqual(this.A01, c194999Ho3.A01)) {
                    return false;
                }
                if (this.A00 != c194999Ho3.A00) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A00(5, obj)) {
                    return false;
                }
                C194999Ho c194999Ho4 = (C194999Ho) obj;
                return C24750yX.areEqual(this.A01, c194999Ho4.A01) && this.A02 == c194999Ho4.A02;
            case 6:
                if (this == obj) {
                    return true;
                }
                if (!A00(6, obj)) {
                    return false;
                }
                c194999Ho2 = (C194999Ho) obj;
                if (this.A00 != c194999Ho2.A00) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c194999Ho2.A02;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0084 A[PHI: r1 r3
      0x0084: PHI (r1v27 java.lang.Object) = (r1v3 java.lang.Object), (r1v30 java.lang.Object) binds: [B:56:0x0078, B:52:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r3v6 int) = (r3v0 int), (r3v9 int) binds: [B:56:0x0078, B:52:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA03;
        Object obj;
        String str;
        int iHashCode;
        switch (this.f674$t) {
            case 0:
                iA03 = AnonymousClass002.A03(this.A02, this.A00 * 31);
                obj = this.A01;
                iHashCode = obj == null ? 0 : obj.hashCode();
                return iA03 + iHashCode;
            case 1:
                iA03 = AnonymousClass002.A03(this.A01, this.A00 * 31);
                obj = this.A02;
                return iA03 + iHashCode;
            case 2:
                iA03 = (C18N.A06(this.A02) + this.A00) * 31;
                obj = this.A01;
                if (obj == null) {
                }
                return iA03 + iHashCode;
            case 3:
                return (C18N.A06(this.A02) + this.A00) * 31;
            case 4:
                int iA01 = AnonymousClass001.A01(this.A02);
                iA03 = ((((1 != iA01 ? "PEER_ENTERING" : "IDLE").hashCode() + iA01) * 31) + AnonymousClass001.A00(this.A01)) * 31;
                iHashCode = this.A00;
                return iA03 + iHashCode;
            case 5:
                iA03 = C18N.A06(this.A01);
                int iA012 = AnonymousClass001.A01(this.A02);
                switch (iA012) {
                    case 1:
                        str = "FLOATING";
                        break;
                    case 2:
                        str = "GRID";
                        break;
                    default:
                        str = "NONE";
                        break;
                }
                iHashCode = str.hashCode() + iA012;
                return iA03 + iHashCode;
            case 6:
                iA03 = this.A00 * 31;
                obj = this.A02;
                if (obj == null) {
                }
                return iA03 + iHashCode;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        if (7 - this.f674$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MwaLeaseMetadata(leaseId=");
        sbA0k.append(this.A02);
        sbA0k.append(C18M.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public C194999Ho(InterfaceC44399Kw2 interfaceC44399Kw2, UUID uuid, int i) {
        this.f674$t = 7;
        C24750yX.A0G(uuid, 1);
        this.A02 = uuid;
        this.A00 = i;
        this.A01 = interfaceC44399Kw2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C194999Ho(Integer num, int i) {
        EnumC78663l7 enumC78663l7;
        this.f674$t = 6;
        this.A00 = i;
        this.A02 = num;
        if (i != 2) {
            if (i != 7) {
                if (i != 4) {
                    if (i != 5) {
                        enumC78663l7 = null;
                    } else {
                        enumC78663l7 = EnumC78663l7.A07;
                    }
                } else {
                    enumC78663l7 = EnumC78663l7.A10;
                }
            } else if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 2000) {
                    enumC78663l7 = EnumC78663l7.A14;
                } else if (iIntValue == 2009) {
                    enumC78663l7 = EnumC78663l7.A17;
                }
            } else {
                enumC78663l7 = EnumC78663l7.A0k;
            }
        } else {
            enumC78663l7 = EnumC78663l7.A0y;
        }
        this.A01 = enumC78663l7;
    }

    public C194999Ho(EnumC34131dQ enumC34131dQ, int i) {
        this.f674$t = 2;
        this.A02 = enumC34131dQ;
        this.A00 = i;
        this.A01 = null;
    }

    public C194999Ho(Integer num, List list) {
        this.f674$t = 5;
        C24750yX.A0G(num, 2);
        this.A01 = list;
        this.A02 = num;
        this.A00 = list.size() + (AbstractC93744aC.A1X(num, C0RG.A00) ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C194999Ho(EnumC34131dQ enumC34131dQ, CharSequence charSequence, DefaultConstructorMarker defaultConstructorMarker, int i, int i2, int i3) {
        this(enumC34131dQ, i);
        this.f674$t = 2;
    }

    public C194999Ho(BTF btf, LinkedHashMap linkedHashMap, int i) {
        this.f674$t = 0;
        this.A00 = i;
        this.A02 = linkedHashMap;
        this.A01 = btf;
    }

    public C194999Ho(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, int i) {
        this.f674$t = 1;
        this.A00 = i;
        this.A01 = linkedHashMap;
        this.A02 = linkedHashMap2;
    }
}
