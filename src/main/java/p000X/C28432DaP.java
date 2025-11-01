package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28432DaP implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02 = AbstractC22354AkF.A0H();
    public final C0K4 A03 = C22782ArZ.A00(C0RG.A0C, this, 16);

    @NeverInline
    public C28432DaP(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        Integer num = C0RG.A00;
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22436Ala(this, null, 22), AbstractC43031uk.A06(num), 2);
    }
}
