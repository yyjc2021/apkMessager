package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197119Qe extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22325Ajm A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6T9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function1 A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C197119Qe() {
        super("PinnedMessagesListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == 1171108835) {
            C2QD c2qd = (C2QD) obj;
            Object obj2 = c2qd.A01;
            Object obj3 = c2qd.A00;
            C18P.A1I(obj2, obj3);
            return Boolean.valueOf(Objects.equal(obj2, obj3));
        }
        if (i != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C201649hY c201649hY = (C201649hY) ((C2QO) obj).A01;
        C197119Qe c197119Qe = (C197119Qe) c4aq;
        FbUserSession fbUserSession = c197119Qe.A00;
        C6T9 c6t9 = c197119Qe.A03;
        InterfaceC22325Ajm interfaceC22325Ajm = c197119Qe.A02;
        Function1 function1 = c197119Qe.A06;
        InterfaceC187048r6 interfaceC187048r6 = c197119Qe.A01;
        MigColorScheme migColorScheme = c197119Qe.A04;
        boolean z = c197119Qe.A07;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c6t9, interfaceC22325Ajm, function1);
        AbstractC93754aD.A1M(interfaceC187048r6, migColorScheme);
        C24750yX.A0G(c201649hY, 8);
        C2Q5 c2q5 = new C2Q5();
        C181488gO c181488gO = c201649hY.A00;
        C22597AoG c22597AoG = new C22597AoG(function1, 42);
        C24750yX.A0G(c181488gO, 2);
        C9MA c9ma = new C9MA();
        c9ma.A00 = fbUserSession;
        c9ma.A04 = c181488gO;
        c9ma.A03 = c6t9;
        c9ma.A02 = interfaceC22325Ajm;
        c9ma.A05 = migColorScheme;
        c9ma.A01 = interfaceC187048r6;
        c9ma.A07 = z;
        c9ma.A06 = c22597AoG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2q5.A00 = c9ma;
        return new C2Q6(c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A05;
        AbstractC93754aD.A1K(c44101wk, immutableList);
        C45131yY c45131yY = new C45131yY();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(immutableList);
        c2q1A00.A04(AbstractC90174Ip.A08(c44101wk, C197119Qe.class, "PinnedMessagesListSection"));
        c2q1A00.A05(AbstractC90174Ip.A07(c44101wk, C197119Qe.class, "PinnedMessagesListSection"));
        c45131yY.A00(c2q1A00);
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C197119Qe c197119Qe = (C197119Qe) abstractC874845h;
                MigColorScheme migColorScheme = this.A04;
                MigColorScheme migColorScheme2 = c197119Qe.A04;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c197119Qe.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A07 == c197119Qe.A07) {
                    ImmutableList immutableList = this.A05;
                    ImmutableList immutableList2 = c197119Qe.A05;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    C6T9 c6t9 = this.A03;
                    C6T9 c6t92 = c197119Qe.A03;
                    if (c6t9 != null) {
                        if (!c6t9.equals(c6t92)) {
                            return false;
                        }
                    } else if (c6t92 != null) {
                        return false;
                    }
                    InterfaceC22325Ajm interfaceC22325Ajm = this.A02;
                    InterfaceC22325Ajm interfaceC22325Ajm2 = c197119Qe.A02;
                    if (interfaceC22325Ajm != null) {
                        if (!interfaceC22325Ajm.equals(interfaceC22325Ajm2)) {
                            return false;
                        }
                    } else if (interfaceC22325Ajm2 != null) {
                        return false;
                    }
                    Function1 function1 = this.A06;
                    Function1 function12 = c197119Qe.A06;
                    if (function1 != null) {
                        if (!function1.equals(function12)) {
                            return false;
                        }
                    } else if (function12 != null) {
                        return false;
                    }
                    InterfaceC187048r6 interfaceC187048r6 = this.A01;
                    InterfaceC187048r6 interfaceC187048r62 = c197119Qe.A01;
                    if (interfaceC187048r6 != null) {
                        if (!interfaceC187048r6.equals(interfaceC187048r62)) {
                            return false;
                        }
                    } else if (interfaceC187048r62 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
