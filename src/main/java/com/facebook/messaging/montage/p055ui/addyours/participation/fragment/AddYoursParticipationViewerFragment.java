package com.facebook.messaging.montage.p055ui.addyours.participation.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC071909t;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C03R;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22387Akn;
import p000X.C23097Ax3;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29026Dlo;
import p000X.C29094Dn3;
import p000X.C29691Dwk;
import p000X.C29959E3a;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2KS;
import p000X.C34351GJl;
import p000X.D8M;

/* loaded from: classes6.dex */
public final class AddYoursParticipationViewerFragment extends BaseMigBottomSheetDialogFragment {
    public boolean A00;
    public final C273418w A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function1 A08;

    public AddYoursParticipationViewerFragment() {
        C22387Akn c22387Akn = new C22387Akn(this, 7);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C22387Akn.A00(num, c22387Akn, 8);
        C08O c08oA1G = AbstractC93734aB.A1G(C23097Ax3.class);
        this.A03 = AbstractC22352AkD.A0C(new C22387Akn(c0k4A00, 9), C29691Dwk.A01(this, c0k4A00, 43), C29691Dwk.A01(c0k4A00, null, 42), c08oA1G);
        this.A02 = AnonymousClass016.A00(num, new C29094Dn3(this));
        this.A01 = C273318u.A00(82928);
        this.A07 = new C22387Akn(this, 6);
        this.A06 = new C22387Akn(this, 5);
        this.A05 = new C22387Akn(this, 4);
        this.A08 = new C29959E3a(this, 6);
        this.A04 = new C22387Akn(this, 3);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalArgumentException illegalArgumentExceptionA0L;
        int i;
        String string;
        String string2;
        int iA02 = C0DX.A02(-321870366);
        super.onCreate(bundle);
        this.overrideColorScheme = AbstractC22361AkM.A0W(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("REQUEST_PROMPT_ID")) == null) {
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Prompt ID is required");
            i = -1443861059;
        } else {
            Bundle bundle3 = this.mArguments;
            if (bundle3 != null && (string2 = bundle3.getString("REQUEST_PROMPT_TEXT")) != null) {
                C23097Ax3 c23097Ax3 = (C23097Ax3) this.A03.getValue();
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession = this.fbUserSession;
                C24750yX.A0G(fbUserSession, 1);
                if (c23097Ax3.A00 == null) {
                    c23097Ax3.A00 = fbUserSession;
                    c23097Ax3.A02 = string;
                    AbstractC42681u7.A02(null, null, new C29026Dlo(c23097Ax3, fbUserSession, contextRequireContext, string, AbstractC22355AkG.A0z(c23097Ax3.A0C, string2), 12), ViewModelKt.getViewModelScope(c23097Ax3), 3);
                }
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) this.A02.getValue();
                if (messengerStoryViewerLoggerData != null) {
                    C34351GJl.A00(null, C2KN.A05, C2KO.A0o, C2KS.A0a, null, D8M.A00(this.A01), messengerStoryViewerLoggerData);
                }
                C0DX.A08(2095346537, iA02);
                return;
            }
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Prompt Text is required");
            i = -1364391861;
        }
        C0DX.A08(i, iA02);
        throw illegalArgumentExceptionA0L;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-24681138);
        super.onDestroy();
        C03R c03rA17 = C18N.A17("RESPONSE_ID_ADD_YOURS_CLICK", Boolean.valueOf(this.A00));
        Bundle bundle = this.mArguments;
        AbstractC22354AkF.A14(AbstractC071909t.A00(AbstractC22356AkH.A1b("RESPONSE_STORY_ID", bundle != null ? bundle.getString("REQUEST_STORY_ID") : null, c03rA17)), this, "FragmentDismissedRequestKey");
        C0DX.A08(-1806806196, iA02);
    }
}
