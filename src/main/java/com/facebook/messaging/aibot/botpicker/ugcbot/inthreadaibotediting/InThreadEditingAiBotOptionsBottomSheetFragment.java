package com.facebook.messaging.aibot.botpicker.ugcbot.inthreadaibotediting;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22433AlX;
import p000X.C24750yX;
import p000X.C25213BsQ;
import p000X.C62112rg;
import p000X.DA3;
import p000X.InterfaceC34511e5;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class InThreadEditingAiBotOptionsBottomSheetFragment extends BaseMigBottomSheetDialogFragment implements InterfaceC34511e5 {
    public LithoView A00;
    public MigColorScheme A01;
    public InterfaceC875145m A02;
    public final DA3 A03 = (DA3) AbstractC272018e.A05(82350);

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        C24750yX.A0G(interfaceC875145m, 0);
        this.A02 = interfaceC875145m;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2062542049);
        super.onCreate(bundle);
        this.A01 = AbstractC22362AkN.A0k(this);
        C0DX.A08(156059647, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-34251596);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-359911581, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        boolean z = bundle2 != null ? bundle2.getBoolean("InThreadEditingAiBotOptionsBottomSheetFragment.is_first_bot_message") : false;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (string = bundle3.getString("InThreadEditingAiBotOptionsBottomSheetFragment.persona_id")) == null) {
            string = "";
        }
        DA3 da3 = this.A03;
        List listA1H = AbstractC16250gj.A1H(z ? new String[]{"AI_BOT_INTRO_EDITING", "AI_BOT_ICEBREAKERS_EDITING", "AI_BOT_WELCOME_MESSAGES_EDITING"} : new String[]{"AI_BOT_INSTRUCTION_EDITING", "AI_BOT_EXAMPLE_DIALOG_EDITING"});
        C62112rg c62112rgA02 = DA3.A02(da3);
        if (c62112rgA02.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA02, "in_thread_editing_bottom_sheet_shown");
            AbstractC22362AkN.A1J(c62112rgA02, "persona_id", string, AbstractC165617oR.A0z(listA1H, "edit_types"));
            AbstractC22359AkK.A1G(c62112rgA02);
        }
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            long j = C25213BsQ.A04;
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            Bundle bundle4 = this.mArguments;
            boolean z2 = bundle4 != null ? bundle4.getBoolean("InThreadEditingAiBotOptionsBottomSheetFragment.is_first_bot_message", false) : false;
            C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 20);
            C24750yX.A0G(fbUserSessionA0L, 1);
            C25213BsQ c25213BsQ = new C25213BsQ();
            c25213BsQ.A00 = fbUserSessionA0L;
            c25213BsQ.A01 = migColorScheme;
            c25213BsQ.A03 = z2;
            c25213BsQ.A02 = c22433AlXA0v;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25213BsQ);
        }
    }
}
