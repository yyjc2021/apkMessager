package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;

/* renamed from: X.FDl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32375FDl extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "SelfieReviewFragment";
    public WeakReference A00 = AbstractC93734aB.A1C(null);

    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof HMD) {
            this.A00 = AbstractC93734aB.A1C(context);
        }
    }
}
