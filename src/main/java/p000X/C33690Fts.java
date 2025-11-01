package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.EnumC0183xc6a3c454;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fts */
/* loaded from: classes7.dex */
public final class C33690Fts {
    public final C34404GPt A00;

    public C33690Fts(Context context, FbUserSession fbUserSession, ThreadKey threadKey, FNA fna, C34138G8p c34138G8p, C34149G9k c34149G9k, EnumC0183xc6a3c454 enumC0183xc6a3c454, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34404GPt c34404GPt = new C34404GPt();
        c34404GPt.A02 = C1Y9.A02;
        c34404GPt.A06 = C1YE.A01;
        c34404GPt.A00 = context;
        c34404GPt.A05 = threadKey;
        c34404GPt.A08 = c34138G8p;
        c34404GPt.A09 = c34149G9k;
        c34404GPt.A07 = fna;
        c34404GPt.A0B = enumC0183xc6a3c454;
        c34404GPt.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34404GPt;
    }
}
