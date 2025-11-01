package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Gkh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35107Gkh implements InterfaceC36288HMo {
    public final /* synthetic */ C136426aV A00;
    public final /* synthetic */ ThreadKey A01;

    public C35107Gkh(C136426aV c136426aV, ThreadKey threadKey) {
        this.A00 = c136426aV;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC36288HMo
    public void onSuccess() {
        C136426aV c136426aV = this.A00;
        Context contextRequireContext = c136426aV.requireContext();
        C29T c29t = C136426aV.A0a;
        AbstractC10200Or.A09(contextRequireContext, ((C135486Wt) C273418w.A0D(c136426aV.A0W)).A00(contextRequireContext, this.A01));
    }
}
