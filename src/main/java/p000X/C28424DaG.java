package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28424DaG implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final Context A02;

    @NeverInline
    public C28424DaG(FbUserSession fbUserSession, Context context) {
        this.A00 = fbUserSession;
        this.A02 = context;
        this.A01 = C273318u.A01(context, 82453);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        if (!AbstractC22360AkL.A1b(str)) {
            throw C18P.A0c(str);
        }
        C0M4 c0m4 = this.A01.A00;
        if (((C120075lL) c0m4.get()).A01()) {
            return;
        }
        ((C120075lL) c0m4.get()).A00(new C28046DJr());
    }
}
