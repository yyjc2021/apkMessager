package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.6bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137076bb {
    public final C137086bc A00;

    public C137076bb(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, ThreadViewParams threadViewParams, String str) {
        if (!str.equals("TextWatchers")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C137086bc(context, lifecycleOwner, fbUserSession, abstractC90674Kz, interfaceC161447h8, interfaceC161457h9, ebb, threadViewParams);
    }
}
