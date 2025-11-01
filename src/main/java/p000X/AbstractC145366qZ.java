package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.6qZ */
/* loaded from: classes4.dex */
public abstract class AbstractC145366qZ {
    public static final C84213vm A00 = C84213vm.A06;
    public static volatile InterfaceC50849OfL A01 = new C84253vq();

    public static InterfaceC164817mo A00(Context context, C4N1 c4n1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContextA04 = C03H.A04("DataFetchProps_getDataFromProps", ReqContextTypeResolver.resolveName("data_fetch"));
        try {
            InterfaceC164817mo interfaceC164817moA04 = A00.A04.A04(context, c4n1);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            return interfaceC164817moA04;
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static InterfaceC164817mo A01(Context context, C4N1 c4n1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContextA04 = C03H.A04("DataFetchProps_getData", ReqContextTypeResolver.resolveName("data_fetch"));
        try {
            InterfaceC164817mo interfaceC164817moA04 = A00.A04.A04(context, c4n1);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            return interfaceC164817moA04;
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void A02(Context context, Intent intent, C4N1 c4n1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContextA04 = C03H.A04("props_prepareForNavigation", ReqContextTypeResolver.resolveName("data_fetch"));
        try {
            A01.CVz(c4n1, "prepareForNavigation");
            A00.A04.A09(context, c4n1);
            if (intent != null) {
                intent.putExtra("props_bundle", c4n1.A05());
                intent.putExtra(AbstractC76793hO.A00(669), c4n1.getClass());
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
