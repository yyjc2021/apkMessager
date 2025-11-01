package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CuQ */
/* loaded from: classes6.dex */
public final class C27403CuQ {
    public void A00(Context context, AbstractC10740Re abstractC10740Re, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 2);
        if (!threadKey.A1N()) {
            ((GQC) AbstractC272018e.A05(99868)).A01(context, abstractC10740Re, fbUserSession, threadKey, FLD.A08);
            return;
        }
        View view = fragment.mView;
        if (view != null) {
            AbstractC165637oT.A0Z(threadKey, AbstractC272018e.A07(context, 99300)).A03(new C28101DLv(view, 4));
        }
    }
}
