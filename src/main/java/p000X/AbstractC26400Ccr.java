package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.ListIterator;

/* renamed from: X.Ccr */
/* loaded from: classes6.dex */
public abstract class AbstractC26400Ccr {
    public static final boolean A00(FbFragmentActivity fbFragmentActivity) {
        Object objPrevious;
        ListIterator listIteratorA14 = AbstractC22362AkN.A14(fbFragmentActivity.BH4());
        while (true) {
            if (!listIteratorA14.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIteratorA14.previous();
            if (objPrevious instanceof C62082rd) {
                break;
            }
        }
        LifecycleOwner lifecycleOwner = (Fragment) objPrevious;
        return (lifecycleOwner instanceof InterfaceC50462OTv) && ((InterfaceC50462OTv) lifecycleOwner).Bqr();
    }
}
