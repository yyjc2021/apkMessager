package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.messaging.polling.PollingInputParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.847, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass847 implements InterfaceC22350AkB {
    public static final Set A04 = AbstractC23750vr.A07("xma_poll_details_button", "xma_poll_details_card");
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C4H5 A03;

    @NeverInline
    public AnonymousClass847(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5) {
        C18Q.A0J(1, threadKey, c4h5, fbUserSession, context);
        this.A02 = threadKey;
        this.A03 = c4h5;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        BTI bti;
        C9HV c9hv;
        String str;
        String str2;
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        Set set = A04;
        String str3 = c130906Du.A06;
        if (!set.contains(str3) || (bti = c113955Wf.A03) == null || (c9hv = (C9HV) bti.A01) == null || (str = c9hv.A01) == null || (str2 = c9hv.A02) == null) {
            return false;
        }
        EnumC198449Za enumC198449Za = C24750yX.areEqual(str3, "xma_poll_details_card") ? EnumC198449Za.POLL_XMA_CARD_BACKGROUND : EnumC198449Za.POLL_XMA_VOTE_BUTTON;
        ThreadKey threadKey = this.A02;
        C2N6.A07(threadKey, "threadKey");
        PollingInputParams pollingInputParams = new PollingInputParams(enumC198449Za, threadKey, null, str, str2, false);
        this.A03.ARf(new ActivateExtension(GPQ.A01(threadKey, pollingInputParams)));
        TTy tTy = (TTy) AbstractC272018e.A05(163932);
        boolean zA11 = threadKey.A11();
        FbUserSession fbUserSession = this.A01;
        EnumC198449Za enumC198449Za2 = pollingInputParams.A00;
        if (zA11) {
            tTy.A04(enumC198449Za2, fbUserSession, threadKey, str);
            return true;
        }
        tTy.A05(enumC198449Za2, fbUserSession, threadKey, str);
        return true;
    }
}
