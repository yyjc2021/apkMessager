package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class BTO extends C0JW {

    /* renamed from: $t */
    public final int f1117$t;
    public Object A00;
    public String A01;
    public final String A02;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTO) && ((BTO) obj).f1117$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        BTO bto;
        Object obj2;
        Object obj3;
        int i5;
        BTO bto2;
        String str;
        String str2;
        Object obj4;
        Object obj5;
        switch (this.f1117$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!A00(i, obj)) {
                    return false;
                }
                BTO bto3 = (BTO) obj;
                return C24750yX.areEqual(this.A01, bto3.A01) && C24750yX.areEqual(this.A02, bto3.A02) && this.A00 == bto3.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (A00(i2, obj)) {
                    return false;
                }
                bto2 = (BTO) obj;
                if (!C24750yX.areEqual(this.A02, bto2.A02)) {
                    return false;
                }
                str = this.A01;
                str2 = bto2.A01;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = bto2.A00;
                return C24750yX.areEqual(obj4, obj5);
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (!A00(i, obj)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i3 = 3;
                if (A00(i3, obj)) {
                    return false;
                }
                bto = (BTO) obj;
                if (!C24750yX.areEqual(this.A00, bto.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bto.A01;
                if (!C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
                obj4 = this.A02;
                obj5 = bto.A02;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (!A00(i, obj)) {
                }
                break;
            case 5:
            case 6:
            default:
                return super.equals(obj);
            case 7:
                if (this == obj) {
                    return true;
                }
                i4 = 7;
                if (A00(i4, obj)) {
                    return false;
                }
                bto2 = (BTO) obj;
                if (!C24750yX.areEqual(this.A01, bto2.A01)) {
                    return false;
                }
                str = this.A02;
                str2 = bto2.A02;
                if (C24750yX.areEqual(str, str2)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i3 = 8;
                if (A00(i3, obj)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i5 = 9;
                if (!A00(i5, obj)) {
                    return false;
                }
                BTO bto4 = (BTO) obj;
                if (!C24750yX.areEqual(this.A02, bto4.A02) || !C24750yX.areEqual(this.A00, bto4.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = bto4.A01;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i4 = 10;
                if (A00(i4, obj)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i5 = 11;
                if (!A00(i5, obj)) {
                }
                break;
            case 12:
                if (this == obj) {
                    return true;
                }
                i2 = 12;
                if (A00(i2, obj)) {
                }
                break;
            case 13:
                if (this == obj) {
                    return true;
                }
                i5 = 13;
                if (!A00(i5, obj)) {
                }
                break;
            case 14:
                if (this == obj) {
                    return true;
                }
                if (!A00(14, obj)) {
                    return false;
                }
                bto = (BTO) obj;
                if (!C24750yX.areEqual(this.A01, bto.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bto.A00;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                obj4 = this.A02;
                obj5 = bto.A02;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 15:
                if (this == obj) {
                    return true;
                }
                i2 = 15;
                if (A00(i2, obj)) {
                }
                break;
            case 16:
                if (this == obj) {
                    return true;
                }
                if (!A00(16, obj)) {
                    return false;
                }
                bto = (BTO) obj;
                if (!C24750yX.areEqual(this.A01, bto.A01) || this.A00 != bto.A00) {
                    return false;
                }
                obj4 = this.A02;
                obj5 = bto.A02;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 17:
                if (this == obj) {
                    return true;
                }
                i2 = 17;
                if (A00(i2, obj)) {
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152 A[PHI: r3
      0x0152: PHI (r3v9 int) = (r3v0 int), (r3v8 int), (r3v10 int) binds: [B:65:0x014a, B:48:0x0091, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA04;
        int iHashCode;
        String str;
        Object obj;
        switch (this.f1117$t) {
            case 0:
                iA04 = AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01));
                iHashCode = this.A00.hashCode();
                return iA04 + iHashCode;
            case 1:
                iA04 = AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02));
                iHashCode = this.A00.hashCode();
                return iA04 + iHashCode;
            case 2:
                iA04 = AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01));
                Integer num = (Integer) this.A00;
                iHashCode = C18Q.A03(num, AbstractC133786Qd.A01(num));
                return iA04 + iHashCode;
            case 3:
                iA04 = AnonymousClass001.A04(this.A01, C18N.A06(this.A00));
                iHashCode = this.A02.hashCode();
                return iA04 + iHashCode;
            case 4:
                iA04 = AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01));
                iHashCode = this.A00.hashCode();
                return iA04 + iHashCode;
            case 5:
            case 6:
            default:
                return super.hashCode();
            case 7:
                iA04 = AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01));
                obj = this.A00;
                iHashCode = obj == null ? obj.hashCode() : 0;
                return iA04 + iHashCode;
            case 8:
                iA04 = AnonymousClass001.A04(this.A01, C18N.A06(this.A00));
                String str2 = this.A02;
                if (str2 != null) {
                    iHashCode = str2.hashCode();
                }
                return iA04 + iHashCode;
            case 9:
            case 13:
                iA04 = AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A02));
                iHashCode = this.A01.hashCode();
                return iA04 + iHashCode;
            case 10:
                iA04 = AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01));
                obj = this.A00;
                if (obj == null) {
                }
                return iA04 + iHashCode;
            case 11:
                iHashCode = (AbstractC93734aB.A03(this.A02) + AnonymousClass001.A00(this.A00)) * 31;
                str = this.A01;
                iA04 = AbstractC93734aB.A04(str);
                return iA04 + iHashCode;
            case 12:
                iHashCode = ((C18P.A05(this.A02) * 31) + C18P.A05(this.A01)) * 31;
                iA04 = AbstractC93734aB.A02(this.A00);
                return iA04 + iHashCode;
            case 14:
                iHashCode = (AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A00)) * 31;
                str = this.A02;
                iA04 = AbstractC93734aB.A04(str);
                return iA04 + iHashCode;
            case 15:
                iHashCode = ((C18P.A05(this.A02) * 31) + C18P.A05(this.A01)) * 31;
                iA04 = AbstractC93734aB.A02(this.A00);
                return iA04 + iHashCode;
            case 16:
                int iA03 = AbstractC93734aB.A03(this.A01);
                int iA01 = AnonymousClass001.A01(this.A00);
                iA04 = AbstractC93754aD.A05(1 != iA01 ? PaymentDetailChangeTypes$Companion.EMAIL : "PHONE", iA01, iA03);
                iHashCode = this.A02.hashCode();
                return iA04 + iHashCode;
            case 17:
                iA04 = AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02));
                byte[] bArr = (byte[]) this.A00;
                if (bArr != null) {
                    iHashCode = Arrays.hashCode(bArr);
                }
                return iA04 + iHashCode;
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f1117$t) {
            case 10:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("GraphQLProductInfo(productId=");
                sbA0k.append(this.A01);
                sbA0k.append(", externalProductId=");
                sbA0k.append(this.A02);
                str = ", offers=";
                break;
            case 11:
            default:
                return super.toString();
            case 12:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("VVPMessageQueueState(activeMessage=");
                sbA0k.append(this.A02);
                sbA0k.append(", lastProcessedMessage=");
                sbA0k.append(this.A01);
                str = ", pendingPlayerMessages=";
                break;
        }
        sbA0k.append(str);
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTO(String str, List list) {
        this(str, "", list);
        this.f1117$t = 9;
    }

    public BTO(Integer num, String str) {
        this.f1117$t = 2;
        C24750yX.A0G(num, 3);
        this.A01 = str;
        this.A02 = ConstantsKt.CAMERA_ID_FRONT;
        this.A00 = num;
    }

    public BTO(Bitmap bitmap, String str, String str2, int i) {
        this.f1117$t = i;
        C24750yX.A0G(str2, 3);
        this.A00 = bitmap;
        this.A01 = str;
        this.A02 = str2;
    }

    public BTO(EnumC35341fo enumC35341fo, String str, String str2) {
        this.f1117$t = 4;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = enumC35341fo;
    }

    public BTO(SY2 sy2, String str, String str2) {
        this.f1117$t = 0;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = sy2;
    }

    public BTO(Uri uri, String str, String str2) {
        this.f1117$t = 1;
        this.A02 = str;
        this.A01 = str2;
        this.A00 = uri;
    }

    public BTO(BRD brd, String str, String str2) {
        this.f1117$t = 8;
        C18P.A1I(brd, str);
        this.A00 = brd;
        this.A01 = str;
        this.A02 = str2;
    }

    public BTO(Integer num, String str, String str2) {
        this.f1117$t = 16;
        C18P.A1I(str, num);
        this.A01 = str;
        this.A00 = num;
        this.A02 = str2;
    }

    public BTO(String str, String str2, Map map) {
        this.f1117$t = 13;
        C18P.A1J(str, str2);
        this.A02 = str;
        this.A00 = map;
        this.A01 = str2;
    }

    public BTO(Long l, String str, String str2) {
        this.f1117$t = 14;
        this.A01 = str;
        this.A00 = l;
        this.A02 = str2;
    }

    public BTO(Object obj, String str, String str2) {
        this.f1117$t = 11;
        this.A02 = str;
        this.A00 = obj;
        this.A01 = str2;
    }

    public BTO(C22571Anq c22571Anq, String str, String str2) {
        this.f1117$t = 10;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = c22571Anq;
    }

    public BTO(String str, String str2, List list) {
        this.f1117$t = 9;
        this.A02 = str;
        this.A00 = list;
        this.A01 = str2;
    }

    public BTO(UserKey userKey, String str, String str2) {
        this.f1117$t = 3;
        this.A00 = userKey;
        this.A01 = str;
        this.A02 = str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTO() {
        this((Object) null, (String) null, (String) null, 12);
        this.f1117$t = 12;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTO(int i) {
        this((Object) null, (String) null, (String) null, 12);
        this.f1117$t = i;
        this.f1117$t = 12;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTO(BRD brd, String str) {
        this(brd, str, (String) null);
        this.f1117$t = 8;
    }

    public BTO(Object obj, String str, String str2, int i) {
        this.f1117$t = i;
        this.A02 = str;
        this.A01 = str2;
        this.A00 = obj;
    }
}
