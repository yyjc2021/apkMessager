package p000X;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.orca.R$drawable.C01914;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Ia8 */
/* loaded from: classes8.dex */
public final class C38793Ia8 extends AbstractC42001JtZ {
    public Drawable A00;
    public ImageView A01;
    public FbUserSession A02;
    public CallerContext A03;
    public ImageLayer A04;
    public HT1 A05;

    @Override // p000X.AbstractC42001JtZ
    public void A0D() throws Resources.NotFoundException {
        C53G c53gA0E;
        super.A0D();
        ImageView imageView = this.A01;
        imageView.setVisibility(0);
        ImageLayer imageLayer = this.A04;
        InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(imageLayer.A00);
        if (imageLayer.A01) {
            HT1 ht1 = this.A05;
            ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(-1118482);
            Drawable drawable = this.A00;
            if (drawable == null) {
                drawable = ht1.getDrawable(C01914.white_spinner);
                this.A00 = drawable;
            }
            Matrix matrix = C111655Li.A03;
            Drawable.ConstantState constantState = drawable.getConstantState();
            Preconditions.checkNotNull(constantState);
            Hz7 hz7 = new Hz7(constantState.newDrawable(), 10);
            c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A01(InterfaceC84623wX.A09);
            c53gA0E.A07(colorDrawableA06);
            c53gA0E.A01 = MapboxConstants.ANIMATION_DURATION;
            c53gA0E.A0C = hz7;
        } else {
            c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A01(InterfaceC84623wX.A09);
        }
        AbstractC1286864n.A03(imageView, new C37947I1r(this, 2), AbstractC22352AkD.A0G(c53gA0E), interfaceC162197iLA0T, this.A03);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        super.A0J(obj);
        if ((obj instanceof EnumC39832Ivd) && ((EnumC39832Ivd) obj).ordinal() == 4) {
            this.A01.setVisibility(AbstractC36437HSs.A05(this.A04.A0D ? 1 : 0));
        }
    }
}
