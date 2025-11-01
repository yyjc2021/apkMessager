package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.xma.youtube.activity.E2EEXmaYoutubePlayerScreenActivity;
import java.util.Set;

/* renamed from: X.ANp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21461ANp implements InterfaceC22350AkB {
    public static final Set A03 = AbstractC23750vr.A07("xma_external_link", "xma_web_url");
    public final Context A00;
    public final ThreadKey A01;
    public final FbUserSession A02;

    public C21461ANp(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, threadKey, fbUserSession);
        this.A00 = context;
        this.A01 = threadKey;
        this.A02 = fbUserSession;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C9IS c9is;
        long j;
        Intent intentA00;
        C18P.A1I(c113955Wf, c130906Du);
        Set set = A03;
        String str = c130906Du.A06;
        if (!set.contains(str) || (c9is = (C9IS) c113955Wf.B09(C1297368y.A00)) == null) {
            return false;
        }
        C4A5 c4a5A03 = C1CO.A03();
        ThreadKey threadKey = this.A01;
        boolean zA19 = threadKey.A19();
        if (zA19) {
            j = 72339756209867581L;
        } else {
            if (!threadKey.A1S()) {
                return false;
            }
            j = 72339756209933118L;
        }
        if (!C18N.A1X(c4a5A03, j)) {
            return false;
        }
        C34421GQn c34421GQn = (C34421GQn) C272118f.A01(69414);
        String str2 = ((AbstractC187088rA) c113955Wf).A08;
        c34421GQn.A02(threadKey, str2, str, AbstractC187088rA.A01(c113955Wf, c34421GQn, str2, null), AnonymousClass001.A1S(c113955Wf.B09(AnonymousClass690.A00)), true);
        String str3 = c9is.A01;
        boolean zA1W = C18O.A1W(c9is.A00, C0RG.A01);
        Context context = this.A00;
        if (zA19) {
            C24750yX.A0G(str3, 1);
            intentA00 = new Intent(context, (Class<?>) E2EEXmaYoutubePlayerScreenActivity.class);
            intentA00.putExtra(AbstractC22351AkC.A00(451), str3);
            intentA00.putExtra(AbstractC50862Ofx.A00(66), zA1W);
            if (AbstractC41561rs.A01(context)) {
                intentA00.putExtra(AnonymousClass000.A00(21), true);
            }
        } else {
            intentA00 = AbstractC26527CfB.A00(context, null, str3, zA1W);
        }
        intentA00.setFlags(2228224);
        boolean zA09 = AbstractC10200Or.A09(context, intentA00);
        c34421GQn.A03(C0RG.A08, str2, zA09 ? null : "failed_open_inline_youtube_player", zA09);
        return true;
    }
}
