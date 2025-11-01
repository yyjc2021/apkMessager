package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p000X.AbstractC42641u3;
import p000X.AbstractC75223cg;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C42651u4;
import p000X.C4LS;

/* loaded from: classes2.dex */
public final class AndroidDispatcherFactory {
    public AbstractC75223cg createDispatcher(List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            throw AnonymousClass001.A0P("The main looper is not available");
        }
        C4LS c4ls = AbstractC42641u3.A00;
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, mainLooper);
        if (objInvoke != null) {
            return new C42651u4((Handler) objInvoke, null, false);
        }
        C24750yX.A0K(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        throw C0RU.createAndThrow();
    }

    public int getLoadPriority() {
        return 1073741823;
    }

    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
