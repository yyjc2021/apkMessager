package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.6km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142086km {
    public final C142096kn A00;

    public C142086km(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC875145m interfaceC875145m, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, C77783jP c77783jP, String str, String str2) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C142096kn(context, abstractC10740Re, c0x0, lifecycleOwner, fbUserSession, callerContext, interfaceC875145m, interfaceC88804Cb, c29b, c77783jP, str2);
    }
}
