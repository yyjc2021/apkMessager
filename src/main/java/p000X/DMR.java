package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes6.dex */
public final class DMR implements U9X {
    public EnumC25999CMt A00;
    public boolean A01;
    public final long A02;
    public final C273418w A03;
    public final C273418w A04;

    public DMR() {
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        this.A03 = c273418wA0B;
        this.A02 = AbstractC93744aC.A0O(c273418wA0B).generateNewFlowId(231347097);
        this.A04 = C273318u.A00(82133);
        this.A00 = EnumC25999CMt.A0f;
    }

    public final void A00(FbUserSession fbUserSession, Integer num) {
        String str;
        C24750yX.A0I(fbUserSession, num);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A03);
        long j = this.A02;
        switch (num.intValue()) {
            case 4:
                str = "GOOGLE_DRIVE";
                break;
            case 5:
                str = "ONE_TIME_CODE";
                break;
            case 6:
                str = "PASSKEY";
                break;
            default:
                str = "GOOGLE_AUTO_BACKUP";
                break;
        }
        userFlowLoggerA0O.flowAnnotateWithCrucialData(j, "ATTEMPTED_RESTORE_TYPE", str);
    }

    public final void A01(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        A08(str);
        AbstractC93744aC.A0O(this.A03).flowEndCancel(this.A02, CancelReason.USER_CANCELLED);
        this.A01 = false;
    }

    public final void A02(FbUserSession fbUserSession, String str) {
        C18O.A1K(fbUserSession, 0, str);
        A08(str);
        AbstractC93744aC.A0O(this.A03).flowEndFail(this.A02, CancelReason.SYSTEM_CANCELLED, str);
        this.A01 = false;
    }

    public final void A03(FbUserSession fbUserSession, String str, String str2) {
        AbstractC93754aD.A1K(fbUserSession, str2);
        if (!this.A01) {
            C273418w.A0G(this.A04);
        }
        AbstractC93744aC.A0O(this.A03).flowAnnotate(this.A02, str, str2);
    }

    public final void A04(EnumC25999CMt enumC25999CMt, Integer num) {
        String str;
        C24750yX.A0H(enumC25999CMt, 1, num);
        this.A00 = enumC25999CMt;
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A03);
        long j = this.A02;
        String string = enumC25999CMt.toString();
        AbstractC22359AkK.A1R(userFlowLoggerA0O, string, j);
        AbstractC93744aC.A0O(this.A03).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
        UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(this.A03);
        switch (num.intValue()) {
            case 1:
                str = "TEST3";
                break;
            case 2:
                str = "HIGH_FRICTION";
                break;
            default:
                str = "FBP";
                break;
        }
        userFlowLoggerA0O2.flowAnnotateWithCrucialData(j, "EXPERIMENT", str);
        this.A01 = true;
    }

    public final void A05(Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A03);
        long j = this.A02;
        switch (num.intValue()) {
            case 0:
                str = "SUCCESS";
                break;
            case 1:
                str = "FAILED";
                break;
            default:
                str = "TIMED_OUT";
                break;
        }
        userFlowLoggerA0O.flowAnnotateWithCrucialData(j, "AUTO_RESTORE_STATUS", str);
    }

    public final void A06(Integer num) {
        if (!this.A01) {
            C273418w.A0G(this.A04);
        }
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A03);
        long j = this.A02;
        userFlowLoggerA0O.flowAnnotateWithCrucialData(j, AbstractC165597oP.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS), AbstractC26377CcT.A00(num));
        AbstractC93744aC.A0O(this.A03).flowEndSuccess(j);
        this.A01 = false;
    }

    public final void A07(Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A03);
        long j = this.A02;
        switch (num.intValue()) {
            case 0:
                str = "HIGH_FRICTION";
                break;
            case 1:
                str = "LOW_FRICTION";
                break;
            case 2:
                str = "CONTEXTUAL";
                break;
            case 3:
                str = "FBP";
                break;
            case 4:
                str = "EVERGREEN_NUX";
                break;
            case 5:
                str = "EOTR_NO_RESTORE_OPTIONS";
                break;
            default:
                str = "OTC_ONLY";
                break;
        }
        userFlowLoggerA0O.flowAnnotateWithCrucialData(j, "EXPERIENCE", str);
    }

    public final void A08(String str) {
        C24750yX.A0G(str, 1);
        if (!this.A01) {
            C273418w.A0G(this.A04);
        }
        AbstractC93744aC.A0O(this.A03).flowMarkPoint(this.A02, str);
    }

    public final void A09(String str) {
        AbstractC93744aC.A0O(this.A03).flowAnnotate(this.A02, "EB_DEVICE_ID_KEY", str);
    }

    @Override // p000X.U9X
    public void AV0(String str, String str2) {
        C24750yX.A0I(str, str2);
        AbstractC93744aC.A0O(this.A03).flowAnnotate(this.A02, str, str2);
    }

    @Override // p000X.U9X
    public void AV3(String str) {
        C24750yX.A0G(str, 0);
        AbstractC93744aC.A0O(this.A03).flowMarkPoint(this.A02, str);
    }
}
