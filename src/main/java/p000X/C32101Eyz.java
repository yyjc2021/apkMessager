package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Eyz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32101Eyz extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJ3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C32101Eyz() {
        super("FriendsTabTrendingCommunitiesSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        EJ3 ej3 = this.A01;
        C24750yX.A0G(c44101wk, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, ej3);
        C113425Ts c113425TsA05 = C113415Tr.A05(c44101wk);
        c113425TsA05.A2S(c44101wk.A0P(2132031473));
        c113425TsA05.A2R(migColorScheme);
        List list = ej3.A03.A00;
        if (list.size() > AbstractC50342Jp.A00(fbUserSession)) {
            C29Y c29y = C29X.A02;
            AbstractC22360AkL.A1D(c113425TsA05, null, C0RG.A00, new C22403Al3(4, fbUserSession, c44101wk));
            c113425TsA05.A2P(2132031474);
            String strA0P = c44101wk.A0P(2132031475);
            C113415Tr c113415Tr = c113425TsA05.A01;
            c113415Tr.A06 = strA0P;
            c113415Tr.A08 = true;
            c113415Tr.A01 = new ViewOnClickListenerC34508Gag(c44101wk, fbUserSession, 2);
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A05(c113425TsA05.A2N());
        c45131yYA0W.A00(c51502PvA00);
        C32108Ez6 c32108Ez6 = new C32108Ez6();
        c32108Ez6.A00 = fbUserSession;
        c32108Ez6.A02 = migColorScheme;
        c32108Ez6.A01 = ej3.A01;
        c32108Ez6.A03 = AbstractC12100Xa.A0p(list, (int) AbstractC50342Jp.A00(fbUserSession));
        C45141yZ c45141yZ = c45131yYA0W.A00;
        c45141yZ.A00.add(c32108Ez6);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32101Eyz c32101Eyz = (C32101Eyz) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c32101Eyz.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32101Eyz.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EJ3 ej3 = this.A01;
                EJ3 ej32 = c32101Eyz.A01;
                if (ej3 != null) {
                    if (!ej3.equals(ej32)) {
                        return false;
                    }
                } else if (ej32 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
