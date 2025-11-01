package p000X;

import android.graphics.drawable.Animatable;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.drawee.view.DraweeView;
import com.facebook.stickers.model.Sticker;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class EI3 extends AbstractC34186GBk implements CallerContextable {
    public static final CallerContext A0B = CallerContext.A0A(EI3.class, "sticker_status_thread_view", "sticker_status_thread_view");
    public static final String __redex_internal_original_name = "MontageViewerStickerController";
    public Animatable A00;
    public ListenableFuture A01;
    public final FbUserSession A02;
    public final C36508HWj A03;
    public final HQ5 A04;
    public final InterfaceC36391HQq A05;
    public final C143066mV A06;
    public final C43961wV A07;
    public final AnonymousClass469 A08;
    public final Executor A09;
    public final C143076mW A0A;

    public EI3(ViewStub viewStub, FbUserSession fbUserSession, HQ5 hq5, InterfaceC36391HQq interfaceC36391HQq) {
        this.A02 = fbUserSession;
        Executor executorA17 = ECH.A17();
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16406);
        C143066mV c143066mV = (C143066mV) C272118f.A01(98494);
        C36508HWj c36508HWj = (C36508HWj) C272118f.A01(114798);
        C143076mW c143076mW = (C143076mW) AbstractC272018e.A05(49501);
        this.A09 = executorA17;
        this.A08 = anonymousClass469;
        this.A06 = c143066mV;
        this.A04 = hq5;
        this.A05 = interfaceC36391HQq;
        this.A03 = c36508HWj;
        this.A0A = c143076mW;
        this.A07 = C43961wV.A00(viewStub);
    }

    public static void A00(FbUserSession fbUserSession, EI3 ei3, Sticker sticker) {
        boolean zA05 = C174048Ar.A00.A05(sticker);
        C143076mW c143076mW = ei3.A0A;
        C2CD[] c2cdArrA05 = zA05 ? c143076mW.A05(fbUserSession, sticker) : c143076mW.A07(fbUserSession, sticker, new C82W(null, null, null, 255, 0, false, false, true, false, true));
        FbDraweeView fbDraweeView = (FbDraweeView) ei3.A07.A01();
        CallerContext callerContext = A0B;
        C37868HzG c37868HzG = new C37868HzG(fbUserSession, ei3, 1);
        AbstractC1286864n.A03(fbDraweeView, new AnonymousClass547(c37868HzG), fbDraweeView.A00.A01(), C53Y.A00(c2cdArrA05), callerContext);
    }

    public static void A01(EI3 ei3) {
        C43961wV c43961wV = ei3.A07;
        if (c43961wV.A05()) {
            ((DraweeView) c43961wV.A01()).A05(null);
        }
        ListenableFuture listenableFuture = ei3.A01;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            ei3.A01 = null;
        }
        ei3.A00 = null;
    }
}
