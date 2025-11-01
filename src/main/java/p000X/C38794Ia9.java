package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.photos.editing.StickerLayer;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Ia9 */
/* loaded from: classes8.dex */
public final class C38794Ia9 extends AbstractC42001JtZ {
    public ImageView A00;
    public FbUserSession A01;
    public CallerContext A02;
    public C1CI A03;
    public C2DT A04;
    public C36508HWj A05;
    public C40658JNa A06;
    public StickerLayer A07;
    public ExecutorService A08;

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        StickerLayer stickerLayer = this.A07;
        if (stickerLayer.A0E) {
            stickerLayer.A0E = false;
            C41734Jmf.A00(stickerLayer, EnumC39832Ivd.A04);
        }
        C2CD c2cdA0M = AbstractC36440HSv.A0M(stickerLayer.A00.A08);
        this.A04.A09(c2cdA0M, this.A02).DDv(new IE9(c2cdA0M, this, 1), this.A08);
        ImageView imageView = this.A00;
        imageView.setVisibility(0);
        InterfaceC162197iL interfaceC162197iLA01 = C53Y.A01(c2cdA0M);
        AbstractC1286864n.A03(imageView, new C37947I1r(this, 4), AbstractC22352AkD.A0G(AbstractC165627oS.A0Q()), interfaceC162197iLA01, this.A02);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        super.A0J(obj);
        if ((obj instanceof EnumC39832Ivd) && ((EnumC39832Ivd) obj).ordinal() == 4) {
            this.A00.setVisibility(AbstractC36437HSs.A05(this.A07.A0D ? 1 : 0));
        }
    }
}
