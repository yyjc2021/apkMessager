package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.Dbk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28494Dbk implements InterfaceC22149AgZ {
    public MigColorScheme A00;
    public C4H5 A01;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    @Override // p000X.InterfaceC22149AgZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, c44101wk, c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 6);
        DA3 da3 = (DA3) AbstractC272018e.A05(82350);
        C56332fO c56332fOA01 = DA3.A01(da3);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22352AkD.A1B(c56332fOA01, "in_thread_editing_button_shown");
            c56332fOA01.Beo();
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!((AbstractC187088rA) interfaceC164647mX).A0F) {
            z = C6EI.A09(interfaceC164647mX) ? false : true;
        }
        String strA0t = C18N.A0t(c44101wk.A0C, 2132023792);
        EnumC34141dR enumC34141dR = EnumC34141dR.A2f;
        C2JK c2jk = C2JK.SIZE_36;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22400Al0(14, this, da3, z));
        MigColorScheme migColorScheme = this.A00;
        EnumC45781zm enumC45781zm = EnumC45781zm.A05;
        EnumC44601xd enumC44601xd = EnumC44601xd.A07;
        C29Y c29y = C29X.A02;
        return new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, AbstractC22361AkM.A0K(AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0t(C0RG.A0N, strA0t, 0), 1), 0), enumC45781zm, enumC44601xd, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, strA0t, true);
    }

    @Override // p000X.InterfaceC22149AgZ
    public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, interfaceC21908AcS);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        Capabilities capabilities = c131016Ek.A01.A00;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        if (C6EI.A0F(interfaceC164647mX) && ((!((AbstractC187088rA) interfaceC164647mX).A0F || C6EI.A09(interfaceC164647mX)) && capabilities.A00(252))) {
            if (C18N.A1X(C34781ei.A03((C34781ei) C272118f.A01(67762), fbUserSession), 72341650292415907L)) {
                return zA0Q;
            }
        }
        return false;
    }
}
