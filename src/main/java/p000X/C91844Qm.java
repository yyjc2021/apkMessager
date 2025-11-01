package p000X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.widget.CustomLinearLayout;

/* renamed from: X.4Qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91844Qm extends CustomLinearLayout {
    public ImageView A00;
    public LinearLayout A01;

    public static final void A00(C91844Qm c91844Qm) {
        Object parent = c91844Qm.getParent();
        String strA00 = C18M.A00(0);
        C24750yX.A0K(parent, strA00);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((View) parent).getWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        Object parent2 = c91844Qm.getParent();
        C24750yX.A0K(parent2, strA00);
        c91844Qm.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((View) parent2).getHeight(), Integer.MIN_VALUE));
    }
}
