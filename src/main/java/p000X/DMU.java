package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.reliability.UserFlowLogger;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DMU implements U9X {
    public EnumC25999CMt A00;
    public CLG A01;
    public boolean A02;
    public final long A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    public DMU(int i) {
        this.A06 = AbstractC22354AkF.A0B();
        this.A07 = C273318u.A00(82133);
        this.A03 = AbstractC93744aC.A0O(this.A06).generateNewFlowId(i);
        this.A00 = EnumC25999CMt.A0f;
        this.A05 = AbstractC22354AkF.A0E();
        this.A04 = AbstractC93734aB.A0d();
    }

    public static final String A00(CLT clt) {
        Integer num;
        switch (clt.ordinal()) {
            case 0:
            case 1:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                num = C0RG.A0C;
                break;
            case 2:
            case 3:
            case 8:
                num = C0RG.A0N;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                num = C0RG.A00;
                break;
        }
        switch (num.intValue()) {
            case 0:
                return "TEST1_BASELINE";
            case 1:
                return "ASYNC_PIN";
            case 2:
                return "TEST3_PIN_FIRST";
            default:
                return "TEST3_3P_FIRST";
        }
    }

    public static final void A01(FbUserSession fbUserSession, DMU dmu, EnumC25999CMt enumC25999CMt, CLT clt, Integer num) {
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(dmu.A06);
        long j = dmu.A03;
        String string = enumC25999CMt.toString();
        AbstractC22355AkG.A1T(userFlowLoggerA0O, string, j, false);
        AbstractC93744aC.A0O(dmu.A06).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
        if (clt != null) {
            AbstractC93744aC.A0O(dmu.A06).flowAnnotateWithCrucialData(j, "EXPERIMENT", A00(clt));
            UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(dmu.A06);
            int iOrdinal = clt.ordinal();
            userFlowLoggerA0O2.flowAnnotateWithCrucialData(j, "EXPERIENCE", iOrdinal != 12 ? iOrdinal != 13 ? iOrdinal != 14 ? A00(clt) : "AUTO_EB" : "USER_NOTICE_2" : "USER_NOTICE_1");
        }
        if (num != null) {
            AbstractC93744aC.A0O(dmu.A06).flowAnnotate(j, "SOFT_NUX_COUNT", num.intValue());
        }
        if (enumC25999CMt == EnumC25999CMt.A0S) {
            C273418w.A0G(dmu.A07);
        }
        if (AbstractC22357AkI.A0V(dmu.A05).A0L(fbUserSession)) {
            try {
                Context contextA00 = FbInjector.A00();
                C26737Cik c26737Cik = (C26737Cik) AbstractC272018e.A05(82169);
                C24750yX.A0F(contextA00);
                C24750yX.A0G(contextA00, 0);
                int iA04 = c26737Cik.A00.A04(contextA00);
                if (iA04 == 0) {
                    AbstractC93744aC.A0O(dmu.A06).flowMarkPoint(j, "GDRIVE_GOOGLE_SERVICES_AVAILABLE");
                } else {
                    String str = (String) AbstractC93744aC.A0h(AbstractC26688Chw.A01, iA04);
                    if (str == null) {
                        str = "ERROR_GPLAY_OTHER";
                    }
                    AbstractC93744aC.A0O(dmu.A06).flowAnnotate(j, "GDRIVE_NO_SERVICE_ERROR_CODE", String.valueOf(iA04));
                    AbstractC93744aC.A0O(dmu.A06).flowMarkPoint(j, "GDRIVE_GOOGLE_SERVICES_NOT_AVAILABLE");
                    AbstractC93744aC.A0O(dmu.A06).flowMarkPoint(j, str);
                }
            } catch (Exception e) {
                C18960nH.A0Q("SetupFlowLogger", e, "Failed to check Google Play Services availability");
                AbstractC93744aC.A0O(dmu.A06).flowMarkPoint(j, "GDRIVE_GOOGLE_SERVICES_NOT_AVAILABLE");
                AbstractC93744aC.A0O(dmu.A06).flowMarkPoint(j, "ERROR_GPLAY_OTHER");
            }
        }
        dmu.A00 = enumC25999CMt;
        dmu.A02 = true;
    }

    private final void A02(CLG clg, Function0 function0) {
        if (!this.A02) {
            C273418w.A0G(this.A07);
        }
        if (clg != null) {
            AbstractC93744aC.A0O(this.A06).flowAnnotateWithCrucialData(this.A03, "SETUP_TYPE", clg.type);
        }
        function0.invoke();
        this.A00 = EnumC25999CMt.A0f;
        this.A01 = null;
    }

    public final void A03() {
        if (!this.A02) {
            C273418w.A0G(this.A07);
        } else if (this.A00.finishEventOnBackPressed) {
            A07("EXIT_WITH_BACK_BUTTON");
        } else {
            AbstractC93744aC.A0O(this.A06).flowMarkPoint(this.A03, "EXIT_WITH_BACK_BUTTON");
        }
        this.A02 = false;
    }

    public final void A04(FbUserSession fbUserSession, CLT clt, Integer num) {
        EnumC25999CMt enumC25999CMt;
        int iOrdinal = clt.type.ordinal();
        if (iOrdinal == 0) {
            enumC25999CMt = EnumC25999CMt.A0L;
        } else if (iOrdinal == 1) {
            enumC25999CMt = EnumC25999CMt.A0B;
        } else if (iOrdinal == 2) {
            enumC25999CMt = EnumC25999CMt.A0A;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            enumC25999CMt = EnumC25999CMt.A0K;
        }
        A01(fbUserSession, this, enumC25999CMt, clt, num);
    }

    public final void A05(CLG clg) {
        A02(clg, C29688Dwh.A01(this, 31));
    }

    public final void A06(CLG clg) {
        if (this.A01 == null) {
            this.A01 = clg;
            A0D("ATTEMPTED_SETUP_TYPE", clg.toString());
        }
    }

    public final void A07(String str) {
        A02(null, new C22410AlA(str, this, 25));
    }

    public final void A08(String str) {
        C24750yX.A0G(str, 0);
        A02(null, new C22410AlA(str, this, 26));
    }

    public final void A09(String str) {
        AbstractC93744aC.A0O(this.A06).flowMarkPoint(this.A03, str);
    }

    public final void A0A(String str) {
        A0D("LAST_SCREEN", AbstractC10760Rg.A0Z(str, C0CQ.A03(String.valueOf(C273418w.A00(this.A04)), 5)));
    }

    public final void A0B(String str, int i) {
        AbstractC93744aC.A0O(this.A06).flowAnnotate(this.A03, str, i);
    }

    public final void A0C(String str, String str2) {
        C24750yX.A0G(str2, 1);
        AbstractC93744aC.A0O(this.A06).flowAnnotate(this.A03, str, str2);
    }

    public final void A0D(String str, String str2) {
        C24750yX.A0G(str2, 1);
        AbstractC93744aC.A0O(this.A06).flowAnnotateWithCrucialData(this.A03, str, str2);
    }

    @Override // p000X.U9X
    public void AV0(String str, String str2) {
        C24750yX.A0I(str, str2);
        AbstractC93744aC.A0O(this.A06).flowAnnotate(this.A03, str, str2);
    }

    @Override // p000X.U9X
    public void AV3(String str) {
        C24750yX.A0G(str, 0);
        A09(str);
    }

    public DMU() {
        this(231354803);
    }
}
