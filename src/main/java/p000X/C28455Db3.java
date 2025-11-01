package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.Db3 */
/* loaded from: classes6.dex */
public final class C28455Db3 implements InterfaceC30139E9z {
    public List A00 = C17700kr.A00;
    public final long A01;
    public final long A02;
    public final Context A03;
    public final CxA A04;

    public C28455Db3(Context context, CxA cxA, long j, long j2) {
        this.A03 = context;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = cxA;
    }

    @Override // p000X.InterfaceC30139E9z
    @NeverInline
    public Object APB(FbUserSession fbUserSession, E90 e90, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C29049DmB(fbUserSession, (InterfaceC09350Kg) null, this, e90, 11));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    @Override // p000X.InterfaceC30139E9z
    public InterfaceC17500kW B5j(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w c273418wA00 = AbstractC29061Hl.A00(this.A03, fbUserSession, 99769);
        return AbstractC22359AkK.A15(new C07400Ar(new C29049DmB(AbstractC81153pm.A00(C22398Aky.A04(c273418wA00, this, 25), C5U8.A00), (InterfaceC09350Kg) null, this, c273418wA00, 12)));
    }
}
