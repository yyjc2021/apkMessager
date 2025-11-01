package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;

/* loaded from: classes5.dex */
public final class AFq implements InterfaceC90334Jk {
    public final /* synthetic */ BtA A00;

    public AFq(BtA btA) {
        this.A00 = btA;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        CardView cardView = new CardView(context);
        cardView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        cardView.A01(AbstractC165617oR.A00(C18N.A0F(context), 8.0f));
        ((C125405vK) cardView.A04).A01.setElevation(AbstractC165617oR.A00(C18N.A0F(context), 2.0f));
        cardView.setClipToOutline(true);
        cardView.setTag("embodiment_video_component_tag");
        frameLayout.addView(cardView);
        ImageView imageView = new ImageView(context);
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 32.0f);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(iA04, iA04);
        int iA042 = AbstractC81593qX.A04(C18N.A0F(context), 4.0f);
        imageView.setPadding(iA042, iA042, iA042, iA042);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageDrawable(c45761zkA0O.A09(EnumC34131dQ.A2L));
        imageView.setElevation(10.0f);
        imageView.setVisibility(8);
        imageView.setTag("embodiment_dismiss_control_tag");
        frameLayout.addView(imageView);
        return frameLayout;
    }
}
