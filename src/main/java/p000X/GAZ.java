package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GAZ {
    public final View.OnClickListener A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FYU A02;
    public final /* synthetic */ boolean A03;

    public GAZ(View view, FbUserSession fbUserSession, FYU fyu, ThreadSummary threadSummary, boolean z) {
        this.A03 = z;
        this.A02 = fyu;
        this.A01 = view;
        this.A00 = new ViewOnClickListenerC48799NbC(1, fbUserSession, threadSummary, z);
    }

    public void A00() {
        if (this.A03) {
            FYU fyu = this.A02;
            C93834aM c93834aM = (C93834aM) C273418w.A0D(fyu.A03);
            View view = this.A01;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(fyu.A02);
            Context context = fyu.A00;
            c93834aM.A01(this.A00, view, migColorSchemeA0o, null, C18N.A0t(context, 2132034105), context.getString(2132034106), -1);
        }
    }
}
