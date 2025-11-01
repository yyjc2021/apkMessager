package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;

/* renamed from: X.Ier, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39019Ier extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "OnboardingFragment";
    public WeakReference A00 = AbstractC93734aB.A1C(null);

    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof InterfaceC44340Kv1) {
            this.A00 = AbstractC93734aB.A1C(context);
        }
    }
}
