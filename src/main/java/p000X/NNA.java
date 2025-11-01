package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.params.HttpClientParams;

/* loaded from: classes9.dex */
public final class NNA {
    public static final NNA A00 = new NNA();

    public static final boolean A00(Uri uri) {
        String strA0k = C18O.A0k(C1CO.A08(), 36888752551692085L);
        if (strA0k.length() == 0) {
            return false;
        }
        return AbstractC12100Xa.A15(AbstractC12100Xa.A0x(AbstractC18130li.A0M(strA0k, new char[]{'|'}, 0)), uri.getHost());
    }

    public static final boolean A01(Uri uri) {
        String scheme;
        String host;
        List listA0M = AbstractC18130li.A0M(C18O.A0k(C1CO.A08(), 36888752551429940L), new char[]{'|'}, 0);
        String scheme2 = uri.getScheme();
        if ((scheme2 != null && scheme2.equals("https")) || ((scheme = uri.getScheme()) != null && scheme.equals("http"))) {
            String host2 = uri.getHost();
            String strA00 = AbstractC93724aA.A00(363);
            if (((host2 != null && host2.equals(strA00)) || ((host = uri.getHost()) != null && host.equals("hz.me"))) && uri.getPathSegments().size() > 1 && listA0M.contains(uri.getPathSegments().get(0))) {
                return true;
            }
        }
        return false;
    }

    public final void A02(Uri uri, FbUserSession fbUserSession, Function1 function1, Function1 function12, Function2 function2) {
        HttpHead httpHead = new HttpHead(uri.toString());
        HttpClientParams.setRedirecting(httpHead.getParams(), false);
        int iMin = Math.min(C18N.A08(C1CO.A08(), 36607277575119004L) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 2000);
        C2q2 c2q2A00 = AbstractC85523yc.A00("HorizonLinkHandlingHelper", new C50265OJc(), httpHead);
        c2q2A00.A00 = iMin;
        ListenableFuture listenableFuture = ((C60192oE) C272118f.A01(16900)).A00(c2q2A00.A00()).A02;
        C24750yX.A0C(listenableFuture);
        C1E6.A0D(new C49933O4s(3, function1, uri, fbUserSession, function2, function12), listenableFuture);
    }
}
