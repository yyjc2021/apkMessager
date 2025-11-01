package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes6.dex */
public final class Db1 implements InterfaceC30139E9z {
    public long A00;
    public long A01;
    public Context A02;
    public CxA A03;
    public List A04;
    public List A05;

    @Override // p000X.InterfaceC30139E9z
    public Object APB(FbUserSession fbUserSession, E90 e90, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C29049DmB(fbUserSession, (InterfaceC09350Kg) null, this, e90, 9));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    @Override // p000X.InterfaceC30139E9z
    public InterfaceC17500kW B5j(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w c273418wA00 = AbstractC29061Hl.A00(this.A02, fbUserSession, 99769);
        return AbstractC22359AkK.A15(new C07400Ar(new C29049DmB(AbstractC81153pm.A00(C22398Aky.A04(c273418wA00, this, 24), C5U8.A00), (InterfaceC09350Kg) null, this, c273418wA00, 10)));
    }
}
