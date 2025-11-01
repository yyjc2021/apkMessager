package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26712CiL {
    public final DB3 A00;

    public C26712CiL(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C41681s6 c41681s6, C26791Cjc c26791Cjc, DAT dat, C4CP c4cp, Long l, String str, String str2) {
        if (!str.equals("Core")) {
            throw C18P.A0h(str);
        }
        DB3 db3 = new DB3();
        db3.A05 = C1Y9.A02;
        db3.A00 = -1;
        db3.A0I = C1YE.A01;
        db3.A04 = fbUserSession;
        db3.A01 = context;
        db3.A07 = c41681s6;
        db3.A09 = dat;
        db3.A06 = interfaceC875145m;
        db3.A03 = lifecycleOwner;
        db3.A02 = c0x0;
        db3.A0K = str2;
        db3.A0H = c4cp;
        db3.A0J = l;
        db3.A08 = c26791Cjc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = db3;
    }
}
