package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.NeoUserStatusTag;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.BreakIterator;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A6I {
    public static final InterfaceC21935Acu A04 = new AAN();
    public final C103974tc A00;
    public final C50242Je A01;
    public final ThreadLocal A02;
    public final Map A03;

    public A6I(FbUserSession fbUserSession) {
        C103974tc c103974tc = (C103974tc) C1C7.A04(fbUserSession, 49192);
        C50242Je c50242Je = (C50242Je) C272118f.A01(16770);
        this.A00 = c103974tc;
        this.A01 = c50242Je;
        this.A03 = Collections.synchronizedMap(AnonymousClass001.A0w());
        this.A02 = new ThreadLocal();
    }

    public static final A6I A00(Object obj) {
        return new A6I((FbUserSession) obj);
    }

    public static NeoUserStatusSetting A01(C198129Xg c198129Xg) {
        short s;
        short s2;
        NeoUserStatusTag neoUserStatusTag = null;
        if (c198129Xg == null) {
            return null;
        }
        int iA08 = c198129Xg.A08(4);
        if (iA08 != 0) {
            int iA07 = AbstractC165647oU.A07(c198129Xg, iA08);
            ByteBuffer byteBuffer = c198129Xg.A01;
            int iA09 = C18N.A09(byteBuffer, iA07);
            String strA03 = (4 >= byteBuffer.getShort(iA09) || (s2 = byteBuffer.getShort(iA09 + 4)) == 0) ? null : ECQ.A03(byteBuffer, s2 + iA07);
            int iA092 = C18N.A09(byteBuffer, iA07);
            neoUserStatusTag = new NeoUserStatusTag(strA03, (6 >= byteBuffer.getShort(iA092) || (s = byteBuffer.getShort(iA092 + 6)) == 0) ? null : ECQ.A03(byteBuffer, s + iA07));
        }
        return new NeoUserStatusSetting(neoUserStatusTag, AbstractC165647oU.A06(c198129Xg, c198129Xg.A08(6)), AbstractC165647oU.A06(c198129Xg, c198129Xg.A04()));
    }

    private PicSquare A02(C198069Xa c198069Xa) {
        C9Xj c9Xj = ((C207569t9) this.A02.get()).A03;
        C9Xj c9Xj2 = c9Xj;
        int iA08 = c198069Xa.A08(22);
        if (iA08 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj, iA08);
        } else {
            c9Xj2 = null;
        }
        PicSquareUrlWithSize picSquareUrlWithSizeA03 = A03(c9Xj2);
        C9Xj c9Xj3 = c9Xj;
        int iA082 = c198069Xa.A08(24);
        if (iA082 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj, iA082);
        } else {
            c9Xj3 = null;
        }
        PicSquareUrlWithSize picSquareUrlWithSizeA032 = A03(c9Xj3);
        int iA083 = c198069Xa.A08(26);
        if (iA083 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj, iA083);
        } else {
            c9Xj = null;
        }
        PicSquareUrlWithSize picSquareUrlWithSizeA033 = A03(c9Xj);
        if (picSquareUrlWithSizeA03 == null && picSquareUrlWithSizeA032 == null && picSquareUrlWithSizeA033 == null) {
            return null;
        }
        return new PicSquare(picSquareUrlWithSizeA03, picSquareUrlWithSizeA032, picSquareUrlWithSizeA033);
    }

    public static PicSquareUrlWithSize A03(C9Xj c9Xj) {
        if (c9Xj == null) {
            return null;
        }
        int iA0C = c9Xj.A0C();
        int iA05 = c9Xj.A05();
        return new PicSquareUrlWithSize(iA0C, iA05 != 0 ? C18O.A0i(c9Xj, iA05) : null);
    }

    public static ImmutableList A04(C198069Xa c198069Xa) {
        return AbstractC201979iC.A00(A04, c198069Xa);
    }

    private String A05(Name name, Name name2, String str, String str2) {
        String strA06;
        Map map = this.A03;
        if (map.containsKey(str)) {
            return AnonymousClass001.A0c(str, map);
        }
        String strA00 = name.A00();
        String str3 = name.firstName;
        String str4 = name.lastName;
        String strA002 = name2.A00();
        String str5 = name2.firstName;
        String str6 = name2.lastName;
        C50242Je c50242Je = this.A01;
        this.A00.get();
        C1BN.A0B();
        C50292Jj c50292Jj = new C50292Jj();
        c50292Jj.A03 = str3;
        c50292Jj.A01 = str4;
        c50292Jj.A00 = 0;
        c50292Jj.A06 = str5;
        c50292Jj.A05 = str6;
        c50292Jj.A09 = str2;
        c50292Jj.A02 = strA00;
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(strA002);
        C0M4 c0m4 = c50242Je.A01;
        if (zStringIsNullOrEmpty) {
            c50292Jj.A00 = ((C50302Jk) c0m4.get()).A04(((C50302Jk) c0m4.get()).A05(strA00));
            strA06 = ((C50302Jk) c0m4.get()).A06(c50292Jj);
            int i = c50292Jj.A00;
            if (i == 3 || i == 2) {
                strA06 = c50242Je.A04.A01(strA06, i);
            }
        } else {
            c0m4.get();
            C50302Jk.A02(strA002);
            strA06 = ((C50302Jk) c0m4.get()).A07(c50292Jj);
        }
        if (strA06 != null) {
            BreakIterator breakIterator = (BreakIterator) c50242Je.A00.get();
            AnonymousClass066.A00(breakIterator);
            breakIterator.setText(strA06);
            int iFirst = breakIterator.first();
            int next = breakIterator.next();
            if (next != -1) {
                strA06 = strA06.substring(iFirst, next);
            }
        }
        String strA003 = strA06 != null ? c50242Je.A03.A00(strA06) : null;
        map.put(str, strA003);
        return strA003;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public User A06(String str, ByteBuffer byteBuffer) throws NumberFormatException {
        long j;
        C1CS c1cs;
        byte bA00;
        byte bA002;
        byte bA003;
        C198069Xa c198069Xa = new C198069Xa();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        c198069Xa.A00 = byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position();
        c198069Xa.A01 = byteBuffer;
        ThreadLocal threadLocal = this.A02;
        C207569t9 c207569t9 = (C207569t9) threadLocal.get();
        if (c207569t9 == null) {
            c207569t9 = new C207569t9();
            threadLocal.set(c207569t9);
        }
        C9XW c9xw = c207569t9.A00;
        int iA04 = c198069Xa.A04();
        if (iA04 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9xw, iA04);
        } else {
            c9xw = null;
        }
        Preconditions.checkNotNull(c9xw, "Represented profile must not be null");
        String strA0Y = AbstractC165647oU.A0Y(c9xw);
        Preconditions.checkNotNull(strA0Y, "FBID must not be null");
        C198119Xf c198119Xf = c207569t9.A02;
        C198119Xf c198119Xf2 = c198119Xf;
        int iA06 = c198069Xa.A06();
        if (iA06 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c198119Xf, iA06);
        } else {
            c198119Xf2 = null;
        }
        Name nameA06 = A6M.A06(c198119Xf2);
        Preconditions.checkNotNull(nameA06, "User must have name");
        C9Xi c9Xi = new C9Xi();
        int iA08 = c9xw.A08(6);
        if (iA08 != 0) {
            AbstractC165647oU.A1G(c9xw, c9Xi, iA08);
        } else {
            c9Xi = null;
        }
        String str2 = A6M.A05(c9Xi).graphQlParamValue;
        C1CR c1crA00 = AbstractC65172xI.A00(str2);
        if (c1crA00 == C1CR.A0D) {
            C18960nH.A0P("UserTranscription", "Unset MessagingActorType from omnistore contacts for contactProfileTypeString: %s", str2);
        }
        int iA082 = c9xw.A08(28);
        EnumC121675o9 enumC121675o9A03 = A6M.A03(iA082 != 0 ? AbstractC165647oU.A00(c9xw, iA082) : (byte) 0);
        String strA0Z = AbstractC165647oU.A0Z(c9xw, c1crA00 == C1CR.A05 ? 84 : 38);
        C1CP c1cp = new C1CP();
        c1cp.A04(strA0Y);
        c1cp.A0S = nameA06;
        c1cp.A1W = str2;
        c1cp.A0h = A02(c198069Xa);
        c1cp.A01 = AbstractC165647oU.A03(c9xw, c9xw.A07());
        c1cp.A1O = strA0Z;
        c1cp.A0N = TriState.valueOf(AbstractC165647oU.A1P(c9xw, 18));
        c1cp.A1d = AbstractC165647oU.A1P(c9xw, 20);
        c1cp.A1Z = A04(c198069Xa);
        c1cp.A0J = AbstractC165647oU.A0A(c9xw, 22) * 1000;
        c1cp.A0C = AbstractC165647oU.A0A(c198069Xa, 20) * 1000;
        int iA083 = c9xw.A08(28);
        c1cp.A1z = (iA083 != 0 ? AbstractC165647oU.A00(c9xw, iA083) : (byte) 0) == 2;
        c1cp.A0X = ELC.A00(enumC121675o9A03);
        c1cp.A2H = AbstractC165647oU.A1P(c9xw, 34);
        int iA07 = c198069Xa.A07();
        if (iA07 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c198119Xf, iA07);
        } else {
            c198119Xf = null;
        }
        c1cp.A1R = A05(nameA06, A6M.A06(c198119Xf), str, strA0Z);
        c1cp.A1g = AbstractC165647oU.A1P(c198069Xa, 28);
        c1cp.A1r = AbstractC165647oU.A1P(c9xw, 40);
        c1cp.A29 = AbstractC165647oU.A1P(c9xw, 24);
        c1cp.A1n = AbstractC165647oU.A1P(c9xw, 44);
        c1cp.A0l = A6M.A07(c9xw);
        c1cp.A0m = A6M.A08(c9xw);
        c1cp.A00 = AbstractC165647oU.A03(c9xw, c9xw.A08(48));
        c1cp.A2A = AbstractC165647oU.A1P(c9xw, 50);
        int iA084 = c9xw.A08(52);
        long j2 = 0;
        if ((iA084 != 0 ? C18O.A0i(c9xw, iA084) : null) == null) {
            j = 0;
        } else {
            int iA085 = c9xw.A08(52);
            j = Long.parseLong(iA085 != 0 ? C18O.A0i(c9xw, iA085) : null);
        }
        c1cp.A0K = j;
        c1cp.A2B = AbstractC165647oU.A1P(c9xw, 58);
        c1cp.A1A = AbstractC165647oU.A0Z(c9xw, 60);
        c1cp.A2N = AbstractC165647oU.A1P(c9xw, 68);
        c1cp.A28 = AbstractC165647oU.A1P(c9xw, 70);
        c1cp.A1x = AbstractC165647oU.A1P(c198069Xa, 38);
        c1cp.A00(c1crA00);
        C198129Xg c198129Xg = new C198129Xg();
        int iA086 = c9xw.A08(74);
        if (iA086 != 0) {
            AbstractC165647oU.A1G(c9xw, c198129Xg, iA086);
        } else {
            c198129Xg = null;
        }
        c1cp.A0U = A01(c198129Xg);
        c1cp.A25 = AbstractC165647oU.A1P(c9xw, 86);
        c1cp.A24 = AbstractC165647oU.A1P(c9xw, 88);
        c1cp.A1H = AbstractC165647oU.A0Z(c9xw, 78);
        c1cp.A26 = AbstractC165647oU.A1P(c9xw, 90);
        c1cp.A22 = AbstractC165647oU.A1P(c9xw, 98);
        int iA087 = c198069Xa.A08(42);
        c1cp.A03(AbstractC1920093d.A02((iA087 == 0 || (bA003 = AbstractC165647oU.A00(c198069Xa, iA087)) == 0) ? C8N0.CONTACT : bA003 != 1 ? bA003 != 2 ? C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : C8N0.NON_CONTACT : C8N0.SOFT_CONTACT));
        int iA088 = c198069Xa.A08(36);
        int iOrdinal = ((iA088 == 0 || (bA002 = AbstractC165647oU.A00(c198069Xa, iA088)) == 0) ? EnumC198399Yu.UNKNOWN : bA002 != 1 ? bA002 != 2 ? bA002 != 3 ? EnumC198399Yu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC198399Yu.CONNECTION : EnumC198399Yu.FOLLOWER : EnumC198399Yu.FRIENDS).ordinal();
        c1cp.A0s = iOrdinal != 3 ? iOrdinal != 2 ? iOrdinal != 1 ? C0RG.A00 : C0RG.A0N : C0RG.A0C : C0RG.A01;
        int iA089 = c9xw.A08(76);
        Integer num = ((iA089 == 0 || AbstractC165647oU.A00(c9xw, iA089) == 0) ? C8Mz.NOT_FOLLOWING : C8Mz.FOLLOWING).ordinal() != 1 ? C0RG.A0C : C0RG.A01;
        Preconditions.checkNotNull(num);
        c1cp.A0t = num;
        int iA0810 = c9xw.A08(92);
        c1cp.A0Z = AbstractC1920093d.A00((iA0810 == 0 || (bA00 = AbstractC165647oU.A00(c9xw, iA0810)) == 0) ? C8N1.REACHABLE : bA00 != 1 ? C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : C8N1.UNREACHABLE_USER_TYPE);
        C198099Xd c198099Xd = c207569t9.A01;
        int iA042 = c9xw.A04();
        if (iA042 != 0) {
            AbstractC165647oU.A1G(c9xw, c198099Xd, iA042);
            int iA062 = AbstractC165647oU.A06(c198099Xd, c198099Xd.A08(6));
            int iA063 = AbstractC165647oU.A06(c198099Xd, c198099Xd.A05());
            c1cp.A05 = iA062;
            c1cp.A04 = iA063;
        }
        C9Xj c9Xj = c207569t9.A03;
        int iA0811 = c198069Xa.A08(22);
        if (iA0811 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj, iA0811);
            int iA05 = c9Xj.A05();
            c1cp.A1U = iA05 != 0 ? C18O.A0i(c9Xj, iA05) : null;
        }
        C198109Xe c198109Xe = new C198109Xe();
        int iA0812 = c9xw.A08(82);
        if (iA0812 != 0) {
            AbstractC165647oU.A1G(c9xw, c198109Xe, iA0812);
            c1cp.A0A = AbstractC165647oU.A06(c198109Xe, c198109Xe.A05());
        }
        int iA0813 = c198069Xa.A08(44);
        if (iA0813 == 0) {
            c1cs = C1CS.A05;
        } else {
            byte bA004 = AbstractC165647oU.A00(c198069Xa, iA0813);
            if (bA004 == 1) {
                c1cs = C1CS.A04;
            } else if (bA004 == 2) {
                c1cs = C1CS.A02;
            } else if (bA004 == 3) {
                c1cs = C1CS.A03;
            }
        }
        c1cp.A0j = c1cs;
        c1cp.A0E = AbstractC165647oU.A06(c9xw, c9xw.A08(94));
        int iA0814 = c9xw.A08(96);
        if (!TextUtils.isEmpty(iA0814 != 0 ? C18O.A0i(c9xw, iA0814) : null)) {
            int iA0815 = c9xw.A08(96);
            j2 = Long.parseLong(iA0815 != 0 ? C18O.A0i(c9xw, iA0815) : null);
        }
        c1cp.A0F = j2;
        return new User(c1cp);
    }
}
