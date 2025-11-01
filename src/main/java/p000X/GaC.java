package p000X;

import android.view.View;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GaC implements View.OnClickListener {
    public final /* synthetic */ View.OnClickListener A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ C178518aJ A02;
    public final /* synthetic */ boolean A03;

    public GaC(View.OnClickListener onClickListener, Message message, C178518aJ c178518aJ, boolean z) {
        this.A03 = z;
        this.A01 = message;
        this.A02 = c178518aJ;
        this.A00 = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        ThreadKey threadKey;
        String str;
        int iA05 = C0DX.A05(1687867368);
        if (this.A03 && (threadKey = (message = this.A01).A0V) != null && (str = message.A1f) != null) {
            GQQ gqq = (GQQ) C273418w.A0D(this.A02.A04);
            C24750yX.A0G(C0RG.A01, 3);
            AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30493EPy.A00(ECH.A08(gqq.A00)), "message_requests_download_media");
            if (abstractC62122riA0G.A0C()) {
                abstractC62122riA0G.A08("thread_id", threadKey.A0w());
                abstractC62122riA0G.A09("thread_key", threadKey.A0y());
                abstractC62122riA0G.A09("conformed_thread_id", threadKey.A0y());
                abstractC62122riA0G.A09("message_id", str);
                abstractC62122riA0G.A09("media_type", "VIDEO");
                abstractC62122riA0G.A03();
            }
        }
        this.A00.onClick(view);
        C0DX.A0B(1979913555, iA05);
    }
}
