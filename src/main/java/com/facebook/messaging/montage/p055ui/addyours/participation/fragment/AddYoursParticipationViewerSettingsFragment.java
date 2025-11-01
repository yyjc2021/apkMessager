package com.facebook.messaging.montage.p055ui.addyours.participation.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BSk;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C22387Akn;
import p000X.C23094Ax0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29095Dn4;
import p000X.C29691Dwk;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2KS;
import p000X.C34351GJl;
import p000X.D8M;

/* loaded from: classes6.dex */
public final class AddYoursParticipationViewerSettingsFragment extends BaseMigBottomSheetDialogFragment {
    public final C273418w A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public AddYoursParticipationViewerSettingsFragment() {
        C22387Akn c22387Akn = new C22387Akn(this, 10);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C22387Akn.A00(num, c22387Akn, 11);
        C08O c08oA1G = AbstractC93734aB.A1G(C23094Ax0.class);
        this.A02 = AbstractC22352AkD.A0C(new C22387Akn(c0k4A00, 12), C29691Dwk.A01(this, c0k4A00, 45), C29691Dwk.A01(c0k4A00, null, 44), c08oA1G);
        this.A01 = AnonymousClass016.A00(num, new C29095Dn4(this));
        this.A00 = C273318u.A00(82928);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String string;
        int iA02 = C0DX.A02(1217363538);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("sticker_id")) == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Prompt Id is required");
            i = -548443469;
        } else {
            Bundle bundle3 = this.mArguments;
            if (bundle3 != null) {
                boolean z = bundle3.getBoolean(AbstractC93724aA.A00(426));
                Bundle bundle4 = this.mArguments;
                if (bundle4 != null) {
                    boolean z2 = bundle4.getBoolean("attribution_disabled");
                    C23094Ax0 c23094Ax0 = (C23094Ax0) this.A02.getValue();
                    FbUserSession fbUserSession = this.fbUserSession;
                    BSk bSk = new BSk(5, false, z, z2);
                    C24750yX.A0G(fbUserSession, 0);
                    c23094Ax0.A00 = fbUserSession;
                    c23094Ax0.A01 = string;
                    C0VW.A00(null, bSk, (C0VW) c23094Ax0.A03);
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) this.A01.getValue();
                    if (messengerStoryViewerLoggerData != null) {
                        C34351GJl.A00(null, C2KN.A05, C2KO.A08, C2KS.A08, null, D8M.A00(this.A00), messengerStoryViewerLoggerData);
                    }
                    C0DX.A08(306429322, iA02);
                    return;
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Attribution status is required");
                i = -1698004780;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Notification status is required");
                i = -1353982664;
            }
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
