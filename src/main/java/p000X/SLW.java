package p000X;

import android.view.View;
import android.view.animation.Animation;
import com.facebook.resources.p103ui.FbTextView;
import java.util.Random;

/* loaded from: classes11.dex */
public final class SLW extends HU3 {
    public final /* synthetic */ C56629SMl A00;

    public SLW(C56629SMl c56629SMl) {
        this.A00 = c56629SMl;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        String str;
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        View view = c56629SMl.A0C;
        view.setScaleX(f);
        view.setScaleY(f);
        if (f <= c56629SMl.A00 || !c56629SMl.A0d) {
            return;
        }
        c56629SMl.A0d = false;
        c56629SMl.A0S.setVisibility(0);
        FbTextView fbTextView = c56629SMl.A0J;
        Animation animation = c56629SMl.A0D;
        if (animation == null) {
            str = "alphaAnimation";
        } else {
            fbTextView.startAnimation(animation);
            C113475Ty c113475Ty2 = c56629SMl.A0L;
            if (c113475Ty2 != null) {
                AbstractC56224RyX.A1E(c113475Ty2);
                c113475Ty2.A04();
                c56629SMl.A0f = true;
                return;
            }
            str = "recordButtonSpring";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
