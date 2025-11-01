package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.editing.MultimediaEditorScrimOverlayView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class JYU {
    public final /* synthetic */ C42041JuR A00;

    public JYU(C42041JuR c42041JuR) {
        this.A00 = c42041JuR;
    }

    public void A00(ArtItem artItem, CompositionInfo compositionInfo, String str) {
        C42041JuR c42041JuR = this.A00;
        if (c42041JuR.A0s == EnumC39851Ivw.A04) {
            throw AnonymousClass001.A0R("iterator");
        }
        c42041JuR.A0p(artItem, compositionInfo, str, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(CompositionInfo compositionInfo, EffectItem effectItem) {
        JYV jyv = this.A00.A0T;
        if (jyv != null) {
            C42349K4c c42349K4c = jyv.A00;
            CallerContext callerContext = C42349K4c.A1j;
            AbstractC37789HxV abstractC37789HxVA00 = C41910JrZ.A00(c42349K4c);
            KDA kda = c42349K4c.A1L;
            boolean zBYH = kda.A0T.BYH();
            if (abstractC37789HxVA00.A1a()) {
                if (!zBYH && kda.A06.A05 == EnumC131556Ha.A06) {
                    return;
                }
            } else if (!zBYH) {
                return;
            }
            C42041JuR c42041JuR = c42349K4c.A11;
            kda.A95(compositionInfo, effectItem, zBYH ? 1 : 0, C18O.A1W(c42041JuR.A0s, EnumC39851Ivw.A05));
            MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = c42349K4c.A1J.A0T;
            if (multimediaEditorScrimOverlayView != null) {
                if (!zBYH) {
                    c42041JuR.A0Y();
                    C42041JuR.A0G(c42041JuR, EnumC39851Ivw.A03);
                } else if (multimediaEditorScrimOverlayView.getVisibility() != 0) {
                    multimediaEditorScrimOverlayView.setVisibility(0);
                }
            } else if (!zBYH) {
            }
            c42349K4c.A0T();
        }
    }

    public void A02(boolean z) {
        View viewA04;
        JYV jyv = this.A00.A0T;
        if (jyv != null) {
            C42349K4c c42349K4c = jyv.A00;
            CallerContext callerContext = C42349K4c.A1j;
            IZF izf = c42349K4c.A18.A05;
            if (!z) {
                if (izf != null) {
                    izf.A0C();
                }
            } else {
                if (izf == null || (viewA04 = izf.A04()) == null) {
                    return;
                }
                viewA04.setVisibility(8);
            }
        }
    }
}
