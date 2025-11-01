package p000X;

import android.graphics.Bitmap;
import android.view.TextureView;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.io.File;

/* loaded from: classes10.dex */
public final class R2P implements InterfaceC55791Rph {
    public final /* synthetic */ JU6 A00;
    public final /* synthetic */ InterfaceC55791Rph A01;
    public final /* synthetic */ InterfaceC55792Rpi A02;
    public final /* synthetic */ C51667OxK A03;
    public final /* synthetic */ File A04;

    public R2P(JU6 ju6, InterfaceC55791Rph interfaceC55791Rph, InterfaceC55792Rpi interfaceC55792Rpi, C51667OxK c51667OxK, File file) {
        this.A03 = c51667OxK;
        this.A00 = ju6;
        this.A04 = file;
        this.A01 = interfaceC55791Rph;
        this.A02 = interfaceC55792Rpi;
    }

    public static void A00(TextureView textureView, R2P r2p, int i, int i2) {
        Bitmap bitmap = textureView.getBitmap(i, i2);
        if (bitmap != null) {
            r2p.A01(bitmap, null);
        } else {
            r2p.BtV(new IllegalStateException("Failed to acquire bitmap"));
        }
    }

    public void A01(Bitmap bitmap, C52437PnJ c52437PnJ) {
        C24750yX.A0G(bitmap, 0);
        C51667OxK c51667OxK = this.A03;
        c51667OxK.A06.Aqv("Lite-Controller-Thread").post(new RunnableC54981RVo(bitmap, this.A00, this.A01, c52437PnJ, this.A02, c51667OxK, this.A04));
        InterfaceC56158Rwx interfaceC56158Rwx = c51667OxK.A04;
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A01(interfaceC56158Rwx, null, "PhotoCaptureControllerImpl", c51667OxK.hashCode());
        }
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtS() {
        C51667OxK c51667OxK = this.A03;
        InterfaceC56158Rwx interfaceC56158Rwx = c51667OxK.A04;
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A00(C51784P2p.A01("Photo capture cancelled"), interfaceC56158Rwx, null, "PhotoCaptureControllerImpl", "low", c51667OxK.hashCode());
        }
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtV(Exception exc) {
        C24750yX.A0G(exc, 0);
        C51667OxK c51667OxK = this.A03;
        C51667OxK.A01(c51667OxK);
        C54138Qq1.A03(this.A01, exc);
        InterfaceC56158Rwx interfaceC56158Rwx = c51667OxK.A04;
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A00(exc instanceof AbstractC52316PkX ? (AbstractC52316PkX) exc : C51784P2p.A02(exc), interfaceC56158Rwx, null, "PhotoCaptureControllerImpl", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, c51667OxK.hashCode());
        }
    }
}
