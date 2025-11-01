package p000X;

import android.content.Context;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.widget.FbImageView;

/* loaded from: classes6.dex */
public final class DV1 implements InterfaceC90334Jk {
    public static final DV1 A00 = new DV1();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        FbRelativeLayout fbRelativeLayout = new FbRelativeLayout(context);
        int length = CLE.values().length;
        for (int i = 0; i < length; i++) {
            FbImageView fbImageView = new FbImageView(context);
            fbImageView.setId(CLE.values()[i].viewId);
            fbRelativeLayout.addView(fbImageView, -1, -1);
        }
        return fbRelativeLayout;
    }
}
