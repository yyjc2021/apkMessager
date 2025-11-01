package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* renamed from: X.83x */
/* loaded from: classes5.dex */
public final class C83x implements InterfaceC22350AkB {
    public static final Set A04 = AbstractC23750vr.A07("xma_external_link", "xma_web_url");
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    public C83x(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, threadKey, fbUserSession);
        this.A01 = context;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A00 = C273518x.A00(69414);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        Set set = A04;
        String str = c130906Du.A06;
        if (!set.contains(str)) {
            return false;
        }
        String str2 = ((AbstractC187088rA) c113955Wf).A08;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        FbUserSession fbUserSession = this.A02;
        String strA01 = C34421GQn.A01();
        int iA01 = AbstractC187088rA.A01(c113955Wf, (C34421GQn) c0m4A0I.get(), str2, strA01);
        boolean zA1S = AnonymousClass001.A1S(c113955Wf.B09(AnonymousClass690.A00));
        C34421GQn c34421GQn = (C34421GQn) c0m4A0I.get();
        ThreadKey threadKey = this.A03;
        c34421GQn.A02(threadKey, str2, str, iA01, zA1S, true);
        AbstractC202719jT.A00(this.A01, c130906Du.A00, fbUserSession, threadKey, c113955Wf, strA01, "ExternalLinkCtaHandler");
        return true;
    }
}
