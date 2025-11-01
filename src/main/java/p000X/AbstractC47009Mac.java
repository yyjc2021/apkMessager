package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;

/* renamed from: X.Mac, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47009Mac {
    public static final C0X0 A00(AbstractC36523HXa abstractC36523HXa) {
        C24750yX.A0G(abstractC36523HXa, 0);
        if (abstractC36523HXa instanceof LD7) {
            return ((LD7) abstractC36523HXa).A02;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(abstractC36523HXa.A00, FbFragmentActivity.class);
        if (fragmentActivity == null) {
            return null;
        }
        return fragmentActivity.BH4();
    }
}
