package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes8.dex */
public final class KD3 implements InterfaceC44557Kyd {
    public FbUserSession A00;
    public C42041JuR A01;
    public InterfaceC44621Kzf A02;
    public C6HV A03;
    public C41951JsL A04;

    @Override // p000X.InterfaceC44557Kyd
    public void BSP() {
        this.A02.BNr().setVisibility(8);
    }

    @Override // p000X.InterfaceC44557Kyd
    public void D9g() {
        D9i(true);
    }

    @Override // p000X.InterfaceC44557Kyd
    public void D9i(boolean z) {
        if (this.A02.BNr().getVisibility() != 0) {
            C41951JsL c41951JsL = this.A04;
            C6HV c6hv = this.A03;
            C41951JsL.A01(c41951JsL, c6hv).A03(C2KN.A0T, C2KO.A0i, C2KS.A0u, c6hv);
        }
        CanvasEditorView canvasEditorViewBNr = this.A02.BNr();
        canvasEditorViewBNr.setAlpha(1.0f);
        canvasEditorViewBNr.setVisibility(0);
        this.A01.A0x(z);
    }

    @Override // p000X.InterfaceC44557Kyd
    public void DAl(FbUserSession fbUserSession, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, MediaResource mediaResource, int i) {
        C24750yX.A0G(enumC131556Ha, 3);
        InterfaceC44621Kzf interfaceC44621Kzf = this.A02;
        CanvasEditorView canvasEditorViewBNr = interfaceC44621Kzf.BNr();
        C24750yX.A0G(canvasEditorViewBNr, 0);
        C5VO c5vo = C5VO.A0I;
        C5VO c5vo2 = mediaResource.A0R;
        if (c5vo != c5vo2 && C5VO.A07 != c5vo2) {
            throw AnonymousClass001.A0L("MediaResource must represent a video");
        }
        int width = mediaResource.A04;
        if (width == 0) {
            width = canvasEditorViewBNr.getWidth();
        }
        int height = mediaResource.A00;
        if (height == 0) {
            height = canvasEditorViewBNr.getHeight();
        }
        int iA00 = C0RE.A00(mediaResource.A0H);
        if (iA00 == 90 || iA00 == 270) {
            int i2 = width;
            width = height;
            height = i2;
        }
        Integer numValueOf = Integer.valueOf(width);
        Integer numValueOf2 = Integer.valueOf(height);
        Uri uri = mediaResource.A0G;
        C24750yX.A0B(numValueOf);
        int iIntValue = numValueOf.intValue();
        C24750yX.A0B(numValueOf2);
        interfaceC44621Kzf.D67(uri, null, c40821JTx, enumC131556Ha, C5VV.A04, iIntValue, numValueOf2.intValue(), 0, i);
        D9i(true);
    }
}
