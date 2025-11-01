package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.KYz */
/* loaded from: classes8.dex */
public final class RunnableC43129KYz implements Runnable {
    public static final String __redex_internal_original_name = "SearchTabView$maybeGenerateStickers$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37817Hxz A01;
    public final /* synthetic */ C39196Iiu A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public RunnableC43129KYz(FbUserSession fbUserSession, C37817Hxz c37817Hxz, C39196Iiu c39196Iiu, String str, boolean z) {
        this.A02 = c39196Iiu;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A04 = z;
        this.A01 = c37817Hxz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39196Iiu c39196Iiu = this.A02;
        FbUserSession fbUserSession = this.A00;
        Context context = c39196Iiu.getContext();
        int iAoq = c39196Iiu.A0H.Aoq();
        int iB7P = c39196Iiu.A0H.B7P();
        int iA04 = AbstractC22358AkJ.A04(context);
        Resources resources = context.getResources();
        int i = R.integer._name_removed__res_0x7f0c0011;
        if (iA04 == 2) {
            i = R.integer._name_removed__res_0x7f0c0035;
        }
        c39196Iiu.A0M.A0a(LithoView.A01(context, new C24964BoH(iAoq, iB7P, resources.getInteger(i), 1)), C18N.A0t(context, 2132032698), context.getString(2132023162));
        C39196Iiu.A03(fbUserSession, c39196Iiu, C0RG.A01);
        SettableFuture settableFutureA04 = ((C71T) C273418w.A0D(c39196Iiu.A05)).A04(fbUserSession, null, null, this.A03, null, null, this.A04);
        c39196Iiu.A0T = settableFutureA04;
        C273418w.A0J(c39196Iiu.A0E, this.A01, settableFutureA04);
    }
}
