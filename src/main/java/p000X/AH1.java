package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;

/* loaded from: classes5.dex */
public final class AH1 implements InterfaceC22177Ah5 {
    public Context A00;
    public VideoAttachment A01;

    @Override // p000X.InterfaceC22177Ah5
    public C188358uM BBp() {
        Context context = this.A00;
        int iA00 = AbstractC1732086v.A00(context);
        int iA01 = AbstractC1732086v.A01(context);
        float aspectRatio = getAspectRatio();
        int i = (int) (iA01 / aspectRatio);
        int iMin = Math.min(i, iA00);
        if (iMin < i) {
            iA01 = (int) (iMin * aspectRatio);
        }
        return new C188358uM(iMin, iA01);
    }

    @Override // p000X.InterfaceC22177Ah5
    public void CDq(C44301x5 c44301x5, int i, int i2) {
        C188358uM c188358uMBBp = BBp();
        AbstractC53732aN.A05(c44301x5, i, i2, c188358uMBBp.A01, c188358uMBBp.A00);
    }

    @Override // p000X.InterfaceC22177Ah5
    public float getAspectRatio() {
        int i = this.A01.A03;
        if (i == 0) {
            return 0.0f;
        }
        return r0.A06 / i;
    }
}
