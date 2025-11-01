package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.markreadmenuitem;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1072752b;
import p000X.C117575fp;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.ECF;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class ConfirmReadDialog extends ConfirmActionDialogFragment {
    public ThreadSummary A00;
    public C117575fp A01;
    public FbUserSession A02;
    public C1072752b A03;

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-244242182);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A01 = (C117575fp) C1C7.A05(fbUserSessionA0L, 49297);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession != null) {
                this.A03 = (C1072752b) C1C7.A05(fbUserSession, 49244);
                Bundle bundle2 = this.mArguments;
                ThreadSummary threadSummary = (ThreadSummary) (bundle2 != null ? bundle2.getParcelable("thread_summary") : null);
                if (threadSummary == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A08(579583982, iA02);
                    throw illegalStateExceptionA0O;
                }
                this.A00 = threadSummary;
                G5D g5d = new G5D(requireContext().getString(2132034114), requireContext().getString(2132034114));
                Context contextRequireContext = requireContext();
                C1072752b c1072752b = this.A03;
                if (c1072752b == null) {
                    str = "threadRecipientUtil";
                } else {
                    ThreadSummary threadSummary2 = this.A00;
                    if (threadSummary2 != null) {
                        ThreadKey threadKey = threadSummary2.A0i;
                        g5d.A03 = C18O.A0f(contextRequireContext, threadKey == null ? null : c1072752b.A02.A01(c1072752b.A02(threadKey)), 2132034115);
                        ECF.A1S(this, g5d);
                        C0DX.A08(-1120801839, iA02);
                        return;
                    }
                    str = "threadSummary";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
