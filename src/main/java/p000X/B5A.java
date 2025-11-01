package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B5A extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "PromptAddResponseFragment";
    public FbUserSession A00;
    public LithoView A01;
    public PromptArgs A02;
    public CYZ A03;
    public Integer A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A06 = AbstractC22354AkF.A0I();
    public final C273418w A07 = C18N.A0L();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -855197449);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A01 = AbstractC22360AkL.A0Q(this);
        this.A00 = C18P.A0L(this);
        this.A03 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
        LithoView lithoView = this.A01;
        C24750yX.A0K(lithoView, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        C0DX.A08(1142084727, iA05);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1510624892);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(330445184, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00ad  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Bundle bundle2;
        String string2;
        ThreadKey threadKeyA07;
        Integer num;
        String string3;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (string = bundle3.getString("arg_prompt_title")) == null || (bundle2 = this.mArguments) == null || (string2 = bundle2.getString("arg_prompt_id")) == null) {
            return;
        }
        Bundle bundle4 = this.mArguments;
        long j = bundle4 != null ? bundle4.getLong("prompt_expiration_in_ms") : 0L;
        Bundle bundle5 = this.mArguments;
        if (bundle5 != null) {
            long j2 = bundle5.getLong("thread_id");
            threadKeyA07 = Long.valueOf(j2) != null ? ThreadKey.A07(j2) : null;
        }
        Bundle bundle6 = this.mArguments;
        boolean z = bundle6 != null ? bundle6.getBoolean("is_viewer_creator") : false;
        if (string.length() == 0 || string2.length() == 0 || threadKeyA07 == null) {
            return;
        }
        Bundle bundle7 = this.mArguments;
        if (bundle7 == null || (string3 = bundle7.getString("entry_point")) == null) {
            num = C0RG.A0C;
        } else if (string3.equals("DXMA_ADD_RESPONSE_BUTTON")) {
            num = C0RG.A00;
        } else if (string3.equals("RESPONSE_SHEET_ADD_RESPONSE_BUTTON")) {
            num = C0RG.A01;
        } else {
            if (!string3.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                throw AnonymousClass001.A0L(string3);
            }
            num = C0RG.A0C;
        }
        this.A04 = num;
        this.A02 = new PromptArgs(threadKeyA07, string, string2, null, j, z, false);
        boolean zAc7 = C273418w.A0B(this.A07).Ac7(C1DM.A1I, true);
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
            C24750yX.A0G(migColorSchemeA0o, 2);
            C24628Bir c24628Bir = new C24628Bir();
            c24628Bir.A00 = fbUserSession;
            c24628Bir.A02 = migColorSchemeA0o;
            c24628Bir.A01 = this;
            c24628Bir.A03 = string;
            c24628Bir.A04 = string2;
            c24628Bir.A05 = zAc7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24628Bir);
        }
    }
}
