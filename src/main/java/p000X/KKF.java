package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes8.dex */
public final class KKF implements InterfaceC50493OVg {

    /* renamed from: $t */
    public final int f2453$t;
    public final Object A00;

    public KKF(Object obj, int i) {
        this.f2453$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50493OVg
    public final void Csx(int i) {
        switch (this.f2453$t) {
            case 0:
                AbstractC22352AkD.A1R(this.A00);
                break;
            case 1:
                Context context = (Context) this.A00;
                if (context instanceof FragmentActivity) {
                    ((Activity) context).finish();
                    break;
                }
                break;
            default:
                ((FbFragmentActivity) this.A00).finish();
                break;
        }
    }
}
