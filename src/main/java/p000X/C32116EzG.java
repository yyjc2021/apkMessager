package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EzG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32116EzG extends AbstractC874845h {
    public static final C273418w A05 = ECG.A0L();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36406HRg A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31766EsG A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36356HPh A04;

    public C32116EzG() {
        super("FriendsTabLifeEventsSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C31766EsG c31766EsG = this.A02;
        InterfaceC36406HRg interfaceC36406HRg = this.A01;
        InterfaceC36356HPh interfaceC36356HPh = this.A04;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0J(1, fbUserSession, migColorScheme, c31766EsG, interfaceC36406HRg);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(A05);
        C1BN.A09();
        int iA08 = C18N.A08(C1CO.A08(), 36597407741382469L);
        ImmutableList immutableList = c31766EsG.A01;
        C113425Ts c113425TsA05 = C113415Tr.A05(c44101wk);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        c0m4A0I.get();
        sbA0k.append(c44101wk.A0P(C31351Sk.A00() ? 2132022921 : 2132024681));
        sbA0k.append(" (");
        sbA0k.append(c31766EsG.A00);
        c113425TsA05.A2S(C18P.A0o(sbA0k));
        c113425TsA05.A2R(migColorScheme);
        if (immutableList.size() > iA08) {
            c113425TsA05.A2P(2132024680);
            C113415Tr c113415Tr = c113425TsA05.A01;
            c113415Tr.A08 = true;
            c113415Tr.A01 = ViewOnClickListenerC34509Gah.A00(interfaceC36406HRg, 7);
        }
        int size = immutableList.size();
        int i = new int[]{iA08, size}[0];
        if (size < i) {
            i = size;
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A05(c113425TsA05.A2N());
        c45131yYA0W.A00(c51502PvA00);
        C32110EzA c32110EzA = new C32110EzA();
        c32110EzA.A00 = fbUserSession;
        c32110EzA.A03 = migColorScheme;
        c32110EzA.A02 = interfaceC36406HRg;
        c32110EzA.A05 = immutableList.subList(0, i);
        c32110EzA.A01 = FL5.A02;
        c32110EzA.A04 = interfaceC36356HPh;
        C45141yZ c45141yZ = c45131yYA0W.A00;
        c45141yZ.A00.add(c32110EzA);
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
                C32116EzG c32116EzG = (C32116EzG) abstractC874845h;
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c32116EzG.A03;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32116EzG.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C31766EsG c31766EsG = this.A02;
                C31766EsG c31766EsG2 = c32116EzG.A02;
                if (c31766EsG != null) {
                    if (!c31766EsG.equals(c31766EsG2)) {
                        return false;
                    }
                } else if (c31766EsG2 != null) {
                    return false;
                }
                InterfaceC36406HRg interfaceC36406HRg = this.A01;
                InterfaceC36406HRg interfaceC36406HRg2 = c32116EzG.A01;
                if (interfaceC36406HRg != null) {
                    if (!interfaceC36406HRg.equals(interfaceC36406HRg2)) {
                        return false;
                    }
                } else if (interfaceC36406HRg2 != null) {
                    return false;
                }
                InterfaceC36356HPh interfaceC36356HPh = this.A04;
                InterfaceC36356HPh interfaceC36356HPh2 = c32116EzG.A04;
                if (interfaceC36356HPh != null) {
                    if (!interfaceC36356HPh.equals(interfaceC36356HPh2)) {
                        return false;
                    }
                } else if (interfaceC36356HPh2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
