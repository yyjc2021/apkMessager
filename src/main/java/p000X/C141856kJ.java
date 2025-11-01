package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141856kJ implements InterfaceC30531Og {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public C141856kJ(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68824);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        C141866kK c141866kK = (C141866kK) this.A00.A00.get();
        if (((MobileConfigUnsafeContext) c141866kK.A01).Ac4(72342788456457358L)) {
            ((C3JL) C273418w.A0D(c141866kK.A00)).A00();
        }
    }
}
