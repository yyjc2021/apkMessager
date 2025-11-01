package p000X;

import android.app.Activity;
import android.os.Looper;

/* loaded from: classes9.dex */
public final class M8C extends AbstractC63332tk {
    public static final C33511cA A00;
    public static final C1c2 A01;

    static {
        C1c2 c1c2 = new C1c2();
        A01 = c1c2;
        A00 = new C33511cA(new C46481M7t(), c1c2, "Fido.FIDO2_API");
    }

    @Deprecated
    public M8C(Activity activity) {
        C33511cA c33511cA = A00;
        C33541cD c33541cD = InterfaceC33531cC.A00;
        C33571cG c33571cG = new C33571cG();
        Looper mainLooper = activity.getMainLooper();
        C1ZW.A03(mainLooper, "Looper must not be null.");
        super(activity, activity, c33541cD, c33511cA, new C33561cF(mainLooper == null ? Looper.getMainLooper() : mainLooper, c33571cG));
    }
}
