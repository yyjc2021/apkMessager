package p000X;

import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mie, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47469Mie {
    public static final InterfaceC50547OXy A00;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C48917NdJ c48917NdJ;
        try {
            WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface = (WebViewProviderFactoryBoundaryInterface) N6n.A00(WebViewProviderFactoryBoundaryInterface.class, (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, WebView.getWebViewClassLoader()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null));
            C48916NdI c48916NdI = new C48916NdI();
            c48916NdI.A00 = webViewProviderFactoryBoundaryInterface;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c48917NdJ = c48916NdI;
        } catch (ClassNotFoundException unused) {
            c48917NdJ = new C48917NdJ();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw AnonymousClass001.A0U(e);
        }
        A00 = c48917NdJ;
    }
}
