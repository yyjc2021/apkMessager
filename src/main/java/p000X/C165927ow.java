package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165927ow implements InterfaceC22188AhH {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final InterfaceC90084Ig A02;

    public C165927ow(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(interfaceC90084Ig, 3);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = interfaceC90084Ig;
    }

    @Override // p000X.InterfaceC22188AhH
    public String Az1(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        String string = context.getString(((AbstractC187088rA) interfaceC164647mX).A05.A00() == C2MA.NOT_BLOCKED ? 2132025699 : 2132025972);
        C24750yX.A0F(string);
        return string;
    }

    @Override // p000X.InterfaceC22188AhH
    public boolean Bux(Context context, View view, InterfaceC164647mX interfaceC164647mX) {
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC164647mX);
        CRZ crz = (CRZ) AbstractC272018e.A07(context, 67017);
        FbUserSession fbUserSession = this.A00;
        UserKey userKey = ((AbstractC187088rA) interfaceC164647mX).A05.A03;
        if (userKey == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = this.A01;
        InterfaceC90084Ig interfaceC90084Ig = this.A02;
        Context context2 = (Context) AbstractC93744aC.A0f(crz.A00, 66026);
        AbstractC42681u7.A02(null, null, new C29036Dly(context2, fbUserSession, threadKey, crz, userKey, interfaceC90084Ig, null), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
        return zA0Q;
    }

    @Override // p000X.InterfaceC22188AhH
    public boolean D8Z(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        return (abstractC187088rA.A0F || C6EI.A09(interfaceC164647mX) || abstractC187088rA.A05.A03 == null) ? false : true;
    }
}
