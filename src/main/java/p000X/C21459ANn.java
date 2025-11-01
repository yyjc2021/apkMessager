package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ANn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21459ANn implements InterfaceC22350AkB {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C40691qE A03;

    public C21459ANn(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, threadKey, fbUserSession);
        this.A00 = context;
        this.A02 = threadKey;
        this.A01 = fbUserSession;
        this.A03 = (C40691qE) C272118f.A01(16691);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        FragmentActivity fragmentActivityA0K;
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (C83x.A04.contains(c130906Du.A06) && this.A03.A03()) {
            FbUserSession fbUserSession = this.A01;
            if (C18N.A1X(C1CO.A08(), 36310632783348711L) && (fragmentActivityA0K = AbstractC165627oS.A0K(this.A00)) != null) {
                C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                C24750yX.A0C(c0x0BH4);
                ((C137946dB) AbstractC29061Hl.A06(fbUserSession, 49369)).A02(c0x0BH4, new ABA(this, c130906Du, c113955Wf, (C34421GQn) C272118f.A01(69414)), this.A02, null, "url_interstitial");
                return true;
            }
        }
        return false;
    }
}
