package p000X;

import android.app.Dialog;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.safetywarning.BlockedParticipantAddedDialogFragment;

/* renamed from: X.98e */
/* loaded from: classes5.dex */
public final class C1929098e {
    public BlockedParticipantAddedDialogFragment A00;
    public final C1Ae A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C1929098e(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 66427);
        this.A04 = C273318u.A03(interfaceC76673fl, 66826);
        this.A03 = C273318u.A03(interfaceC76673fl, 98813);
    }

    public static final void A00(FbUserSession fbUserSession, C1929098e c1929098e) {
        DialogC39082Ift dialogC39082Ift;
        ((C8JU) AbstractC165617oR.A0m(c1929098e.A01, fbUserSession, 66083)).A02(false);
        BlockedParticipantAddedDialogFragment blockedParticipantAddedDialogFragment = c1929098e.A00;
        if (blockedParticipantAddedDialogFragment == null || blockedParticipantAddedDialogFragment.mFragmentManager == null) {
            return;
        }
        Dialog dialog = blockedParticipantAddedDialogFragment.mDialog;
        if ((dialog instanceof DialogC39082Ift) && (dialogC39082Ift = (DialogC39082Ift) dialog) != null) {
            dialogC39082Ift.A04();
        }
        blockedParticipantAddedDialogFragment.A0z();
    }
}
