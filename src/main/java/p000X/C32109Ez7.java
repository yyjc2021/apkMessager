package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ez7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32109Ez7 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C209109wp A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6T9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181628gl A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C32109Ez7() {
        super("ReviewSelectedMessagesListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -785606093) {
            C2QD c2qd = (C2QD) obj;
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c2qd.A01;
            InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) c2qd.A00;
            C18P.A1I(interfaceC22329Ajq, interfaceC22329Ajq2);
            return Boolean.valueOf(AbstractC202579jE.A00(interfaceC22329Ajq, interfaceC22329Ajq2));
        }
        if (i != 1601376001) {
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        InterfaceC22329Ajq interfaceC22329Ajq3 = (InterfaceC22329Ajq) ((C2QO) obj).A01;
        C32109Ez7 c32109Ez7 = (C32109Ez7) c4aq;
        FbUserSession fbUserSession = c32109Ez7.A00;
        C6T9 c6t9 = c32109Ez7.A03;
        C181628gl c181628gl = c32109Ez7.A04;
        InterfaceC187048r6 interfaceC187048r6 = c32109Ez7.A01;
        AbstractC22363AkO.A1U(fbUserSession, c6t9, c181628gl, interfaceC187048r6);
        C24750yX.A0G(interfaceC22329Ajq3, 5);
        C2Q5 c2q5 = new C2Q5();
        C31914Evg c31914Evg = new C31914Evg();
        c31914Evg.A00 = fbUserSession;
        c31914Evg.A04 = interfaceC22329Ajq3;
        c31914Evg.A02 = c6t9;
        c31914Evg.A03 = c181628gl;
        c31914Evg.A01 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0d(c31914Evg, c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        C209109wp c209109wp = this.A02;
        MigColorScheme migColorScheme = this.A05;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, c209109wp, migColorScheme);
        int size = c209109wp.A01.A01.size();
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        BZN bznA05 = C25422BwM.A05(c44101wk);
        bznA05.A2P(fbUserSession);
        bznA05.A01.A07 = ((AbstractC88894Cm) bznA05).A02.A0C(2132032790);
        bznA05.A02.set(2);
        Context context = c44101wk.A0C;
        Resources resources = context.getResources();
        Integer numValueOf = Integer.valueOf(size);
        bznA05.A01.A06 = resources.getQuantityString(R.plurals._name_removed__res_0x7f1200fd, size, numValueOf);
        bznA05.A2Q(migColorScheme);
        c51502PvA00.A05(bznA05.A2N());
        c45131yYA0W.A00(c51502PvA00);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        C113425Ts c113425TsA05 = C113415Tr.A05(c44101wk);
        c113425TsA05.A2S(AbstractC165617oR.A0u(c44101wk, numValueOf, 2132032789));
        c113425TsA05.A2R(migColorScheme);
        c51502PvA002.A05(c113425TsA05.A2N());
        c45131yYA0W.A00(c51502PvA002);
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(c209109wp.A00(context, fbUserSession));
        c2q1A00.A04(AbstractC90174Ip.A08(c44101wk, C32111EzB.class, "SelectMessagesMessageListSection"));
        c2q1A00.A05(AbstractC90174Ip.A07(c44101wk, C32111EzB.class, "SelectMessagesMessageListSection"));
        c45131yYA0W.A00(c2q1A00);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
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
                C32109Ez7 c32109Ez7 = (C32109Ez7) abstractC874845h;
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = c32109Ez7.A05;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32109Ez7.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C6T9 c6t9 = this.A03;
                C6T9 c6t92 = c32109Ez7.A03;
                if (c6t9 != null) {
                    if (!c6t9.equals(c6t92)) {
                        return false;
                    }
                } else if (c6t92 != null) {
                    return false;
                }
                C181628gl c181628gl = this.A04;
                C181628gl c181628gl2 = c32109Ez7.A04;
                if (c181628gl != null) {
                    if (!c181628gl.equals(c181628gl2)) {
                        return false;
                    }
                } else if (c181628gl2 != null) {
                    return false;
                }
                C209109wp c209109wp = this.A02;
                C209109wp c209109wp2 = c32109Ez7.A02;
                if (c209109wp != null) {
                    if (!c209109wp.equals(c209109wp2)) {
                        return false;
                    }
                } else if (c209109wp2 != null) {
                    return false;
                }
                InterfaceC187048r6 interfaceC187048r6 = this.A01;
                InterfaceC187048r6 interfaceC187048r62 = c32109Ez7.A01;
                if (interfaceC187048r6 != null) {
                    if (!interfaceC187048r6.equals(interfaceC187048r62)) {
                        return false;
                    }
                } else if (interfaceC187048r62 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
