package p000X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fig.deprecated.button.FigButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;

/* renamed from: X.Lz1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46381Lz1 extends PaymentsComponentViewGroup implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A08(C46381Lz1.class, XplatRemoteAsset.UNKNOWN);
    public static final String __redex_internal_original_name = "CartSearchItemView";
    public ImageView A00;
    public TextView A01;
    public TextView A02;
    public FbDraweeView A03;
    public FigButton A04;
    public C183928l4 A05;

    public C46381Lz1(Context context) {
        super(context);
        this.A05 = (C183928l4) C272118f.A01(66545);
        setContentView(C01932._name_removed__res_0x7f1e0104);
        AbstractC165617oR.A11(this, C41601rw.A02.A00(getContext()));
        this.A00 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b00a4);
        this.A03 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cb3);
        this.A02 = ECG.A08(this, R.id._name_removed__res_0x7f0b0bef);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b0bed);
        this.A04 = (FigButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0057);
    }

    public void A00(SimpleCartItem simpleCartItem, String str) {
        TextView textView = this.A02;
        if (str == null) {
            str = simpleCartItem.A08;
        }
        textView.setText(str);
        boolean zA1W = C18O.A1W(simpleCartItem.A02, MHQ.SEARCH_ADD_ITEM);
        this.A00.setVisibility(zA1W ? 0 : 8);
        FbDraweeView fbDraweeView = this.A03;
        fbDraweeView.setVisibility(zA1W ? 8 : 0);
        TextView textView2 = this.A01;
        textView2.setVisibility(zA1W ? 8 : 0);
        if (zA1W) {
            return;
        }
        AbstractC44814L6t.A0z(getContext(), textView);
        textView2.setText(this.A05.A00(simpleCartItem.A03));
        String str2 = simpleCartItem.A05;
        if (str2 != null) {
            fbDraweeView.A08(C0C4.A04(str2), A06);
        }
    }
}
