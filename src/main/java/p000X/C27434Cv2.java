package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Cv2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27434Cv2 {
    public final C0K4 A00 = AnonymousClass016.A00(C0RG.A0C, C29236DpN.A00);

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(Resources resources, Drawable drawable, Uri uri, Function1 function1) {
        C18P.A1I(drawable, uri);
        if (drawable instanceof C7n7) {
            C1075753k c1075753kA05 = C1075053c.A03().A05(resources, C5LL.A01(uri, null));
            C7n7 c7n7 = (C7n7) drawable;
            C1075753k c1075753kAsX = c7n7.AsX();
            if (c1075753kAsX != null && !c1075753kAsX.equals(c1075753kA05)) {
                ((InterfaceC164557mN) this.A00.getValue()).Cmq(c7n7);
            } else if (c7n7.AsX() != null) {
                return;
            }
            ((InterfaceC164557mN) this.A00.getValue()).ATM(null, null, null, c7n7, c1075753kA05, null, new C22713AqE(function1, 3), CallerContext.A0B("javaClass"));
        }
    }
}
