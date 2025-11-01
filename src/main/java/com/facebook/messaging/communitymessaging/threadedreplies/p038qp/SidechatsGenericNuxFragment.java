package com.facebook.messaging.communitymessaging.threadedreplies.p038qp;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.io.Serializable;
import p000X.A0O;
import p000X.AbstractC165597oP;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C26811Cjw;
import p000X.C272118f;
import p000X.C27395CuI;
import p000X.CL9;

/* loaded from: classes6.dex */
public final class SidechatsGenericNuxFragment extends MigBottomSheetDialogFragment {
    public static final C27395CuI A04 = new C27395CuI();
    public CL9 A00;
    public A0O A01;
    public ThreadKey A02;
    public final C26811Cjw A03 = new C26811Cjw(this);

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Parcelable.Creator creator;
        String str;
        C24750yX.A0G(view, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(ThreadKey.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(ThreadKey.class);
            }
            ThreadKey threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundle2, creator, ThreadKey.class, AbstractC93724aA.A00(8));
            if (threadKey != null) {
                this.A02 = threadKey;
                Serializable serializable = requireArguments().getSerializable("entry_point");
                C24750yX.A0K(serializable, AbstractC165597oP.A00(655));
                this.A00 = (CL9) serializable;
                A0O a0o = (A0O) C272118f.A01(69537);
                this.A01 = a0o;
                if (a0o == null) {
                    str = "falcoLogger";
                } else {
                    FbUserSession fbUserSession = this.fbUserSession;
                    ThreadKey threadKey2 = this.A02;
                    if (threadKey2 == null) {
                        str = "parentThreadKey";
                    } else {
                        long jA0w = threadKey2.A0w();
                        CL9 cl9 = this.A00;
                        if (cl9 != null) {
                            String str2 = cl9.parentSurface;
                            C24750yX.A0H(fbUserSession, 0, str2);
                            A0O.A00(a0o).A02(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(jA0w), null, null, "sidechat_nux", "contextual_upsell_nux", str2, null, null));
                            super.onViewCreated(view, bundle);
                            return;
                        }
                        str = "entryPoint";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        throw AnonymousClass001.A0O();
    }
}
