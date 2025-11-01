package p000X;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.montage.util.customimage.MontageFriendsTabMomentsBackgroundCoordinator;
import com.facebook.orca.R;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class IZJ extends AbstractC41979JtA {
    public int A00;
    public View A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public KH4 A05;
    public JVR A06;
    public MontageFriendsTabMomentsBackgroundCoordinator A07;
    public HU6 A08;
    public Executor A09;

    public static void A00(IZJ izj) {
        GradientDrawable gradientDrawable;
        if (izj.A04() != null) {
            LayerDrawable layerDrawable = (LayerDrawable) izj.A01.requireViewById(R.id._name_removed__res_0x7f0b04ac).getBackground();
            MontageFriendsTabMomentsBackgroundCoordinator montageFriendsTabMomentsBackgroundCoordinator = izj.A07;
            List list = montageFriendsTabMomentsBackgroundCoordinator.A03;
            if (list != null) {
                list.get(montageFriendsTabMomentsBackgroundCoordinator.A00);
            }
            if (layerDrawable == null || (gradientDrawable = (GradientDrawable) layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b04ad)) == null) {
                return;
            }
            gradientDrawable.setStroke(C0CS.A00(izj.A01.getContext(), 2.0f), -1);
        }
    }

    public static void A01(IZJ izj, MontageBackgroundColor montageBackgroundColor) {
        if (izj.A04() != null) {
            LayerDrawable layerDrawable = (LayerDrawable) izj.A01.requireViewById(R.id._name_removed__res_0x7f0b04ac).getBackground();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, montageBackgroundColor.A01);
            gradientDrawable.setShape(1);
            if (layerDrawable != null) {
                layerDrawable.setDrawableByLayerId(R.id._name_removed__res_0x7f0b01e2, gradientDrawable);
                layerDrawable.invalidateSelf();
            }
        }
    }
}
