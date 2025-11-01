package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.FileNotFoundException;

/* loaded from: classes8.dex */
public final class KC9 implements InterfaceC44440Kwi {
    public final /* synthetic */ C42349K4c A00;
    public final /* synthetic */ MediaResource A01;

    public KC9(C42349K4c c42349K4c, MediaResource mediaResource) {
        this.A00 = c42349K4c;
        this.A01 = mediaResource;
    }

    @Override // p000X.InterfaceC44440Kwi
    public void CY2(EFY efy) throws FileNotFoundException {
        if (efy.A0D > 1000) {
            C42349K4c c42349K4c = this.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A11.A0t(this.A01, efy, ((InterfaceC44442Kwk) c42349K4c.A0T.get()).Bj5(c42349K4c.A06, c42349K4c.A1D.A0A), c42349K4c.A1L.A0Q.A0Y);
        }
    }

    @Override // p000X.InterfaceC44440Kwi
    public void onFailure(Throwable th) {
    }
}
