package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtI */
/* loaded from: classes7.dex */
public final class C33654FtI {
    public final C30407ELr A00;

    public C33654FtI(Context context, FbUserSession fbUserSession, LithoView lithoView, C33780Fvb c33780Fvb, ThreadKey threadKey, EnumC35341fo enumC35341fo, Long l, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C30407ELr c30407ELr = new C30407ELr();
        c30407ELr.A02 = C1Y9.A02;
        c30407ELr.A07 = C1YE.A01;
        c30407ELr.A00 = context;
        c30407ELr.A08 = enumC35341fo;
        c30407ELr.A05 = c33780Fvb;
        c30407ELr.A01 = fbUserSession;
        c30407ELr.A03 = lithoView;
        c30407ELr.A09 = l;
        c30407ELr.A06 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c30407ELr;
    }
}
