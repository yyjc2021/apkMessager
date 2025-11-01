package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.KBa */
/* loaded from: classes8.dex */
public final class C42528KBa implements InterfaceC44270Ktr {
    public int A00;
    public final Context A01;
    public final C273418w A02 = AbstractC22354AkF.A0D();
    public final C273418w A03;

    public C42528KBa() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A03 = C273518x.A00(68468);
        this.A00 = AbstractC36436HSr.A08(contextA00.getResources());
    }

    @Override // p000X.InterfaceC44270Ktr
    public AbstractC37596HtV Byo(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        Context context = viewGroup.getContext();
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        C24750yX.A0F(context);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        imageView.setBackground(C0DE.A05(context, R.attr._name_removed__res_0x7f04034c, C01903.attachments_emoji_selector));
        return new IYQ(imageView, fbUserSessionA0M, this);
    }
}
