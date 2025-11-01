package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136546ah {
    public final C136556ai A00;

    public C136546ah(Context context, ViewGroup viewGroup, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136536ag c136536ag, String str) {
        if (!str.equals("ThreadTitleBar")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C136556ai(context, viewGroup, fbUserSession, abstractC90674Kz, c136536ag);
    }
}
