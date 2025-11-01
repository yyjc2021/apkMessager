package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.SoH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57484SoH {
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final S83 A00(FbUserSession fbUserSession, C62082rd c62082rd, String str, Function2 function2) {
        Function0 c56252Rz4;
        S83 s83 = new S83(c62082rd.requireContext());
        Function0 function0 = s83.A04;
        if (function0 != null) {
            function0.invoke();
        }
        if (s83.isAttachedToWindow()) {
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(s83);
            if (lifecycleOwner == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC36434HSp.A00(255));
                sbA0k.append(s83);
                throw AnonymousClass001.A0P(AnonymousClass001.A0e(AbstractC36434HSp.A00(135), sbA0k));
            }
            c56252Rz4 = JBI.A00(s83, lifecycleOwner.getLifecycle());
        } else {
            C03G c03g = new C03G();
            ViewOnAttachStateChangeListenerC36671HbK viewOnAttachStateChangeListenerC36671HbK = new ViewOnAttachStateChangeListenerC36671HbK(c03g, s83, 0);
            s83.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC36671HbK);
            c03g.element = new L73(7, s83, viewOnAttachStateChangeListenerC36671HbK);
            c56252Rz4 = new C56252Rz4(c03g, 19);
        }
        s83.A04 = c56252Rz4;
        s83.A08(AbstractC58461THe.A01(new U3T(fbUserSession, str, function2), -56776608, true));
        return s83;
    }
}
