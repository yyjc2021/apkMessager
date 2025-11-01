package p000X;

import android.widget.ProgressBar;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;

/* renamed from: X.EGq */
/* loaded from: classes7.dex */
public final class C30286EGq extends HU3 {
    public final /* synthetic */ MontageViewerReplyStatusView A00;

    public C30286EGq(MontageViewerReplyStatusView montageViewerReplyStatusView) {
        this.A00 = montageViewerReplyStatusView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        boolean z = !AnonymousClass001.A1O((c113475Ty.A01 > 0.0d ? 1 : (c113475Ty.A01 == 0.0d ? 0 : -1)));
        MontageViewerReplyStatusView montageViewerReplyStatusView = this.A00;
        (z ? montageViewerReplyStatusView.A07 : montageViewerReplyStatusView.A04).setVisibility(0);
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        boolean z = !AnonymousClass001.A1O((c113475Ty.A01 > 0.0d ? 1 : (c113475Ty.A01 == 0.0d ? 0 : -1)));
        MontageViewerReplyStatusView montageViewerReplyStatusView = this.A00;
        (z ? montageViewerReplyStatusView.A04 : montageViewerReplyStatusView.A07).setVisibility(8);
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = AnonymousClass001.A1O((c113475Ty.A01 > 0.0d ? 1 : (c113475Ty.A01 == 0.0d ? 0 : -1))) ^ true ? 1.0f : 0.0f;
        MontageViewerReplyStatusView montageViewerReplyStatusView = this.A00;
        GlyphButton glyphButton = montageViewerReplyStatusView.A07;
        glyphButton.setScaleX(f);
        glyphButton.setScaleY(f);
        float f2 = c113475Ty.A01 != 0.0d ? 0.0f : 1.0f;
        ProgressBar progressBar = montageViewerReplyStatusView.A04;
        progressBar.setScaleX(f2);
        progressBar.setScaleY(f2);
    }
}
