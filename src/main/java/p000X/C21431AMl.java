package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21431AMl implements InterfaceC22152Agc {
    public final AnonymousClass709 A00 = AnonymousClass709.A0F;
    public final InterfaceC22183AhC A01;

    @NeverInline
    public C21431AMl(InterfaceC22183AhC interfaceC22183AhC) {
        this.A01 = interfaceC22183AhC;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        CharSequence charSequence = ((C142646ln) interfaceC164647mX).A01;
        InterfaceC22183AhC interfaceC22183AhC = this.A01;
        int iAze = interfaceC22183AhC.Aze(context, fbUserSessionA0G, interfaceC164647mX);
        long jA08 = AbstractC165617oR.A08(c44101wk, C01882._name_removed__res_0x7f190031);
        int iAzb = interfaceC22183AhC.Azb(context, interfaceC164647mX);
        long jA082 = AbstractC165617oR.A08(c44101wk, C01882._name_removed__res_0x7f19009a);
        C9M5 c9m5 = new C9M5();
        c9m5.A04 = charSequence;
        c9m5.A01 = iAze;
        c9m5.A03 = jA08;
        c9m5.A00 = iAzb;
        c9m5.A02 = jA082;
        c9m5.A05 = null;
        c9m5.A06 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9m5;
    }
}
