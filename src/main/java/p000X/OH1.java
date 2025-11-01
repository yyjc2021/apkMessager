package p000X;

import com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OH1 implements Callable {

    /* renamed from: $t */
    public final int f3017$t;

    public OH1(int i) {
        this.f3017$t = i;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        int i;
        switch (this.f3017$t) {
            case 0:
                return C18O.A0e();
            case 1:
            case 2:
            default:
                return null;
            case 3:
                C58792kd c58792kd = NativeAuthedTigonServiceHolder.Companion;
                i = 65927;
                break;
            case 4:
                C58792kd c58792kd2 = NativeAuthedTigonServiceHolder.Companion;
                i = 68476;
                break;
        }
        return C272118f.A01(i);
    }
}
