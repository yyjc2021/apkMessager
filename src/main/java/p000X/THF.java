package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.common.zerobalance.ZeroBalanceUrlConfig;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class THF {
    public final Context A07;
    public final C0M4 A08 = AbstractC93744aC.A0F();
    public final C0M4 A0C = C271818c.A00(148495);
    public final Object A09 = AnonymousClass001.A0S();
    public C59352Tmo A03 = null;
    public InterfaceC60132U9w A02 = null;
    public String A06 = null;
    public final C0M4 A0A = AbstractC93744aC.A0G();
    public final C0M4 A0B = C271818c.A00(65750);
    public Set A04 = Collections.newSetFromMap(AbstractC50863Ofy.A15());
    public long A01 = -1;
    public long A00 = 0;
    public boolean A05 = false;

    public THF(Context context) {
        this.A07 = context;
    }

    public abstract Integer A00(String str);

    public void A01(EnumC57432hl enumC57432hl) {
        synchronized (this.A09) {
            if (this.A06 == null) {
                ((C0NH) this.A0A.get()).DBI("ZeroBalanceDetectionControllerV3", "Detection Trigger is null");
            } else {
                Iterator it = this.A04.iterator();
                while (it.hasNext()) {
                    ((C57472hp) it.next()).A00(enumC57432hl, this.A06);
                }
            }
        }
    }

    public void A02(InterfaceC60132U9w interfaceC60132U9w) {
        synchronized (this.A09) {
            this.A05 = false;
            this.A06 = null;
            C59352Tmo c59352Tmo = this.A03;
            c59352Tmo.getClass();
            if (interfaceC60132U9w != null) {
                c59352Tmo.A0B.remove(interfaceC60132U9w);
            }
            this.A03 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106 A[Catch: all -> 0x0197, TryCatch #0 {, blocks: (B:76:0x0005, B:79:0x0081, B:81:0x00ac, B:86:0x00c4, B:87:0x00c7, B:92:0x00df, B:97:0x00f5, B:98:0x0100, B:100:0x0106, B:102:0x011d, B:108:0x012a, B:111:0x0136, B:112:0x013d, B:113:0x0143, B:115:0x0151, B:124:0x0167, B:125:0x0169, B:121:0x015e, B:122:0x0161, B:123:0x0164, B:126:0x017d, B:127:0x0183, B:129:0x0189, B:130:0x0193, B:131:0x0195), top: B:136:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0164 A[Catch: all -> 0x0197, TryCatch #0 {, blocks: (B:76:0x0005, B:79:0x0081, B:81:0x00ac, B:86:0x00c4, B:87:0x00c7, B:92:0x00df, B:97:0x00f5, B:98:0x0100, B:100:0x0106, B:102:0x011d, B:108:0x012a, B:111:0x0136, B:112:0x013d, B:113:0x0143, B:115:0x0151, B:124:0x0167, B:125:0x0169, B:121:0x015e, B:122:0x0161, B:123:0x0164, B:126:0x017d, B:127:0x0183, B:129:0x0189, B:130:0x0193, B:131:0x0195), top: B:136:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0189 A[Catch: all -> 0x0197, LOOP:1: B:127:0x0183->B:129:0x0189, LOOP_END, TryCatch #0 {, blocks: (B:76:0x0005, B:79:0x0081, B:81:0x00ac, B:86:0x00c4, B:87:0x00c7, B:92:0x00df, B:97:0x00f5, B:98:0x0100, B:100:0x0106, B:102:0x011d, B:108:0x012a, B:111:0x0136, B:112:0x013d, B:113:0x0143, B:115:0x0151, B:124:0x0167, B:125:0x0169, B:121:0x015e, B:122:0x0161, B:123:0x0164, B:126:0x017d, B:127:0x0183, B:129:0x0189, B:130:0x0193, B:131:0x0195), top: B:136:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00f4 A[PHI: r8
      0x00f4: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v8 java.lang.String) binds: [B:93:0x00ee, B:95:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(InterfaceC60132U9w interfaceC60132U9w, Integer num, String str) {
        int iIntValue;
        Iterator itA0v;
        Iterator itA0u;
        int i;
        boolean z;
        synchronized (this.A09) {
            this.A02 = interfaceC60132U9w;
            this.A06 = str;
            this.A05 = true;
            this.A01 = this.A00;
            this.A00 = ((C0Js) this.A0B.get()).now();
            Context context = this.A07;
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
            C59352Tmo c59352Tmo = new C59352Tmo();
            c59352Tmo.A06 = C271818c.A00(16691);
            C271818c c271818cA00 = C271818c.A00(148495);
            c59352Tmo.A05 = c271818cA00;
            c59352Tmo.A07 = ((C58421TEp) c271818cA00.get()).A00();
            c59352Tmo.A01 = -1;
            c59352Tmo.A02 = -1;
            c59352Tmo.A00 = -1;
            c59352Tmo.A04 = fbUserSessionA0N;
            c59352Tmo.A0B = Collections.newSetFromMap(AbstractC50863Ofy.A15());
            c59352Tmo.A0A = AnonymousClass001.A0w();
            c59352Tmo.A09 = AnonymousClass001.A0w();
            c59352Tmo.A08 = num;
            c59352Tmo.A03 = context;
            c59352Tmo.A0C = new AtomicInteger(((C40691qE) c59352Tmo.A06.get()).A05("external_zbd") ? 3 : 2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c59352Tmo.A0B.add(interfaceC60132U9w);
            c59352Tmo.A07 = ((C58421TEp) c59352Tmo.A05.get()).A00();
            if (((C40691qE) c59352Tmo.A06.get()).A05("external_zbd")) {
                Map map = c59352Tmo.A0A;
                SU4 su4 = SU4.PAID_EXTERNAL;
                ZeroBalanceUrlConfig zeroBalanceUrlConfig = c59352Tmo.A07;
                Integer num2 = c59352Tmo.A08;
                String str2 = zeroBalanceUrlConfig.mTimeoutExternalUrl;
                String str3 = zeroBalanceUrlConfig.mRedirectedExternalUrl;
                int iIntValue2 = num2.intValue();
                if (iIntValue2 == 0) {
                    str3 = str2;
                    map.put(su4, str3);
                } else {
                    if (iIntValue2 != 1) {
                        str2 = "";
                        str3 = str2;
                    }
                    map.put(su4, str3);
                }
            }
            Map map2 = c59352Tmo.A0A;
            SU4 su42 = SU4.FREE;
            ZeroBalanceUrlConfig zeroBalanceUrlConfig2 = c59352Tmo.A07;
            Integer num3 = c59352Tmo.A08;
            String str4 = zeroBalanceUrlConfig2.mTimeoutFreeUrl;
            String str5 = zeroBalanceUrlConfig2.mRedirectedFreeUrl;
            int iIntValue3 = num3.intValue();
            if (iIntValue3 == 0) {
                str5 = str4;
                map2.put(su42, str5);
                SU4 su43 = SU4.PAID_INTERNAL;
                ZeroBalanceUrlConfig zeroBalanceUrlConfig3 = c59352Tmo.A07;
                String str6 = zeroBalanceUrlConfig3.mTimeoutPaidUrl;
                String str7 = zeroBalanceUrlConfig3.mRedirectedPaidUrl;
                iIntValue = num3.intValue();
                if (iIntValue == 0) {
                    str7 = str6;
                    map2.put(su43, str7);
                    FbUserSession fbUserSession = c59352Tmo.A04;
                    itA0v = C18O.A0v(c59352Tmo.A0A);
                    while (itA0v.hasNext()) {
                        SU4 su44 = (SU4) itA0v.next();
                        String strA0c = AnonymousClass001.A0c(su44, c59352Tmo.A0A);
                        strA0c.getClass();
                        C2mC c2mC = AbstractC59312mB.A04;
                        if (c2mC.A04(fbUserSession) && c59352Tmo.A08 == C0RG.A01) {
                            if (su44 != su42) {
                                z = su44 != su43;
                            }
                            C24750yX.A0G(fbUserSession, 0);
                            if (c2mC.A04(fbUserSession)) {
                                strA0c = z ? C18M.A00(1394) : C18M.A00(1385);
                            }
                        }
                        ZeroBalanceUrlConfig zeroBalanceUrlConfig4 = c59352Tmo.A07;
                        int i2 = zeroBalanceUrlConfig4.mPingTimeoutSeconds;
                        if (c59352Tmo.A08.equals(C0RG.A00)) {
                            int iOrdinal = su44.ordinal();
                            if (iOrdinal == 0) {
                                i = zeroBalanceUrlConfig4.mTimeoutTotalFreePingsRetries;
                            } else if (iOrdinal == 1) {
                                i = zeroBalanceUrlConfig4.mTimeoutTotalPaidPingsRetries;
                            } else if (iOrdinal == 2) {
                                i = zeroBalanceUrlConfig4.mTimeoutTotalExternalPingsRetries;
                            }
                        } else {
                            i = zeroBalanceUrlConfig4.mRedirectTotalPingRetries;
                        }
                        TMh tMh = new TMh(c59352Tmo.A03, su44, strA0c, i2, i);
                        c59352Tmo.A09.put(su44, tMh);
                        tMh.A02.add(c59352Tmo);
                    }
                    itA0u = C18O.A0u(c59352Tmo.A09);
                    while (itA0u.hasNext()) {
                        ((TMh) itA0u.next()).A00();
                    }
                    this.A03 = c59352Tmo;
                } else {
                    if (iIntValue != 1) {
                        str6 = "";
                        str7 = str6;
                    }
                    map2.put(su43, str7);
                    FbUserSession fbUserSession2 = c59352Tmo.A04;
                    itA0v = C18O.A0v(c59352Tmo.A0A);
                    while (itA0v.hasNext()) {
                    }
                    itA0u = C18O.A0u(c59352Tmo.A09);
                    while (itA0u.hasNext()) {
                    }
                    this.A03 = c59352Tmo;
                }
            } else {
                if (iIntValue3 != 1) {
                    str4 = "";
                    str5 = str4;
                }
                map2.put(su42, str5);
                SU4 su432 = SU4.PAID_INTERNAL;
                ZeroBalanceUrlConfig zeroBalanceUrlConfig32 = c59352Tmo.A07;
                String str62 = zeroBalanceUrlConfig32.mTimeoutPaidUrl;
                String str72 = zeroBalanceUrlConfig32.mRedirectedPaidUrl;
                iIntValue = num3.intValue();
                if (iIntValue == 0) {
                }
            }
        }
    }

    public boolean A04() {
        boolean zA1S;
        synchronized (this.A09) {
            zA1S = AbstractC93754aD.A1S(((((C0Js) this.A0B.get()).now() - this.A00) > (((C58421TEp) this.A0C.get()).A00().mZbDisableInterval * 1000) ? 1 : ((((C0Js) this.A0B.get()).now() - this.A00) == (((C58421TEp) this.A0C.get()).A00().mZbDisableInterval * 1000) ? 0 : -1)));
        }
        return zA1S;
    }
}
