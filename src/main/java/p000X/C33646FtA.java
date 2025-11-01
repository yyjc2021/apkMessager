package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33646FtA {
    public final GJ9 A00;

    public C33646FtA(Context context, Uri uri, FbUserSession fbUserSession, Message message, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        GJ9 gj9 = new GJ9();
        gj9.A03 = C1Y9.A02;
        gj9.A05 = C1YE.A01;
        gj9.A00 = context;
        gj9.A02 = fbUserSession;
        gj9.A01 = uri;
        gj9.A04 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = gj9;
    }
}
