package p000X;

import android.content.Context;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.widget.FbImageView;

/* renamed from: X.AFs */
/* loaded from: classes5.dex */
public final class C21287AFs implements InterfaceC90334Jk {
    public final /* synthetic */ C196659Ok A00;

    public C21287AFs(C196659Ok c196659Ok) {
        this.A00 = c196659Ok;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        FbRelativeLayout fbRelativeLayout = new FbRelativeLayout(context);
        int length = C9YW.values().length;
        for (int i = 0; i < length; i++) {
            FbImageView fbImageView = new FbImageView(context);
            fbImageView.setId(C9YW.values()[i].viewId);
            fbRelativeLayout.addView(fbImageView, -1, -1);
        }
        return fbRelativeLayout;
    }
}
