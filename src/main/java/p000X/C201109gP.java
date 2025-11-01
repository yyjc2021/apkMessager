package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import java.util.Set;

/* renamed from: X.9gP */
/* loaded from: classes5.dex */
public final class C201109gP {
    public Context A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(View view, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, Message message, ThreadKey threadKey) {
        TreeJNI treeJNIA0L;
        String queryParameter;
        C138736ef c138736efAyI;
        C6J2 c6j2;
        Enum enumA0h;
        I8V i8vBHs;
        String strA0m;
        AbstractC93764aE.A13(fbUserSession, interfaceC22305AjS, view);
        String strA0o = ((HT4) interfaceC22305AjS).A0o();
        if (strA0o == null || strA0o.length() == 0) {
            return;
        }
        if (message == null || (i8vBHs = interfaceC22305AjS.BHs()) == null || (strA0m = i8vBHs.A0m()) == null || !"User".equals(i8vBHs.getTypeName())) {
            try {
                Uri uriA04 = C0C4.A04(strA0o);
                if (uriA04 != null) {
                    C138736ef c138736efAyI2 = interfaceC22305AjS.AyI();
                    if (c138736efAyI2 != null && (interfaceC22305AjS instanceof C118265hN) && (c138736efAyI = ((C118265hN) interfaceC22305AjS).AyI()) != null && (enumA0h = c138736efAyI.A0h((c6j2 = C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), -351684304)) != null && enumA0h != c6j2 && enumA0h != C6J2.VOD_READY && threadKey != null) {
                        uriA04 = uriA04.buildUpon().appendQueryParameter("thread", C18O.A0g(threadKey)).build();
                    }
                    String host = uriA04.getHost();
                    String path = uriA04.getPath();
                    if (host == null || host.length() == 0 || path == null || path.length() == 0 || !(("facebook.com".equalsIgnoreCase(host) || AbstractC93724aA.A00(212).equalsIgnoreCase(host)) && C24750yX.A0W("/fbaudio/", 1, C24750yX.A04(path)))) {
                        Uri.Builder builderBuildUpon = uriA04.buildUpon();
                        builderBuildUpon.appendQueryParameter("d", "m");
                        if (c138736efAyI2 != null && "Video".equals(c138736efAyI2.getTypeName())) {
                            builderBuildUpon.appendQueryParameter("vh", ("Video".equals(c138736efAyI2.getTypeName()) && (treeJNIA0L = c138736efAyI2.A0L(106164915, C58462jc.class, 1307891402)) != null && treeJNIA0L.getBooleanValue(-103505974)) ? "e" : "i");
                        }
                        uriA04 = builderBuildUpon.build();
                    } else {
                        Set<String> queryParameterNames = uriA04.getQueryParameterNames();
                        String strA00 = AbstractC76793hO.A00(180);
                        if (queryParameterNames.contains(strA00) && (queryParameter = uriA04.getQueryParameter(strA00)) != null && queryParameter.length() != 0) {
                            Uri.Builder builder = new Uri.Builder();
                            builder.scheme("https");
                            builder.authority("fb.audio");
                            builder.path("live");
                            builder.appendPath(queryParameter);
                            uriA04 = builder.build();
                        }
                        ((C140926iV) C273418w.A0D(this.A01)).A0K(this.A00, uriA04, fbUserSession, message, EnumC93794aH.A1Q);
                        if (message == null) {
                            return;
                        }
                    }
                    C24750yX.A0C(uriA04);
                    ((C140926iV) C273418w.A0D(this.A01)).A0K(this.A00, uriA04, fbUserSession, message, EnumC93794aH.A1Q);
                    if (message == null) {
                    }
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            throw AnonymousClass001.A0O();
        }
        C34410GQa c34410GQa = (C34410GQa) AbstractC165627oS.A12(this.A00, 100121);
        C1CP c1cp = new C1CP();
        c1cp.A04(strA0m);
        c34410GQa.A03(c0x0, fbUserSession, new User(c1cp));
        ((C5w7) C273418w.A0D(this.A02)).A0K(view.getContext(), fbUserSession, message, EnumC125845w6.A0A.toString());
    }
}
