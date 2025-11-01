package p000X;

import android.content.res.Resources;
import android.graphics.RectF;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Of */
/* loaded from: classes5.dex */
public final class C196609Of extends LithoView implements InterfaceC21975AdY {
    public C9RY A00;
    public MigColorScheme A01;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        ADR adr = (ADR) interfaceC21880Abz;
        C24750yX.A0G(adr, 0);
        EffectItem effectItem = adr.A00;
        if (effectItem != null) {
            C41681s6 c41681s6 = ((LithoView) this).A0A;
            RectF rectF = VideoDataSource.A0D;
            C45V c45v = new C45V();
            c45v.A03 = effectItem.A0B;
            c45v.A04 = C4DM.A05;
            VideoDataSource videoDataSource = new VideoDataSource(c45v);
            C6J1 c6j1 = new C6J1();
            c6j1.A0Z = videoDataSource;
            c6j1.A27 = true;
            c6j1.A0v = true;
            c6j1.A0s = "DEEPLINK_EFFECT_SHARE_VIDEO_PREVIEW";
            VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
            C6J8 c6j8 = new C6J8(AbstractC93764aE.A09(c41681s6));
            c6j8.A02 = videoPlayerParams;
            c6j8.A00 = effectItem.A04 / effectItem.A03;
            C6J9 c6j9A01 = c6j8.A01();
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme == null) {
                C24750yX.A0O("colorScheme");
                throw C0RU.createAndThrow();
            }
            boolean z = adr.A01;
            C9ND c9nd = new C9ND();
            c9nd.A02 = migColorScheme;
            c9nd.A01 = effectItem;
            c9nd.A04 = z;
            c9nd.A03 = c6j9A01;
            c9nd.A00 = CallerContext.A0B("EffectDeepLinkingVideoPreviewComponent");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A10(c9nd);
        }
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(918849554);
        super.onAttachedToWindow();
        C9RY c9ry = this.A00;
        if (c9ry == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c9ry.A0Z(this);
        C0DX.A0C(455044002, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(309266877);
        C9RY c9ry = this.A00;
        if (c9ry == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c9ry.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-748344036, iA06);
    }
}
