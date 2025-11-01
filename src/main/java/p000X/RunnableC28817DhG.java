package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DhG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28817DhG implements Runnable {
    public static final String __redex_internal_original_name = "DeleteThreadDialogFragment$maybeLaunchDeletionFlow$1$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ DeleteThreadDialogFragment A02;

    public RunnableC28817DhG(View view, View view2, DeleteThreadDialogFragment deleteThreadDialogFragment) {
        this.A02 = deleteThreadDialogFragment;
        this.A01 = view;
        this.A00 = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A02.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        View view = this.A01;
        View view2 = this.A00;
        Context context = view.getContext();
        if (context == null || !C18N.A1X(C1CO.A08(), 36323534854705441L)) {
            return;
        }
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C93834aM c93834aMA0g = AbstractC22359AkK.A0g(context);
        C0M4 c0m4 = AbstractC26646ChF.A00.A00;
        long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(586026349);
        C18O.A1I(AbstractC22355AkG.A0b(c0m4), "bulk_thread_deletion_toast", jGenerateNewFlowId, false);
        AbstractC22355AkG.A0b(c0m4).flowMarkPoint(jGenerateNewFlowId, "deletion_toast_impression");
        c93834aMA0g.A00(new DFF(context, fbUserSession, jGenerateNewFlowId), view, view2, migColorSchemeA0Y, new CHN(jGenerateNewFlowId), C18N.A0t(context, 2132033214), context.getString(2132033213), 0, 0, false);
    }
}
