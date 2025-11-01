package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes7.dex */
public final class F0e extends C34981f7 {
    public final /* synthetic */ EVi A00;

    public F0e(EVi eVi) {
        this.A00 = eVi;
    }

    @Override // p000X.C34981f7, p000X.C4D8
    public void Cg8(ThreadViewParams threadViewParams) {
        ThreadKey threadKey = threadViewParams.A08;
        if (threadKey != null) {
            EVi eVi = this.A00;
            if (threadKey.equals(eVi.requireActivity().getIntent().getParcelableExtra("thread_key"))) {
                eVi.requireActivity().finish();
                return;
            }
            C34442GSc c34442GSc = (C34442GSc) AbstractC165617oR.A0l(eVi, 100091);
            FbUserSession fbUserSession = eVi.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c34442GSc.A05(eVi.requireContext(), fbUserSession, threadKey);
        }
    }
}
