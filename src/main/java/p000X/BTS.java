package p000X;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class BTS extends C0JW {

    /* renamed from: $t */
    public final int f1121$t;
    public Object A00;
    public Object A01;

    public static BSb A00(C0WC c0wc) {
        return (BSb) ((BTS) c0wc.getValue()).A00;
    }

    public static boolean A01(int i, Object obj) {
        return (obj instanceof BTS) && ((BTS) obj).f1121$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:293:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:408:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:410:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:424:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:474:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:477:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        BTS bts;
        int i;
        int i2;
        int i3;
        BTS bts2;
        int i4;
        BTS bts3;
        BTS bts4;
        int i5;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean zAreEqual;
        switch (this.f1121$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A01(0, obj)) {
                    return false;
                }
                bts = (BTS) obj;
                if (this.A00 != bts.A00) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = bts.A01;
                return obj4 != obj5;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A01(i, obj)) {
                    return false;
                }
                bts2 = (BTS) obj;
                if (!C24750yX.areEqual(this.A01, bts2.A01)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = bts2.A00;
                if (obj4 != obj5) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (!A01(i2, obj)) {
                    return false;
                }
                bts4 = (BTS) obj;
                if (this.A01 != bts4.A01) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bts4.A00;
                zAreEqual = C24750yX.areEqual(obj2, obj3);
                return zAreEqual;
            case 3:
                if (this == obj) {
                    return true;
                }
                i3 = 3;
                if (A01(i3, obj)) {
                    return false;
                }
                bts4 = (BTS) obj;
                if (!C24750yX.areEqual(this.A01, bts4.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bts4.A00;
                zAreEqual = C24750yX.areEqual(obj2, obj3);
                if (zAreEqual) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i3 = 4;
                if (A01(i3, obj)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i3 = 5;
                if (A01(i3, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i3 = 6;
                if (A01(i3, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                if (!A01(7, obj)) {
                    return false;
                }
                bts2 = (BTS) obj;
                if (this.A01 != bts2.A01) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = bts2.A00;
                if (obj4 != obj5) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i4 = 8;
                if (!A01(i4, obj)) {
                    return false;
                }
                bts3 = (BTS) obj;
                if (!C24750yX.areEqual(this.A00, bts3.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bts3.A01;
                zAreEqual = C24750yX.areEqual(obj2, obj3);
                if (zAreEqual) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i3 = 9;
                if (A01(i3, obj)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                if (!A01(10, obj)) {
                    return false;
                }
                bts3 = (BTS) obj;
                if (this.A00 != bts3.A00) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bts3.A01;
                zAreEqual = C24750yX.areEqual(obj2, obj3);
                if (zAreEqual) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i3 = 11;
                if (A01(i3, obj)) {
                }
                break;
            case 12:
                if (this == obj) {
                    return true;
                }
                i3 = 12;
                if (A01(i3, obj)) {
                }
                break;
            case 13:
                if (this == obj) {
                    return true;
                }
                i3 = 13;
                if (A01(i3, obj)) {
                }
                break;
            case 14:
                if (this == obj) {
                    return true;
                }
                i3 = 14;
                if (A01(i3, obj)) {
                }
                break;
            case 15:
                if (this == obj) {
                    return true;
                }
                i4 = 15;
                if (!A01(i4, obj)) {
                }
                break;
            case 16:
                if (this == obj) {
                    return true;
                }
                i4 = 16;
                if (!A01(i4, obj)) {
                }
                break;
            case 17:
                if (this == obj) {
                    return true;
                }
                i3 = 17;
                if (A01(i3, obj)) {
                }
                break;
            case 18:
                if (this == obj) {
                    return true;
                }
                i3 = 18;
                if (A01(i3, obj)) {
                }
                break;
            case 19:
                if (this == obj) {
                    return true;
                }
                i4 = 19;
                if (!A01(i4, obj)) {
                }
                break;
            case 20:
                if (this == obj) {
                    return true;
                }
                i2 = 20;
                if (!A01(i2, obj)) {
                }
                break;
            case 21:
                if (this == obj) {
                    return true;
                }
                i3 = 21;
                if (A01(i3, obj)) {
                }
                break;
            case 22:
                if (this == obj) {
                    return true;
                }
                i2 = 22;
                if (!A01(i2, obj)) {
                }
                break;
            case 23:
                if (this == obj) {
                    return true;
                }
                i4 = 23;
                if (!A01(i4, obj)) {
                }
                break;
            case 24:
                if (this == obj) {
                    return true;
                }
                i2 = 24;
                if (!A01(i2, obj)) {
                }
                break;
            case 25:
                if (this == obj) {
                    return true;
                }
                i4 = 25;
                if (!A01(i4, obj)) {
                }
                break;
            case 26:
                if (this == obj) {
                    return true;
                }
                i4 = 26;
                if (!A01(i4, obj)) {
                }
                break;
            case 27:
            default:
                return super.equals(obj);
            case 28:
                if (this == obj) {
                    return true;
                }
                i2 = 28;
                if (!A01(i2, obj)) {
                }
                break;
            case 29:
                if (this == obj) {
                    return true;
                }
                i3 = 29;
                if (A01(i3, obj)) {
                }
                break;
            case 30:
                if (this == obj) {
                    return true;
                }
                i3 = 30;
                if (A01(i3, obj)) {
                }
                break;
            case 31:
                if (this == obj) {
                    return true;
                }
                i3 = 31;
                if (A01(i3, obj)) {
                }
                break;
            case 32:
                if (this == obj) {
                    return true;
                }
                i4 = 32;
                if (!A01(i4, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this == obj) {
                    return true;
                }
                i3 = 33;
                if (A01(i3, obj)) {
                }
                break;
            case 34:
                if (this == obj) {
                    return true;
                }
                i5 = 34;
                if (!A01(i5, obj)) {
                    return false;
                }
                bts = (BTS) obj;
                if (!C24750yX.areEqual(this.A00, bts.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = bts.A01;
                if (obj4 != obj5) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (this == obj) {
                    return true;
                }
                i4 = 35;
                if (!A01(i4, obj)) {
                }
                break;
            case 36:
                if (this == obj) {
                    return true;
                }
                i4 = 36;
                if (!A01(i4, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (this == obj) {
                    return true;
                }
                if (!C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                    return false;
                }
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.primitive.canvas.model.CanvasGradient");
                BTS bts5 = (BTS) obj;
                if (!Arrays.equals((int[]) this.A00, (int[]) bts5.A00)) {
                    return false;
                }
                float[] fArr = (float[]) this.A01;
                Object obj6 = bts5.A01;
                if (fArr == null) {
                    return obj6 == null;
                }
                float[] fArr2 = (float[]) obj6;
                if (fArr2 == null) {
                    return false;
                }
                zAreEqual = Arrays.equals(fArr, fArr2);
                if (zAreEqual) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (this == obj) {
                    return true;
                }
                i4 = 38;
                if (!A01(i4, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (this == obj) {
                    return true;
                }
                i3 = 39;
                if (A01(i3, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this == obj) {
                    return true;
                }
                i5 = 40;
                if (!A01(i5, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this == obj) {
                    return true;
                }
                i3 = 41;
                if (A01(i3, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this == obj) {
                    return true;
                }
                i = 42;
                if (A01(i, obj)) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this == obj) {
                    return true;
                }
                i4 = 43;
                if (!A01(i4, obj)) {
                }
                break;
            case 44:
                if (this == obj) {
                    return true;
                }
                i4 = 44;
                if (!A01(i4, obj)) {
                }
                break;
            case 45:
                if (this == obj) {
                    return true;
                }
                i4 = 45;
                if (!A01(i4, obj)) {
                }
                break;
            case 46:
                if (this == obj) {
                    return true;
                }
                i = 46;
                if (A01(i, obj)) {
                }
                break;
            case 47:
                if (this == obj) {
                    return true;
                }
                i5 = 47;
                if (!A01(i5, obj)) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this == obj) {
                    return true;
                }
                i = 48;
                if (A01(i, obj)) {
                }
                break;
            case 49:
                if (this == obj) {
                    return true;
                }
                i4 = 49;
                if (!A01(i4, obj)) {
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x01b1 A[PHI: r3
      0x01b1: PHI (r3v31 int) = (r3v11 int), (r3v32 int) binds: [B:155:0x019f, B:158:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x024b A[PHI: r1 r3
      0x024b: PHI (r1v116 java.lang.Object) = 
      (r1v2 java.lang.Object)
      (r1v4 java.lang.Object)
      (r1v11 java.lang.Object)
      (r1v13 java.lang.Object)
      (r1v15 java.lang.Object)
      (r1v25 java.lang.Object)
      (r1v32 java.lang.Object)
      (r1v45 java.lang.Object)
      (r1v50 java.lang.Object)
      (r1v52 java.lang.Object)
      (r1v57 java.lang.Object)
      (r1v64 java.lang.Object)
      (r1v66 java.lang.Object)
      (r1v72 java.lang.Object)
      (r1v74 java.lang.Object)
      (r1v76 java.lang.Object)
      (r1v78 java.lang.Object)
      (r1v80 java.lang.Object)
      (r1v82 java.lang.Object)
      (r1v84 java.lang.Object)
      (r1v111 java.lang.Object)
      (r1v115 java.lang.Object)
      (r1v119 java.lang.Object)
     binds: [B:182:0x0243, B:181:0x023a, B:174:0x0215, B:173:0x020c, B:172:0x0203, B:166:0x01d6, B:160:0x01b4, B:151:0x0177, B:148:0x0157, B:147:0x014d, B:145:0x0138, B:138:0x0116, B:137:0x010c, B:135:0x00f6, B:134:0x00ec, B:133:0x00e2, B:132:0x00d8, B:131:0x00ce, B:130:0x00c4, B:129:0x00ba, B:158:0x01af, B:107:0x0049, B:143:0x012f] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r3v35 int) = 
      (r3v0 int)
      (r3v1 int)
      (r3v3 int)
      (r3v4 int)
      (r3v5 int)
      (r3v7 int)
      (r3v9 int)
      (r3v12 int)
      (r3v14 int)
      (r3v15 int)
      (r3v16 int)
      (r3v17 int)
      (r3v18 int)
      (r3v20 int)
      (r3v21 int)
      (r3v22 int)
      (r3v23 int)
      (r3v24 int)
      (r3v25 int)
      (r3v26 int)
      (r3v32 int)
      (r3v34 int)
      (r3v36 int)
     binds: [B:182:0x0243, B:181:0x023a, B:174:0x0215, B:173:0x020c, B:172:0x0203, B:166:0x01d6, B:160:0x01b4, B:151:0x0177, B:148:0x0157, B:147:0x014d, B:145:0x0138, B:138:0x0116, B:137:0x010c, B:135:0x00f6, B:134:0x00ec, B:133:0x00e2, B:132:0x00d8, B:131:0x00ce, B:130:0x00c4, B:129:0x00ba, B:158:0x01af, B:107:0x0049, B:143:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA06;
        Object obj;
        int iA01;
        String strA00;
        int iHashCode;
        Object obj2;
        Integer num;
        String strA002;
        int iA04;
        Object obj3;
        String str;
        String str2;
        switch (this.f1121$t) {
            case 0:
                Integer num2 = (Integer) this.A00;
                iA06 = C18Q.A03(num2, AbstractC47040MbK.A00(num2)) * 31;
                num = (Integer) this.A01;
                strA002 = AbstractC47048MbS.A00(num);
                iHashCode = C18Q.A03(num, strA002);
                return iA06 + iHashCode;
            case 1:
                iA06 = C18N.A06(this.A01);
                num = (Integer) this.A00;
                strA002 = AbstractC26230CZm.A00(num);
                iHashCode = C18Q.A03(num, strA002);
                return iA06 + iHashCode;
            case 2:
                int iA012 = AnonymousClass001.A01(this.A01);
                switch (iA012) {
                    case 1:
                        str2 = "SuppressAndDeferToClose";
                        break;
                    case 2:
                        str2 = "Ineligible";
                        break;
                    default:
                        str2 = "SuppressIndefinitely";
                        break;
                }
                iA04 = AbstractC22353AkE.A04(str2, iA012);
                iA06 = iA04 * 31;
                obj = this.A00;
                return iA06 + iHashCode;
            case 3:
            case 6:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                iHashCode = obj == null ? 0 : obj.hashCode();
                return iA06 + iHashCode;
            case 4:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 5:
            case 9:
            case 20:
            case 22:
            case 30:
                obj3 = this.A01;
                iA06 = iA04 * 31;
                obj = this.A00;
                return iA06 + iHashCode;
            case 7:
                int iA013 = AnonymousClass001.A01(this.A01);
                iA06 = AbstractC22353AkE.A04(1 != iA013 ? "UNREAD" : "ACTIVE_NOW", iA013) * 31;
                iA01 = AnonymousClass001.A01(this.A00);
                strA00 = 1 != iA01 ? "START" : "END";
                iHashCode = AbstractC22353AkE.A04(strA00, iA01);
                return iA06 + iHashCode;
            case 8:
                iHashCode = AnonymousClass001.A00(this.A00) * 31;
                iA06 = AbstractC93734aB.A02(this.A01);
                return iA06 + iHashCode;
            case 10:
                int iA014 = AnonymousClass001.A01(this.A00);
                switch (iA014) {
                    case 1:
                        str = "WIN";
                        break;
                    case 2:
                        str = "LOSE";
                        break;
                    default:
                        str = "IN_PROGRESS";
                        break;
                }
                iA06 = AbstractC22353AkE.A04(str, iA014) * 31;
                obj = this.A01;
                if (obj == null) {
                }
                return iA06 + iHashCode;
            case 11:
                obj3 = this.A01;
                iA04 = obj3 == null ? 0 : obj3.hashCode();
                iA06 = iA04 * 31;
                obj = this.A00;
                return iA06 + iHashCode;
            case 12:
            case 13:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 14:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 15:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 16:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 17:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 18:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                if (obj == null) {
                }
                return iA06 + iHashCode;
            case 19:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 21:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 23:
                iHashCode = AnonymousClass001.A00(this.A00) * 31;
                obj2 = this.A01;
                iA06 = AbstractC93734aB.A02(obj2);
                return iA06 + iHashCode;
            case 24:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 25:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 44:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 27:
            default:
                return super.hashCode();
            case 28:
                int iA015 = AnonymousClass001.A01(this.A01);
                iA04 = AbstractC22353AkE.A04(1 != iA015 ? "TEXT" : "STICKER", iA015);
                iA06 = iA04 * 31;
                obj = this.A00;
                return iA06 + iHashCode;
            case 29:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 31:
                iHashCode = AnonymousClass001.A00(this.A01) * 31;
                obj2 = this.A00;
                iA06 = AbstractC93734aB.A02(obj2);
                return iA06 + iHashCode;
            case 32:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 34:
                iA06 = AnonymousClass001.A00(this.A00) * 31;
                num = (Integer) this.A01;
                strA002 = AbstractC33339Fnu.A00(num);
                iHashCode = C18Q.A03(num, strA002);
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 36:
                iHashCode = AnonymousClass001.A00(this.A00) * 31;
                obj2 = this.A01;
                iA06 = AbstractC93734aB.A02(obj2);
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA06 = Arrays.hashCode((int[]) this.A00) * 31;
                float[] fArr = (float[]) this.A01;
                if (fArr != null) {
                    iHashCode = Arrays.hashCode(fArr);
                }
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA06 = C18N.A06(this.A00);
                iA01 = AnonymousClass001.A01(this.A01);
                switch (iA01) {
                    case 1:
                        strA00 = "ENABLED_AND_CHECKED";
                        break;
                    case 2:
                        strA00 = "DISABLED";
                        break;
                    default:
                        strA00 = "ENABLED";
                        break;
                }
                iHashCode = AbstractC22353AkE.A04(strA00, iA01);
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA06 = C18N.A06(this.A01);
                iA01 = AnonymousClass001.A01(this.A00);
                switch (iA01) {
                    case 1:
                        strA00 = AbstractC50862Ofx.A00(146);
                        break;
                    case 2:
                        strA00 = AbstractC50862Ofx.A00(171);
                        break;
                    default:
                        strA00 = AbstractC50862Ofx.A00(139);
                        break;
                }
                iHashCode = AbstractC22353AkE.A04(strA00, iA01);
                return iA06 + iHashCode;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 45:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
            case 46:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 47:
                iA06 = C18N.A06(this.A00);
                iA01 = AnonymousClass001.A01(this.A01);
                switch (iA01) {
                    case 1:
                        strA00 = "LOADING";
                        break;
                    case 2:
                        strA00 = "LOADED";
                        break;
                    default:
                        strA00 = "INIT";
                        break;
                }
                iHashCode = AbstractC22353AkE.A04(strA00, iA01);
                return iA06 + iHashCode;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                return iA06 + iHashCode;
            case 49:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                return iA06 + iHashCode;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf A[PHI: r1
      0x00bf: PHI (r1v9 java.lang.StringBuilder) = (r1v0 java.lang.StringBuilder), (r1v12 java.lang.StringBuilder) binds: [B:46:0x00a6, B:35:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sbA0k;
        String strA00;
        String str;
        String strA002;
        Object obj;
        switch (this.f1121$t) {
            case 1:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("PromptSessionModel(promptType=");
                sbA0k.append(this.A01);
                sbA0k.append(", promptState=");
                Integer num = (Integer) this.A00;
                strA00 = num != null ? AbstractC26230CZm.A00(num) : StrictModeDI.empty;
                sbA0k.append(strA00);
                return C18P.A0o(sbA0k);
            case 4:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("APISecuredParameters(security=");
                sbA0k.append(this.A01);
                strA002 = ", parms=";
                sbA0k.append(strA002);
                obj = this.A00;
                sbA0k.append(obj);
                return C18P.A0o(sbA0k);
            case 15:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CommunityMember(member=");
                sbA0k.append(this.A00);
                str = ", user=";
                sbA0k.append(str);
                obj = this.A01;
                sbA0k.append(obj);
                return C18P.A0o(sbA0k);
            case 27:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CutoutStickerODMLRefinements(touchedPoint=");
                sbA0k.append(this.A01);
                strA002 = AbstractC56223RyW.A00(18);
                sbA0k.append(strA002);
                obj = this.A00;
                sbA0k.append(obj);
                return C18P.A0o(sbA0k);
            case 31:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("HandlerTrackingData(lifecycleOwner=");
                sbA0k.append(this.A01);
                strA002 = ", lifecycleEventObserver=";
                sbA0k.append(strA002);
                obj = this.A00;
                sbA0k.append(obj);
                return C18P.A0o(sbA0k);
            case 36:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("NotesCustomAudiences(allowList=");
                sbA0k.append(this.A00);
                str = ", blockList=";
                sbA0k.append(str);
                obj = this.A01;
                sbA0k.append(obj);
                return C18P.A0o(sbA0k);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CallControlButtonStateWrapper(callControlButtonModel=");
                sbA0k.append(this.A00);
                sbA0k.append(", callControlsButtonState=");
                Number number = (Number) this.A01;
                if (number != null) {
                    switch (number.intValue()) {
                        case 1:
                            strA00 = "ENABLED_AND_CHECKED";
                            break;
                        case 2:
                            strA00 = "DISABLED";
                            break;
                        default:
                            strA00 = "ENABLED";
                            break;
                    }
                }
                sbA0k.append(strA00);
                return C18P.A0o(sbA0k);
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTS(Integer num, int i) {
        this((i & 1) != 0 ? C0RG.A00 : num, (Long) null);
        this.f1121$t = 10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTS(List list, int i) {
        this.f1121$t = 44;
        C17700kr c17700kr = C17700kr.A00;
        this(c17700kr, (i & 2) != 0 ? c17700kr : list, 44);
    }

    public BTS(EnumC25906CJe enumC25906CJe, EnumMap enumMap) {
        this.f1121$t = 46;
        this.A01 = enumMap;
        this.A00 = enumC25906CJe;
    }

    public BTS(SHX shx, Map map) {
        this.f1121$t = 41;
        this.A01 = map;
        this.A00 = shx;
    }

    public BTS(Uri uri, BQK bqk) {
        this.f1121$t = 43;
        this.A00 = bqk;
        this.A01 = uri;
    }

    public BTS(C4VC c4vc, List list) {
        this.f1121$t = 5;
        this.A01 = c4vc;
        this.A00 = list;
    }

    public BTS(C132016Je c132016Je, Integer num) {
        this.f1121$t = 42;
        this.A01 = c132016Je;
        this.A00 = num;
    }

    public BTS(EnumC198219Yb enumC198219Yb, List list) {
        this.f1121$t = 22;
        this.A01 = enumC198219Yb;
        this.A00 = list;
    }

    public BTS(BSV bsv, List list) {
        this.f1121$t = 9;
        this.A01 = bsv;
        this.A00 = list;
    }

    public BTS(BTJ btj, BSb bSb) {
        this.f1121$t = 29;
        this.A01 = btj;
        this.A00 = bSb;
    }

    public BTS(ENZ enz, ENZ enz2) {
        this.f1121$t = 18;
        this.A01 = enz;
        this.A00 = enz2;
    }

    public BTS(PointF pointF, List list) {
        this.f1121$t = 27;
        this.A01 = pointF;
        this.A00 = list;
    }

    public BTS(ImmutableList immutableList, ImmutableMap immutableMap) {
        this.f1121$t = 14;
        this.A01 = immutableList;
        this.A00 = immutableMap;
    }

    @NeverInline
    public BTS(C41722JmS c41722JmS, List list) {
        this.f1121$t = 38;
        C18P.A1I(c41722JmS, list);
        this.A00 = c41722JmS;
        this.A01 = list;
    }

    public BTS(Uri uri, EnumC118355hZ enumC118355hZ) {
        this.f1121$t = 48;
        C18P.A1I(uri, enumC118355hZ);
        this.A01 = uri;
        this.A00 = enumC118355hZ;
    }

    public BTS(AGS ags, Integer num) {
        this.f1121$t = 40;
        this.A00 = ags;
        this.A01 = num;
    }

    public BTS(Member member, User user) {
        this.f1121$t = 15;
        this.A00 = member;
        this.A01 = user;
    }

    public BTS(ThreadSummary threadSummary, ImmutableList immutableList) {
        this.f1121$t = 16;
        this.A00 = threadSummary;
        this.A01 = immutableList;
    }

    public BTS(ThreadThemeInfo threadThemeInfo, ImmutableList immutableList) {
        this.f1121$t = 45;
        this.A00 = threadThemeInfo;
        this.A01 = immutableList;
    }

    public BTS(Bitmap bitmap, C2D2 c2d2) {
        this.f1121$t = 25;
        C18P.A1I(c2d2, bitmap);
        this.A00 = c2d2;
        this.A01 = bitmap;
    }

    public BTS(Integer num, List list) {
        this.f1121$t = 47;
        C18P.A1I(list, num);
        this.A00 = list;
        this.A01 = num;
    }

    public BTS(BSX bsx, List list) {
        this.f1121$t = 11;
        C24750yX.A0G(list, 2);
        this.A01 = bsx;
        this.A00 = list;
    }

    public BTS(C1075453g c1075453g, C2JG c2jg) {
        this.f1121$t = 19;
        C24750yX.A0G(c1075453g, 1);
        this.A00 = c1075453g;
        this.A01 = c2jg;
    }

    public BTS(Integer num, Long l) {
        this.f1121$t = 10;
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = l;
    }

    public BTS(EnumC25962CLi enumC25962CLi, List list) {
        this.f1121$t = 20;
        C24750yX.A0G(enumC25962CLi, 1);
        this.A01 = enumC25962CLi;
        this.A00 = list;
    }

    public BTS(CallParticipant callParticipant, List list) {
        this.f1121$t = 30;
        C24750yX.A0G(callParticipant, 1);
        this.A01 = callParticipant;
        this.A00 = list;
    }

    public BTS(BTK btk, Integer num) {
        this.f1121$t = 1;
        C24750yX.A0G(num, 2);
        this.A01 = btk;
        this.A00 = num;
    }

    public BTS(C46086Lpn c46086Lpn, SecurityProviderEphemeral securityProviderEphemeral) {
        this.f1121$t = 4;
        C24750yX.A0G(securityProviderEphemeral, 1);
        this.A01 = securityProviderEphemeral;
        this.A00 = c46086Lpn;
    }

    public BTS(C46100LqB c46100LqB, Integer num) {
        this.f1121$t = 2;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = c46100LqB;
    }

    public BTS(InterfaceC09530Lf interfaceC09530Lf, C4D0 c4d0) {
        this.f1121$t = 39;
        C24750yX.A0G(interfaceC09530Lf, 2);
        this.A01 = c4d0;
        this.A00 = interfaceC09530Lf;
    }

    public BTS(Uri uri, EnumC25919CJr enumC25919CJr) {
        this.f1121$t = 24;
        C24750yX.A0G(uri, 2);
        this.A01 = enumC25919CJr;
        this.A00 = uri;
    }

    public BTS(ImmutableList immutableList, Integer num, int i) {
        this.f1121$t = 28;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = immutableList;
    }

    @NeverInline
    public BTS(ThreadKey threadKey, List list) {
        this.f1121$t = 49;
        C24750yX.A0G(list, 1);
        this.A00 = list;
        this.A01 = threadKey;
    }

    public BTS(ImmutableList immutableList, Integer num) {
        this.f1121$t = 34;
        C24750yX.A0G(num, 2);
        this.A00 = immutableList;
        this.A01 = num;
    }

    public BTS(int i, Object obj, Object obj2) {
        this.f1121$t = i;
        if (3 - i != 0) {
            this.A00 = obj;
            this.A01 = obj2;
        } else {
            C24750yX.A0G(obj, 1);
            this.A01 = obj;
            this.A00 = obj2;
        }
    }

    public BTS(C22455Alv c22455Alv, C22455Alv c22455Alv2, int i) {
        this.f1121$t = i;
        C18P.A1I(c22455Alv, c22455Alv2);
        this.A01 = c22455Alv;
        this.A00 = c22455Alv2;
    }

    public BTS(Integer num, Integer num2, int i) {
        this.f1121$t = i;
        C18P.A1I(num, num2);
        if (i != 0) {
            this.A01 = num;
            this.A00 = num2;
        } else {
            this.A00 = num;
            this.A01 = num2;
        }
    }

    public BTS(List list, List list2, int i) {
        this.f1121$t = i;
        if (36 - i != 0) {
            C18P.A1I(list, list2);
        }
        this.A00 = list;
        this.A01 = list2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTS(int i) {
        this((List) null, 3);
        this.f1121$t = i;
        switch (i) {
            case 10:
                this((Integer) null, 3);
                break;
            case 11:
            case 12:
            case 13:
            default:
                break;
            case 14:
                this();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTS(C132016Je c132016Je) {
        this(c132016Je, C0RG.A00);
        this.f1121$t = 42;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTS() {
        this(ImmutableList.m410of(), RegularImmutableMap.A03);
        this.f1121$t = 14;
    }

    public BTS(int i, int i2, Object obj, Object obj2) {
        this.f1121$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
