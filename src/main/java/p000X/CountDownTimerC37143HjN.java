package p000X;

import android.app.Dialog;
import android.os.CountDownTimer;

/* renamed from: X.HjN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CountDownTimerC37143HjN extends CountDownTimer {
    public final /* synthetic */ Dialog A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ KH3 A02;
    public final /* synthetic */ JYO A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC37143HjN(Dialog dialog, C41681s6 c41681s6, KH3 kh3, JYO jyo, long j, long j2) {
        super(j, j2);
        this.A03 = jyo;
        this.A02 = kh3;
        this.A01 = c41681s6;
        this.A00 = dialog;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        try {
            JYO jyo = this.A03;
            if (jyo.A01(this.A02)) {
                C41681s6 c41681s6 = this.A01;
                InterfaceC44136Krg interfaceC44136Krg = jyo.A07;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22360AkL.A0S(interfaceC44136Krg), "updateState:SurveyPageComponent.updateCurrentPage");
                }
            }
        } catch (C79303mM e) {
            C18960nH.A0M("Survey Remix: ", "%s: Processing the page %s violated the state machine. %s", e, "Survey Remix: ", this.A02, "PLEASE FIX. Dismissing for user so the user isn't stuck in a bad UI state.");
            this.A00.dismiss();
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
    }
}
