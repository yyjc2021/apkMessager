package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.List;

/* renamed from: X.JBg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40363JBg {
    public static final BaseMigBottomSheetDialogFragment A00(FragmentActivity fragmentActivity) {
        BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment;
        List listA0B = fragmentActivity.BH4().A0U.A0B();
        C24750yX.A0C(listA0B);
        Object objA0X = AbstractC12100Xa.A0X(listA0B);
        if (objA0X instanceof BaseMigBottomSheetDialogFragment) {
            baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) objA0X;
            if (baseMigBottomSheetDialogFragment == null) {
            }
            return baseMigBottomSheetDialogFragment;
        }
        baseMigBottomSheetDialogFragment = null;
        AbstractC36971HgL.A02("MsgBloksBottomSheetContainerConfigNavigator", "Failed to find a BaseMigBottomSheetDialogFragment instance");
        return baseMigBottomSheetDialogFragment;
    }
}
