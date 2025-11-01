package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dbn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28497Dbn implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final List A01;
    public final boolean A02;
    public final boolean A03;

    @NeverInline
    public C28497Dbn(List list, boolean z, boolean z2) {
        C24750yX.A0G(list, 1);
        this.A01 = list;
        this.A02 = z;
        this.A03 = z2;
        this.A00 = EnumC149266xR.A04;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        Object next;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        List list2 = this.A01;
        if (new C166787qp(fbUserSessionA0G, list2, this.A03).BZY(interfaceC21908AcS, i)) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((InterfaceC30162EAw) next).BZX(interfaceC21908AcS)) {
                    break;
                }
            }
            InterfaceC30162EAw interfaceC30162EAw = (InterfaceC30162EAw) next;
            MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
            if (interfaceC30162EAw != null) {
                CharSequence charSequenceBIX = interfaceC30162EAw.BIX(context, migColorSchemeA0Z, interfaceC21908AcS);
                if (charSequenceBIX == null) {
                    charSequenceBIX = c44101wk.A0P(interfaceC30162EAw.BIe(interfaceC21908AcS));
                }
                boolean z = ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A0F;
                boolean z2 = this.A02;
                boolean zD9B = interfaceC30162EAw.D9B();
                int i2 = C01872._name_removed__res_0x7f1800df;
                if (zD9B) {
                    i2 = C01872._name_removed__res_0x7f180095;
                }
                Float fAMW = interfaceC30162EAw.AMW();
                C22398Aky c22398AkyA04 = C22398Aky.A04(interfaceC30162EAw, interfaceC21908AcS, 39);
                C22472AmC c22472AmCA09 = C22472AmC.A09(interfaceC30162EAw, interfaceC21908AcS, fbUserSessionA0G, 6);
                C18O.A1Q(fbUserSessionA0G, 5, migColorSchemeA0Z);
                C24819Blw c24819Blw = new C24819Blw();
                c24819Blw.A04 = charSequenceBIX;
                c24819Blw.A08 = z;
                c24819Blw.A02 = c1gb;
                c24819Blw.A00 = i2;
                c24819Blw.A01 = fbUserSessionA0G;
                c24819Blw.A09 = z2;
                c24819Blw.A0A = false;
                c24819Blw.A03 = migColorSchemeA0Z;
                c24819Blw.A05 = fAMW;
                c24819Blw.A06 = c22398AkyA04;
                c24819Blw.A07 = c22472AmCA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24819Blw;
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
