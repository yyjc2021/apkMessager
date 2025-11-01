package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.text.BreakIterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.28m */
/* loaded from: classes2.dex */
public final class C478028m implements C4H3, InterfaceC90764Lk {
    public final Map A04;
    public final C0M4 A01 = new C271818c(65745);
    public final C0M4 A02 = new C271818c(16770);
    public final C0M4 A06 = new C271818c(67887);
    public final C0M4 A05 = new C271818c(131160);
    public final C0M4 A03 = new C271818c(68228);
    public final C0M4 A07 = new C271818c(66086);
    public final C0C9 A00 = (C0C9) C272118f.A01(284);

    public C478028m() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
        this.A04 = Collections.synchronizedMap(new HashMap());
    }

    public static C1CR A00(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 16:
                return C1CR.A03;
            case 4:
                return C1CR.A09;
            case 5:
            case 6:
                return C1CR.A08;
            case 7:
            case 11:
            case 12:
                return C1CR.A05;
            case 8:
            case 9:
            case 13:
            case 14:
            case 15:
            default:
                return C1CR.A0D;
            case 10:
                return C1CR.A07;
        }
    }

    public static C1CQ A01(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return C1CQ.CANNOT_REQUEST;
            }
            if (iIntValue == 1) {
                return C1CQ.ARE_FRIENDS;
            }
            if (iIntValue == 2) {
                return C1CQ.INCOMING_REQUEST;
            }
            if (iIntValue == 3) {
                return C1CQ.OUTGOING_REQUEST;
            }
            if (iIntValue == 4) {
                return C1CQ.CAN_REQUEST;
            }
        }
        return C1CQ.UNKNOWN;
    }

    public static PicSquare A02(FbUserSession fbUserSession, String str, String str2) {
        if (str == null && str2 == null) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        C2L3 c2l3 = (C2L3) C1C7.A04(fbUserSession, 68372);
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
        FbUserSession fbUserSession2 = c2l3.A00;
        Integer numA01 = ((C30761Pn) AbstractC29061Hl.A06(fbUserSession2, 65851)).A02().A01();
        C24750yX.A0C(numA01);
        int iIntValue = numA01.intValue();
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
        Integer numA00 = ((C30761Pn) AbstractC29061Hl.A06(fbUserSession2, 65851)).A02().A00();
        C24750yX.A0C(numA00);
        return new PicSquare(str != null ? AbstractC29281Ij.A0A(str) ? null : new PicSquareUrlWithSize(iIntValue, str) : null, str2 != null ? AbstractC29281Ij.A0A(str2) ? null : new PicSquareUrlWithSize(numA00.intValue(), str2) : null, null);
    }

    public static void A03(C1CP c1cp, int i) {
        Integer num;
        C1CR c1cr;
        if (i == 1) {
            num = C0RG.A01;
        } else {
            if (i != 2) {
                if (i == 4) {
                    c1cp.A1W = "page";
                    c1cr = C1CR.A08;
                    c1cp.A0P = c1cr;
                } else if (i == 16) {
                    c1cp.A1W = "user";
                    c1cp.A0P = C1CR.A03;
                    c1cp.A20 = true;
                    return;
                } else {
                    if (i == 23) {
                        c1cp.A1W = "user";
                        c1cp.A0P = C1CR.A03;
                        c1cp.A20 = true;
                        c1cp.A21 = true;
                        return;
                    }
                    return;
                }
            }
            num = C0RG.A0N;
        }
        c1cp.A0q = num;
        c1cp.A1W = "user";
        c1cr = C1CR.A03;
        c1cp.A0P = c1cr;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x003d A[PHI: r0
      0x003d: PHI (r0v46 java.lang.String) = (r0v45 java.lang.String), (r0v51 java.lang.String) binds: [B:85:0x002c, B:89:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public User A04(FbUserSession fbUserSession, C32836Fd3 c32836Fd3) {
        C2LD c2ld;
        EnumC681038m enumC681038m;
        C1CP c1cp = new C1CP();
        String str = c32836Fd3.A0d;
        Preconditions.checkNotNull(str);
        c1cp.A04(str);
        String str2 = c32836Fd3.A0e;
        Preconditions.checkNotNull(str2);
        c1cp.A0v = str2;
        String str3 = c32836Fd3.A0c;
        if (str3 != null) {
            c1cp.A1X = str3;
        }
        if (((C41321rL) this.A07.get()).A05()) {
            String str4 = c32836Fd3.A0f;
            c1cp.A1O = str4;
            if (str4 != null) {
                if (str4.equals(str3)) {
                    c1cp.A1X = null;
                }
            } else if (EnumC30391EKz.A00(c32836Fd3.A05) == EnumC30391EKz.A0A) {
                str4 = str3;
                c1cp.A1O = str3;
                if (str3 != null) {
                }
            }
        } else {
            c1cp.A1O = str2;
        }
        C0C9 c0c9 = this.A00;
        String str5 = c32836Fd3.A0V;
        String str6 = c32836Fd3.A0U;
        Number number = c32836Fd3.A0H;
        if (number == null) {
            number = 0;
        }
        String strA04 = c0c9.A04(Long.valueOf(number.longValue()), str5, str6, false);
        if (!Platform.stringIsNullOrEmpty(strA04)) {
            PicSquareUrlWithSize picSquareUrlWithSizeA02 = AbstractC29281Ij.A02(fbUserSession, strA04);
            Preconditions.checkNotNull(picSquareUrlWithSizeA02);
            c1cp.A0h = new PicSquare(picSquareUrlWithSizeA02);
        }
        Double d = c32836Fd3.A03;
        if (d != null) {
            c1cp.A01 = d.floatValue();
        }
        int i = c32836Fd3.A00;
        A03(c1cp, i);
        Long l = c32836Fd3.A0C;
        if (l != null) {
            c1cp.A0E = l.longValue();
        }
        Long l2 = c32836Fd3.A0D;
        if (l2 != null) {
            c1cp.A0F = l2.longValue();
        }
        long[] jArr = new long[2];
        jArr[0] = l == null ? 0L : l.longValue();
        jArr[1] = l2 != null ? l2.longValue() : 0L;
        Capabilities capabilitiesA03 = Capabilities.A01.A03(jArr);
        c1cp.A2J = capabilitiesA03.A00(26);
        c1cp.A2M = capabilitiesA03.A00(23);
        c1cp.A1i = c32836Fd3.A0g;
        c1cp.A1w = capabilitiesA03.A00(83);
        c1cp.A0X = A01(c32836Fd3.A06);
        c1cp.A0Y = null;
        c1cp.A0W = EnumC30391EKz.A00(c32836Fd3.A05);
        Integer num = c32836Fd3.A07;
        if (num != null) {
            C2LD[] c2ldArrValues = C2LD.values();
            int length = c2ldArrValues.length;
            for (int i2 = 0; i2 < length; i2++) {
                c2ld = c2ldArrValues[i2];
                Integer num2 = c2ld.mValue;
                if (num2 != null && num2.equals(num)) {
                    break;
                }
            }
            c2ld = C2LD.A0L;
        } else {
            c2ld = C2LD.A0L;
        }
        c1cp.A0Z = c2ld;
        c1cp.A1L = c32836Fd3.A0Y;
        c1cp.A16 = c32836Fd3.A0L;
        c1cp.A2I = AnonymousClass001.A1P(i, 24);
        if (!C18N.A1X(C1CO.A03(), 72342058312605870L)) {
            Integer num3 = c32836Fd3.A04;
            if (num3 != null) {
                EnumC681038m[] enumC681038mArrValues = EnumC681038m.values();
                int length2 = enumC681038mArrValues.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        enumC681038m = EnumC681038m.A02;
                        break;
                    }
                    enumC681038m = enumC681038mArrValues[i3];
                    Integer num4 = enumC681038m.mValue;
                    if (num4 != null && num4.equals(num3)) {
                        break;
                    }
                    i3++;
                }
            } else {
                enumC681038m = null;
            }
        } else {
            enumC681038m = EnumC681038m.A03;
        }
        c1cp.A0V = enumC681038m;
        c1cp.A2K = i == 26;
        return new User(c1cp);
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03e4  */
    @Override // p000X.InterfaceC90764Lk
    /* renamed from: A05 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public User Apy(FbUserSession fbUserSession, C2JU c2ju, int i) throws NumberFormatException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C2LD c2ld;
        boolean z5;
        EnumC28091Ch enumC28091Ch;
        boolean z6;
        EnumC50742Ll enumC50742Ll;
        String strA06;
        C1CP c1cp = new C1CP();
        c1cp.A18 = "MSYSContact";
        this.A06.get();
        c1cp.A0H = ((InterfaceC17960lN) this.A05.get()).now();
        String strValueOf = String.valueOf(c2ju.mResultSet.getLong(i, 0));
        c1cp.A01(EnumC27841Bf.FACEBOOK, strValueOf);
        c1cp.A1F = c2ju.mResultSet.getString(i, 2);
        Long nullableLong = c2ju.mResultSet.getNullableLong(i, 1);
        if (nullableLong != null) {
            c1cp.A0M = nullableLong.longValue();
        }
        int integer = c2ju.mResultSet.getInteger(i, 4);
        C26W c26wA00 = ((C477628h) this.A01.get()).A00(integer);
        c1cp.A1W = c26wA00.graphQlParamValue;
        c1cp.A1b = c26wA00 == C26W.A0C;
        if (integer != 2) {
            z = integer == 3;
        }
        c1cp.A2H = z;
        c1cp.A24 = integer == 11;
        c1cp.A25 = integer == 12;
        c1cp.A1d = c2ju.mResultSet.getBoolean(i, 20);
        c1cp.A28 = integer == 4;
        c1cp.A00(A00(integer));
        c1cp.A27 = integer == 20;
        c1cp.A2K = integer == 22;
        c1cp.A1v = integer == 3;
        Name name = new Name(c2ju.mResultSet.getString(i, 5), c2ju.mResultSet.getString(i, 6), c2ju.mResultSet.getString(i, 7));
        c1cp.A0S = name;
        Name name2 = new Name(c2ju.mResultSet.getString(i, 18), c2ju.mResultSet.getString(i, 19), c2ju.mResultSet.getString(i, 17));
        C26W c26w = C26W.A09;
        String string = c2ju.mResultSet.getString(i, c26w.equals(c26wA00) ? 9 : 8);
        c1cp.A1O = string;
        Map map = this.A04;
        String strA00 = (String) map.get(strValueOf);
        if (strA00 == null) {
            String strA002 = name.A00();
            String str = name.firstName;
            String str2 = name.lastName;
            String strA003 = name2.A00();
            String str3 = name2.firstName;
            String str4 = name2.lastName;
            C50242Je c50242Je = (C50242Je) this.A02.get();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C50292Jj c50292Jj = new C50292Jj();
            c50292Jj.A03 = str;
            c50292Jj.A01 = str2;
            c50292Jj.A00 = 0;
            c50292Jj.A06 = str3;
            c50292Jj.A05 = str4;
            c50292Jj.A09 = string;
            c50292Jj.A02 = strA002;
            boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(strA003);
            C0M4 c0m4 = c50242Je.A01;
            if (zStringIsNullOrEmpty) {
                c50292Jj.A00 = ((C50302Jk) c0m4.get()).A04(((C50302Jk) c0m4.get()).A05(strA002));
                strA06 = ((C50302Jk) c0m4.get()).A06(c50292Jj);
                int i2 = c50292Jj.A00;
                if (i2 == 3 || i2 == 2) {
                    strA06 = c50242Je.A04.A01(strA06, i2);
                }
            } else {
                c0m4.get();
                C50302Jk.A02(strA003);
                strA06 = ((C50302Jk) c0m4.get()).A07(c50292Jj);
            }
            if (strA06 != null) {
                BreakIterator breakIterator = (BreakIterator) c50242Je.A00.get();
                if (breakIterator == null) {
                    AnonymousClass066.A00(breakIterator);
                    throw C0RU.createAndThrow();
                }
                breakIterator.setText(strA06);
                int iFirst = breakIterator.first();
                int next = breakIterator.next();
                if (next != -1) {
                    strA06 = strA06.substring(iFirst, next);
                }
            }
            strA00 = strA06 != null ? c50242Je.A03.A00(strA06) : null;
            map.put(strValueOf, strA00);
        }
        c1cp.A1R = strA00;
        c1cp.A02 = c2ju.mResultSet.getInteger(i, 10);
        c1cp.A29 = c2ju.mResultSet.getBoolean(i, 24);
        String string2 = c2ju.mResultSet.getString(i, 29);
        String string3 = c2ju.mResultSet.getString(i, 30);
        if (!Platform.stringIsNullOrEmpty(string2) && !Platform.stringIsNullOrEmpty(string3)) {
            int i3 = Integer.parseInt(string2);
            int i4 = Integer.parseInt(string3);
            c1cp.A05 = i3;
            c1cp.A04 = i4;
        }
        if (integer == 18) {
            c1cp.A1N = c2ju.mResultSet.getString(i, 50);
            c1cp.A1M = c2ju.mResultSet.getString(i, 51);
            Integer nullableInteger = c2ju.mResultSet.getNullableInteger(i, 48);
            c1cp.A0B = nullableInteger == null ? 0 : nullableInteger.intValue();
        }
        Number nullableLong2 = c2ju.mResultSet.getNullableLong(i, 13);
        if (nullableLong2 == null) {
            nullableLong2 = 0;
        }
        long jLongValue = nullableLong2.longValue();
        C4A5 c4a5A03 = C1CO.A03();
        C0C9 c0c9 = this.A00;
        if (c0c9.A05(jLongValue)) {
            z2 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(72342036837048479L);
        }
        String strA04 = c0c9.A04(Long.valueOf(jLongValue), c2ju.mResultSet.getString(i, 11), c2ju.mResultSet.getString(i, 12), z2);
        Number nullableLong3 = c2ju.mResultSet.getNullableLong(i, 16);
        if (nullableLong3 == null) {
            nullableLong3 = 0;
        }
        long jLongValue2 = nullableLong3.longValue();
        if (c0c9.A05(jLongValue)) {
            z3 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(72342036837048479L);
        }
        String strA042 = c0c9.A04(Long.valueOf(jLongValue2), c2ju.mResultSet.getString(i, 14), c2ju.mResultSet.getString(i, 15), z3);
        if (!AbstractC29281Ij.A0A(strA04) || !AbstractC29281Ij.A0A(strA042)) {
            c1cp.A0h = A02(fbUserSession, strA04, strA042);
        }
        if (strA04 != null) {
            c1cp.A1U = strA04;
        }
        int integer2 = c2ju.mResultSet.getInteger(i, 22);
        c1cp.A0q = integer2 != 1 ? integer2 != 2 ? integer2 != 4 ? C0RG.A00 : C0RG.A0C : C0RG.A01 : C0RG.A0N;
        C1CQ c1cqA01 = A01(c2ju.mResultSet.getNullableInteger(i, 23));
        c1cp.A0X = c1cqA01;
        c1cp.A1z = c1cqA01 == C1CQ.ARE_FRIENDS;
        Boolean nullableBoolean = c2ju.mResultSet.getNullableBoolean(i, 28);
        if (nullableBoolean != null) {
            z4 = nullableBoolean.booleanValue();
        }
        c1cp.A2N = z4;
        c1cp.A01 = (float) c2ju.mResultSet.getDouble(i, 25);
        Integer nullableInteger2 = c2ju.mResultSet.getNullableInteger(i, 39);
        if (nullableInteger2 != null) {
            switch (nullableInteger2.intValue()) {
                case 0:
                    c2ld = C2LD.A05;
                    break;
                case 1:
                    c2ld = C2LD.A0K;
                    break;
                case 2:
                    c2ld = C2LD.A09;
                    break;
                case 3:
                    c2ld = C2LD.A06;
                    break;
                case 4:
                    c2ld = C2LD.A0F;
                    break;
                case 5:
                    c2ld = C2LD.A0C;
                    break;
                case 6:
                    c2ld = C2LD.A0D;
                    break;
                case 7:
                    c2ld = C2LD.A0B;
                    break;
                case 8:
                    c2ld = C2LD.A0E;
                    break;
                case 9:
                case 13:
                case 14:
                default:
                    c2ld = C2LD.A0L;
                    break;
                case 10:
                    c2ld = C2LD.A0H;
                    break;
                case 11:
                    c2ld = C2LD.A0I;
                    break;
                case 12:
                    c2ld = C2LD.A07;
                    break;
                case 15:
                    c2ld = C2LD.A01;
                    break;
                case 16:
                    c2ld = C2LD.A02;
                    break;
                case 17:
                    c2ld = C2LD.A03;
                    break;
                case 18:
                    c2ld = C2LD.A04;
                    break;
            }
        }
        c1cp.A0Z = c2ld;
        if (c26w.graphQlParamValue.equals(c1cp.A1W)) {
            c1cp.A0N = TriState.NO;
            Integer num = C0RG.A01;
            Preconditions.checkNotNull(num);
            c1cp.A0t = num;
        }
        Long nullableLong4 = c2ju.mResultSet.getNullableLong(i, 26);
        Long nullableLong5 = c2ju.mResultSet.getNullableLong(i, 43);
        long[] jArr = new long[2];
        jArr[0] = nullableLong4 == null ? 0L : nullableLong4.longValue();
        jArr[1] = nullableLong5 == null ? 0L : nullableLong5.longValue();
        Capabilities capabilitiesA03 = Capabilities.A01.A03(jArr);
        c1cp.A1q = c2ju.mResultSet.getInteger(i, 3) == 2;
        c1cp.A2A = c2ju.mResultSet.getInteger(i, 3) == 1;
        c1cp.A2J = capabilitiesA03.A00(26);
        Long nullableLong6 = c2ju.mResultSet.getNullableLong(i, 41);
        c1cp.A0D = nullableLong6 == null ? 0L : nullableLong6.longValue();
        Long nullableLong7 = c2ju.mResultSet.getNullableLong(i, 40);
        c1cp.A0I = nullableLong7 == null ? 0L : nullableLong7.longValue() / 1000;
        Boolean nullableBoolean2 = c2ju.mResultSet.getNullableBoolean(i, 27);
        if (nullableBoolean2 != null) {
            z5 = nullableBoolean2.booleanValue();
        }
        c1cp.A1f = z5;
        c1cp.A0N = capabilitiesA03.A00(27) ? TriState.YES : TriState.NO;
        c1cp.A2M = capabilitiesA03.A00(23);
        c1cp.A2E = capabilitiesA03.A00(65);
        int iIntValue = Integer.valueOf(c2ju.mResultSet.getInteger(i, 36)).intValue();
        String str5 = null;
        if (iIntValue == 1) {
            enumC28091Ch = EnumC28091Ch.FOREIGN;
        } else if (iIntValue == 2) {
            enumC28091Ch = EnumC28091Ch.NOT_FOREIGN;
        } else if (iIntValue != 3) {
            enumC28091Ch = EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        } else {
            enumC28091Ch = EnumC28091Ch.LIMITED;
            str5 = "LIMITED_ACCOUNT";
        }
        C2LE c2le = new C2LE();
        c2le.A00 = enumC28091Ch;
        c2le.A01 = str5;
        c1cp.A0f = new WorkUserForeignEntityInfo(c2le);
        c1cp.A22 = capabilitiesA03.A00(69);
        Boolean nullableBoolean3 = c2ju.mResultSet.getNullableBoolean(i, 37);
        if (nullableBoolean3 != null) {
            z6 = nullableBoolean3.booleanValue();
        }
        c1cp.A2Q = z6;
        c1cp.A0j = C2LF.A00(Integer.valueOf(c2ju.mResultSet.getInteger(i, 38)));
        c1cp.A1i = capabilitiesA03.A00(76);
        c1cp.A1w = capabilitiesA03.A00(83);
        Long nullableLong8 = c2ju.mResultSet.getNullableLong(i, 26);
        if (nullableLong8 != null) {
            c1cp.A0E = nullableLong8.longValue();
        }
        Long nullableLong9 = c2ju.mResultSet.getNullableLong(i, 43);
        if (nullableLong9 != null) {
            c1cp.A0F = nullableLong9.longValue();
        }
        String string4 = c2ju.mResultSet.getString(i, 42);
        c1cp.A0K = string4 != null ? Long.parseLong(string4) : 0L;
        c1cp.A1c = c2ju.mResultSet.getBoolean(i, 44);
        c1cp.A23 = capabilitiesA03.A00(68);
        String string5 = c2ju.mResultSet.getString(i, 9);
        if (((C469524r) this.A03.get()).A03(fbUserSession) && 1 == integer && !AbstractC29281Ij.A0A(string5)) {
            c1cp.A1P = string5;
        }
        Integer nullableInteger3 = c2ju.mResultSet.getNullableInteger(i, 46);
        if (nullableInteger3 == null) {
            enumC50742Ll = null;
        } else {
            int iIntValue2 = nullableInteger3.intValue();
            EnumC50742Ll[] enumC50742LlArrValues = EnumC50742Ll.values();
            int length = enumC50742LlArrValues.length;
            int i5 = 0;
            while (true) {
                if (i5 < length) {
                    enumC50742Ll = enumC50742LlArrValues[i5];
                    if (enumC50742Ll.dbCode != iIntValue2) {
                        i5++;
                    }
                } else {
                    enumC50742Ll = EnumC50742Ll.A0s;
                }
            }
        }
        c1cp.A0d = enumC50742Ll;
        c1cp.A10 = c2ju.mResultSet.getString(i, 45);
        c1cp.A20 = c2ju.mResultSet.getInteger(i, 4) == 16;
        Integer nullableInteger4 = c2ju.mResultSet.getNullableInteger(i, 47);
        if (nullableInteger4 != null) {
            c1cp.A1m = AnonymousClass001.A1P(nullableInteger4.intValue(), 1);
        }
        c1cp.A2G = integer == 4;
        return new User(c1cp);
    }

    public User A06(FbUserSession fbUserSession, F9W f9w, int i) {
        C1CP c1cp = new C1CP();
        Long lValueOf = Long.valueOf(f9w.mResultSet.getLong(i, 0));
        Preconditions.checkNotNull(lValueOf);
        c1cp.A04(lValueOf.toString());
        String string = f9w.mResultSet.getString(i, 1);
        if (string != null) {
            c1cp.A0v = string;
            c1cp.A1O = string;
        }
        String strA04 = this.A00.A04(null, f9w.mResultSet.getString(i, 2), f9w.mResultSet.getString(i, 3), false);
        if (!Platform.stringIsNullOrEmpty(strA04)) {
            PicSquareUrlWithSize picSquareUrlWithSizeA02 = AbstractC29281Ij.A02(fbUserSession, strA04);
            Preconditions.checkNotNull(picSquareUrlWithSizeA02);
            c1cp.A0h = new PicSquare(picSquareUrlWithSizeA02);
        }
        Double dValueOf = Double.valueOf(f9w.mResultSet.getDouble(i, 11));
        if (dValueOf != null) {
            c1cp.A01 = dValueOf.floatValue();
        }
        String string2 = f9w.mResultSet.getString(i, 5);
        if (string2 != null) {
            c1cp.A1X = string2;
        }
        c1cp.A1W = "user";
        c1cp.A0P = C1CR.A03;
        c1cp.A20 = true;
        c1cp.A1q = AnonymousClass001.A1P(f9w.mResultSet.getInteger(i, 9), 2);
        c1cp.A2A = f9w.mResultSet.getInteger(i, 9) == 1;
        int integer = f9w.mResultSet.getInteger(i, 10);
        c1cp.A0q = integer != 1 ? integer != 2 ? integer != 4 ? C0RG.A00 : C0RG.A0C : C0RG.A01 : C0RG.A0N;
        if (f9w.mResultSet.getNullableBoolean(i, 12) != null) {
            c1cp.A2M = f9w.mResultSet.getNullableBoolean(i, 12).booleanValue();
        }
        return new User(c1cp);
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A04.clear();
    }
}
