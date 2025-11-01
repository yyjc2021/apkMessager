package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtU */
/* loaded from: classes7.dex */
public final class C33666FtU {
    public final C34098G5d A00;

    public C33666FtU(Context context, View view, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34098G5d c34098G5d = new C34098G5d();
        c34098G5d.A04 = C1Y9.A02;
        c34098G5d.A00 = -1;
        c34098G5d.A07 = C1YE.A01;
        c34098G5d.A01 = context;
        c34098G5d.A06 = threadKey;
        c34098G5d.A02 = view;
        c34098G5d.A08 = str2;
        c34098G5d.A03 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34098G5d;
    }
}
