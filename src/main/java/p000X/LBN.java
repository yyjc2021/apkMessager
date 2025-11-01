package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes9.dex */
public final class LBN {
    public static final LBN A00 = new LBN();

    @NeverInline
    public static final Activity A00(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return A00(AbstractC36435HSq.A0R(context));
        }
        return null;
    }

    public static final Object A01(LBN lbn, List list) {
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 < 0) {
            return null;
        }
        while (true) {
            int i = iA05 - 1;
            Fragment fragment = (Fragment) list.get(iA05);
            if (InterfaceC50494OVh.class.isInstance(fragment)) {
                return InterfaceC50494OVh.class.cast(fragment);
            }
            List listA11 = AbstractC22353AkE.A11(fragment.getChildFragmentManager());
            C24750yX.A0C(listA11);
            Object objA01 = A01(lbn, listA11);
            if (objA01 != null) {
                return objA01;
            }
            if (i < 0) {
                return null;
            }
            iA05 = i;
        }
    }

    public static final List A02(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        C0X0 c0x0BH4 = ((FragmentActivity) activity).BH4();
        C24750yX.A0C(c0x0BH4);
        return AbstractC22353AkE.A11(c0x0BH4);
    }
}
