package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.CgJ */
/* loaded from: classes6.dex */
public abstract class AbstractC26594CgJ {
    public static final LiveData A00(Context context, FbUserSession fbUserSession, Executor executor, Function0 function0, Function1 function1) {
        AbstractC93764aE.A13(fbUserSession, context, executor);
        C23114AxQ c23114AxQ = new C23114AxQ(C28392DZd.A00);
        c23114AxQ.A00 = fbUserSession;
        c23114AxQ.A05 = function0;
        c23114AxQ.A04 = executor;
        c23114AxQ.A06 = function1;
        c23114AxQ.A01 = C273318u.A01(context, 49548);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("graph_observer_live_data_");
        sbA0k.append(AbstractC066106z.A00());
        c23114AxQ.A03 = AnonymousClass001.A0g(sbA0k, '}');
        c23114AxQ.A02 = new B6G(c23114AxQ, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return Transformations.distinctUntilChanged(c23114AxQ);
    }
}
