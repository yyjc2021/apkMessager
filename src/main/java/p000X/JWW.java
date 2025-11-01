package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;

/* loaded from: classes8.dex */
public final /* synthetic */ class JWW {
    public final /* synthetic */ InterfaceC44619Kzd A00;
    public final /* synthetic */ J6F A01;
    public final /* synthetic */ CanvasEditorView A02;

    public /* synthetic */ JWW(InterfaceC44619Kzd interfaceC44619Kzd, J6F j6f, CanvasEditorView canvasEditorView) {
        this.A02 = canvasEditorView;
        this.A00 = interfaceC44619Kzd;
        this.A01 = j6f;
    }

    public final void A00(BTS bts) {
        CanvasEditorView canvasEditorView = this.A02;
        this.A00.DA8((Uri) bts.A00, this.A01);
        C40903JXg c40903JXg = canvasEditorView.A08;
        if (c40903JXg != null) {
            C42349K4c c42349K4c = c40903JXg.A00;
            CallerContext callerContext = C42349K4c.A1j;
            ThreadKey threadKey = c42349K4c.A1D.A0B.A05;
            if (threadKey != null) {
                C131586Hi c131586Hi = canvasEditorView.A0E;
                String str = canvasEditorView.A0G;
                int iOrdinal = ((EnumC25919CJr) bts.A01).ordinal();
                c131586Hi.A02(threadKey.A06, iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 1 ? C0RG.A00 : C0RG.A04 : C0RG.A05 : C0RG.A03, C0RG.A0N, JEY.A00(canvasEditorView.A0D), str);
            }
        }
    }
}
