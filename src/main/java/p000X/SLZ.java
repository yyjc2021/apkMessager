package p000X;

import android.view.View;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class SLZ extends HU3 {
    public final /* synthetic */ ChatHeadCloseTargetView A00;

    public SLZ(ChatHeadCloseTargetView chatHeadCloseTargetView) {
        this.A00 = chatHeadCloseTargetView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        ChatHeadCloseTargetView chatHeadCloseTargetView = this.A00;
        C113475Ty c113475Ty2 = chatHeadCloseTargetView.A0E;
        if (c113475Ty2.A0C() && c113475Ty2.A09.A00 == 0.0d) {
            C113475Ty c113475Ty3 = chatHeadCloseTargetView.A0F;
            c113475Ty3.A06(0.7d);
            c113475Ty3.A02();
        }
        SettableFuture settableFuture = chatHeadCloseTargetView.A03;
        if (settableFuture == null || !ChatHeadCloseTargetView.A03(chatHeadCloseTargetView)) {
            return;
        }
        settableFuture.set(null);
        chatHeadCloseTargetView.A03 = null;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        ChatHeadCloseTargetView chatHeadCloseTargetView = this.A00;
        if (c113475Ty == chatHeadCloseTargetView.A0G) {
            chatHeadCloseTargetView.A0D.setTranslationX((float) c113475Ty.A09.A00);
        } else {
            if (c113475Ty != chatHeadCloseTargetView.A0H) {
                if (c113475Ty != chatHeadCloseTargetView.A0F) {
                    if (c113475Ty == chatHeadCloseTargetView.A0E) {
                        ChatHeadCloseTargetView.A01(chatHeadCloseTargetView);
                        return;
                    }
                    return;
                } else {
                    View view = chatHeadCloseTargetView.A0C;
                    C5Tz c5Tz = c113475Ty.A09;
                    view.setScaleX((float) c5Tz.A00);
                    view.setScaleY((float) c5Tz.A00);
                    return;
                }
            }
            chatHeadCloseTargetView.A0D.setTranslationY((float) c113475Ty.A09.A00);
        }
        C58331TAf c58331TAf = chatHeadCloseTargetView.A02;
        if (c58331TAf != null) {
            S3O s3o = c58331TAf.A00;
            if (s3o.A06.A09.A00 > 0.0d) {
                S3O.A00(s3o);
            }
        }
    }
}
