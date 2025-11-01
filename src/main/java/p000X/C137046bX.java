package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137046bX {
    public final C137056bY A00;

    public C137046bX(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136706ay c136706ay, C137026bV c137026bV, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, InterfaceC165107nL interfaceC165107nL, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137056bY(context, c0x0, lifecycleOwner, fbUserSession, abstractC90674Kz, c136706ay, c137026bV, interfaceC161447h8, interfaceC161457h9, ebb, interfaceC165107nL);
    }
}
