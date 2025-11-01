package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.1yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44951yF {
    public final C44961yG A00;

    public C44951yF(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CallerContext callerContext, AbstractC90674Kz abstractC90674Kz, InterfaceC875145m interfaceC875145m, C41681s6 c41681s6, C44791xx c44791xx, C44751xt c44751xt, InterfaceC88804Cb interfaceC88804Cb, EnumC35341fo enumC35341fo, InterfaceC875945w interfaceC875945w, String str, String str2) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C44961yG(context, abstractC10740Re, c0x0, lifecycleOwner, fbUserSession, callerContext, abstractC90674Kz, interfaceC875145m, c41681s6, c44791xx, c44751xt, interfaceC88804Cb, enumC35341fo, interfaceC875945w, str2);
    }
}
