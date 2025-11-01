package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.pushlite.model.PushInfraMetaData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5x6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5x6 {
    public final C5x7 A00;

    @NeverInline
    public C5x6(Context context, FbUserSession fbUserSession, C1ZI c1zi, PushInfraMetaData pushInfraMetaData, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C5x7(context, fbUserSession, c1zi, pushInfraMetaData);
    }
}
