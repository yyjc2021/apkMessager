package p000X;

import android.content.Context;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8Zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178328Zw {
    public final C178338Zx A00;

    public C178328Zw(Context context, Spannable spannable, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO, Capabilities capabilities, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C178338Zx(context, spannable, fbUserSession, threadKey, interfaceC165037nE, c181488gO, capabilities);
    }
}
