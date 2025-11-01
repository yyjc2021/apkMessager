package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.83z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1725283z implements InterfaceC22350AkB {
    public static final Set A03;
    public final C273418w A00;
    public final Context A01;
    public final ThreadKey A02;

    static {
        Set setSingleton = Collections.singleton("xma_p2p_payment_details");
        C24750yX.A0C(setSingleton);
        A03 = setSingleton;
    }

    @NeverInline
    public C1725283z(Context context, ThreadKey threadKey) {
        C18P.A1I(context, threadKey);
        this.A01 = context;
        this.A02 = threadKey;
        this.A00 = AbstractC165607oQ.A0Q();
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) throws NumberFormatException {
        String string;
        C24750yX.A0H(view, 0, c130906Du);
        if (!A03.contains(c130906Du.A06)) {
            return false;
        }
        Uri uri = c130906Du.A01;
        if (uri == null || (string = uri.toString()) == null || string.length() == 0) {
            C18960nH.A0G("P2pPaymentTamCtaHandler", "native url for p2p payment xma is null");
            return false;
        }
        Context context = view.getContext();
        ((C140926iV) C273418w.A0D(this.A00)).A0K(context, uri, AbstractC165637oT.A0G(context), null, C6BL.A00(this.A02));
        return true;
    }
}
