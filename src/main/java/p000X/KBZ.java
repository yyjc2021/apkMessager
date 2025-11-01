package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes8.dex */
public final class KBZ implements InterfaceC44270Ktr {
    public final C0M4 A00 = C271818c.A00(66287);

    @Override // p000X.InterfaceC44270Ktr
    public AbstractC37596HtV Byo(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setBackground(C0DE.A05(context, R.attr._name_removed__res_0x7f04034c, C01903.attachments_emoji_selector));
        AbstractC165607oQ.A1E(context, imageView, 2132022036);
        return new IYP(imageView, this);
    }
}
