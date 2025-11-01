package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.photos.editing.MontageStickerLayer;

/* renamed from: X.IaF */
/* loaded from: classes8.dex */
public final class C38800IaF extends AbstractC42001JtZ {
    public ImageView A00;
    public FbUserSession A01;
    public CallerContext A02;
    public MontageStickerLayer A03;

    private void A00() {
        ImageView imageView = this.A00;
        imageView.setVisibility(0);
        MontageStickerLayer montageStickerLayer = this.A03;
        imageView.setContentDescription(montageStickerLayer.A01.A02);
        InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(montageStickerLayer.A0B());
        AbstractC1286864n.A03(imageView, new C37947I1r(this, 3), AbstractC22352AkD.A0G(AbstractC165627oS.A0Q()), interfaceC162197iLA0T, this.A02);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        A00();
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        super.A0J(obj);
        if (obj instanceof EnumC39832Ivd) {
            if (((EnumC39832Ivd) obj).ordinal() == 4) {
                this.A00.setVisibility(this.A03.A0D ? 0 : 4);
            }
        } else if ((obj instanceof EnumC39720Itp) && ((EnumC39720Itp) obj).ordinal() == 0) {
            MontageStickerLayer montageStickerLayer = this.A03;
            montageStickerLayer.A0C = false;
            montageStickerLayer.A0K.A03(EnumC39832Ivd.A02);
            A00();
        }
    }
}
