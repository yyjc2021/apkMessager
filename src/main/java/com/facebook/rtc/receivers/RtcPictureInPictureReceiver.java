package com.facebook.rtc.receivers;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC193689Ce;
import p000X.AbstractC29061Hl;
import p000X.C185128nE;
import p000X.C209149wt;
import p000X.C209619xx;
import p000X.C40611px;
import p000X.EnumC32517FNt;
import p000X.FOQ;
import p000X.FOS;

/* loaded from: classes5.dex */
public final class RtcPictureInPictureReceiver extends AbstractC193689Ce {
    public RtcPictureInPictureReceiver() {
        super("RTC_PIP_END_CALL_ACTION", "RTC_PIP_TOGGLE_MUTE_MIC_ACTION", "RTC_PIP_TOGGLE_CAMERA_ACTION", "RTC_PIP_TOGGLE_SPEAKER_ACTION");
    }

    public static final void A00(FOS fos, EnumC32517FNt enumC32517FNt, FOQ foq, FbUserSession fbUserSession) {
        C185128nE c185128nE = (C185128nE) AbstractC29061Hl.A06(fbUserSession, 67152);
        C40611px c40611px = (C40611px) AbstractC29061Hl.A06(fbUserSession, 66479);
        C209149wt c209149wt = new C209149wt();
        c209149wt.A00 = fos;
        c209149wt.A00(enumC32517FNt);
        c209149wt.A02 = foq;
        c209149wt.A05 = c40611px.A09();
        c185128nE.A03(new C209619xx(c209149wt));
    }
}
