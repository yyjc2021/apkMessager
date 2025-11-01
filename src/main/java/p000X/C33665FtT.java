package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtT */
/* loaded from: classes7.dex */
public final class C33665FtT {
    public final C32820Fch A00;

    public C33665FtT(Context context, FbUserSession fbUserSession, ThreadKey threadKey, HRH hrh, NavigationTrigger navigationTrigger, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32820Fch c32820Fch = new C32820Fch();
        c32820Fch.A02 = C1Y9.A02;
        c32820Fch.A07 = C1YE.A01;
        c32820Fch.A00 = context;
        c32820Fch.A03 = threadKey;
        c32820Fch.A06 = hrh;
        c32820Fch.A08 = navigationTrigger;
        c32820Fch.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32820Fch;
    }
}
