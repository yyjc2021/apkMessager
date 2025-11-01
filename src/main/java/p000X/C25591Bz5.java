package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Bz5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25591Bz5 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    public C25591Bz5() {
        super("AdminAssistCommandSequenceSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A02;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, immutableList, migColorScheme);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C26u c26uA00 = C26D.A00(c44101wk);
        C2GG c2ggA05 = C2GF.A05(c44101wk);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        Integer numValueOf = Integer.valueOf(C01892.messenger_qps_messenger_admin_assist_qp);
        c33291beA0Z.A01 = numValueOf;
        c33291beA0Z.A00 = numValueOf;
        c2ggA05.A2S(AbstractC22359AkK.A02(c33291beA0Z.A00(), migColorScheme));
        c2ggA05.A0G();
        AbstractC93744aC.A1E(c2ggA05, EnumC45451zD.A06);
        c2ggA05.A0a(60.0f);
        c2ggA05.A0p(60.0f);
        c26uA00.A2P(AbstractC165617oR.A0C(c2ggA05));
        C26u c26uA002 = C26D.A00(c44101wk);
        C2HE c2heA05 = C2H9.A05(c44101wk, 0);
        AbstractC165607oQ.A1P(c44101wk, c2heA05, 2132018062);
        c2heA05.A2Y();
        c2heA05.A2U();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AbstractC165607oQ.A1L(c26uA002, c2heA05);
        C2HE c2heA052 = C2H9.A05(c44101wk, 0);
        AbstractC22358AkJ.A1P(c2heA052, c44101wk.A0P(2132018061));
        AbstractC93744aC.A1E(c2heA052, AbstractC22356AkH.A0P(migColorScheme, c2heA052));
        AbstractC165617oR.A1G(c2heA052, EnumC45451zD.A03);
        AbstractC165607oQ.A1L(c26uA002, c2heA052);
        AbstractC22352AkD.A1G(c26uA002, c26uA00);
        c51502PvA00.A05(c26uA00.A00);
        c45131yYA0W.A00(c51502PvA00);
        AbstractC22352AkD.A1I(c44101wk);
        C22600AoJ c22600AoJ = new C22600AoJ();
        c22600AoJ.A00 = fbUserSession;
        List listA0t = c22600AoJ.A01;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c22600AoJ.A01 = listA0t;
        }
        listA0t.add(immutableList);
        return AbstractC22356AkH.A0O(c45131yYA0W, c22600AoJ);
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
                C25591Bz5 c25591Bz5 = (C25591Bz5) abstractC874845h;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c25591Bz5.A01;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25591Bz5.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A02;
                ImmutableList immutableList2 = c25591Bz5.A02;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
