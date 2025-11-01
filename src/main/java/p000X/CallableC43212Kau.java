package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: X.Kau, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC43212Kau implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C200509el A01;
    public final /* synthetic */ InterfaceC22346Ak7 A02;
    public final /* synthetic */ String[] A03;

    public CallableC43212Kau(FbUserSession fbUserSession, C200509el c200509el, InterfaceC22346Ak7 interfaceC22346Ak7, String[] strArr) {
        this.A03 = strArr;
        this.A01 = c200509el;
        this.A00 = fbUserSession;
        this.A02 = interfaceC22346Ak7;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        String[] strArr = this.A03;
        HashMap map = new HashMap(strArr.length);
        for (String str : strArr) {
            try {
                C40671JNo c40671JNo = (C40671JNo) C273418w.A0D(this.A01.A01);
                FbUserSession fbUserSession = this.A00;
                Object obj = this.A02.B8f().get(str);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                int iA01 = AnonymousClass001.A01(obj);
                C24750yX.A0G(str, 1);
                JYK jyk = (JYK) C273418w.A0D(c40671JNo.A00);
                jyk.A03 = AbstractC22351AkC.A00(606);
                jyk.A01 = str;
                jyk.A01(iA01);
                C55J c55jA00 = jyk.A00();
                c55jA00.A08(fbUserSession);
                map.put(str, c55jA00);
            } catch (C79373mT | IOException | RuntimeException e) {
                C18960nH.A0L(AnonymousClass001.A0Y(this), "Animating emoji asset not found: %s", e, str);
                return null;
            }
        }
        C200509el c200509el = this.A01;
        c200509el.A04 = true;
        c200509el.A03 = map;
        return map;
    }
}
