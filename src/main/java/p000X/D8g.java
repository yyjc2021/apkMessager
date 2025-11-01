package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D8g {
    public static final D8g A00 = new D8g();

    @NeverInline
    public static final void A00(Context context, ThreadKey threadKey, Function1 function1) {
        C24750yX.A0I(context, threadKey);
        if (threadKey.A15()) {
            AbstractC165637oT.A0Z(threadKey, AbstractC272018e.A07(context, 99300)).A03(new C28101DLv(function1, 6));
        } else {
            function1.invoke(AbstractC93744aC.A0n(threadKey));
        }
    }

    @NeverInline
    public final void A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC44492KxZ interfaceC44492KxZ, InterfaceC44496Kxd interfaceC44496Kxd, CKR ckr, String str, String str2) {
        AbstractC165637oT.A1P(fbUserSession, threadKey, str2);
        A00(context, threadKey, new C29739DxX(context, fbUserSession, threadKey, interfaceC44492KxZ, interfaceC44496Kxd, ckr, str, str2));
    }
}
