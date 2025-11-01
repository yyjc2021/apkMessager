package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5AT */
/* loaded from: classes4.dex */
public final class C5AT implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C109625Cf c109625CfA00;
        C5AU c5au = (C5AU) interfaceC163557ke;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c5au);
        C1083656w c1083656w = new C1083656w();
        c1083656w.A00 = c5au.getId();
        c1083656w.A08(c5au.A06);
        c1083656w.A01();
        EnumC34141dR enumC34141dR = c5au.A01;
        if (enumC34141dR != null) {
            Integer num = C0RG.A0N;
            MigColorScheme migColorScheme = c5au.A04;
            C24750yX.A0G(migColorScheme, 0);
            c109625CfA00 = AbstractC26536CfK.A00(enumC34141dR, EnumC44601xd.A09, EnumC45781zm.A04, migColorScheme, num, 0);
        } else {
            c109625CfA00 = null;
        }
        c1083656w.A03 = c109625CfA00;
        c1083656w.A07(c5au.A05);
        c1083656w.A05(c5au.A04);
        c1083656w.A04 = new C49620Nrb(fbUserSession, c5au, this);
        InterfaceC165347no interfaceC165347no = c5au.A03;
        ImmutableList immutableListM410of = interfaceC165347no == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) interfaceC165347no);
        C24750yX.A0C(immutableListM410of);
        c1083656w.A09 = immutableListM410of;
        InterfaceC163557ke interfaceC163557keA00 = c1083656w.A00();
        C24750yX.A0C(interfaceC163557keA00);
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(interfaceC163557keA00);
        return c58hA05.A2N();
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AU.class;
    }
}
