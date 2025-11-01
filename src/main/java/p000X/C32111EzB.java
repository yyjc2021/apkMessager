package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32111EzB extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C209109wp A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33783Fve A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33784Fvf A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22325Ajm A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6T9 A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181628gl A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0A;

    public C32111EzB() {
        super("SelectMessagesMessageListSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zA00;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            C4AQ c4aq = c89744Gn.A00.A01;
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c82803sj.A01;
            InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) c82803sj.A00;
            ImmutableList immutableList = ((C32111EzB) c4aq).A0A;
            C18Q.A0W(immutableList, interfaceC22329Ajq, interfaceC22329Ajq2);
            if (interfaceC22329Ajq.equals(interfaceC22329Ajq2)) {
                boolean zContains = interfaceC22329Ajq instanceof C181488gO ? immutableList.contains(((C181488gO) interfaceC22329Ajq).A03.A1f) : false;
                boolean zContains2 = interfaceC22329Ajq2 instanceof C181488gO ? immutableList.contains(((C181488gO) interfaceC22329Ajq2).A03.A1f) : false;
                zA00 = true;
                if (zContains != zContains2) {
                }
            } else {
                zA00 = false;
            }
        } else {
            if (i != 1171108835) {
                if (i != 1463818325) {
                    return null;
                }
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                InterfaceC22329Ajq interfaceC22329Ajq3 = (InterfaceC22329Ajq) ((C2QO) obj).A01;
                C32111EzB c32111EzB = (C32111EzB) c4aq2;
                FbUserSession fbUserSession = c32111EzB.A01;
                C6T9 c6t9 = c32111EzB.A07;
                C181628gl c181628gl = c32111EzB.A08;
                InterfaceC22325Ajm interfaceC22325Ajm = c32111EzB.A06;
                InterfaceC187048r6 interfaceC187048r6 = c32111EzB.A02;
                MigColorScheme migColorScheme = c32111EzB.A09;
                C33783Fve c33783Fve = c32111EzB.A04;
                ImmutableList immutableList2 = c32111EzB.A0A;
                C24750yX.A0G(c41681s6, 0);
                AbstractC22363AkO.A1U(fbUserSession, c6t9, c181628gl, interfaceC22325Ajm);
                C24750yX.A0G(interfaceC187048r6, 6);
                AbstractC22362AkN.A1U(migColorScheme, c33783Fve, immutableList2);
                C24750yX.A0G(interfaceC22329Ajq3, 10);
                C2Q5 c2q5 = new C2Q5();
                boolean zContains3 = interfaceC22329Ajq3 instanceof C181488gO ? immutableList2.contains(((C181488gO) interfaceC22329Ajq3).A03.A1f) : false;
                C9MH c9mh = new C9MH();
                c9mh.A00 = fbUserSession;
                c9mh.A06 = interfaceC22329Ajq3;
                c9mh.A03 = interfaceC22325Ajm;
                c9mh.A04 = c6t9;
                c9mh.A05 = c181628gl;
                c9mh.A01 = interfaceC187048r6;
                c9mh.A07 = migColorScheme;
                c9mh.A08 = zContains3;
                c9mh.A02 = c33783Fve;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0d(c9mh, c2q5);
            }
            C2QD c2qd = (C2QD) obj;
            InterfaceC22329Ajq interfaceC22329Ajq4 = (InterfaceC22329Ajq) c2qd.A01;
            InterfaceC22329Ajq interfaceC22329Ajq5 = (InterfaceC22329Ajq) c2qd.A00;
            C18P.A1I(interfaceC22329Ajq4, interfaceC22329Ajq5);
            zA00 = AbstractC202579jE.A00(interfaceC22329Ajq4, interfaceC22329Ajq5);
        }
        return Boolean.valueOf(zA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0c(C44101wk c44101wk) {
        String str;
        int i = this.A00;
        C33784Fvf c33784Fvf = this.A05;
        AbstractC93754aD.A1K(c44101wk, c33784Fvf);
        SelectMessagesFragment selectMessagesFragment = c33784Fvf.A00.A00;
        F0h f0h = selectMessagesFragment.A03;
        if (f0h == null) {
            str = "presenter";
        } else {
            FbUserSession fbUserSession = selectMessagesFragment.A00;
            if (fbUserSession != null) {
                InterfaceC76673fl interfaceC76673fl = f0h.A00.A00.A00;
                Integer num = C1C7.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 66539);
                C209109wp c209109wp = f0h.A03;
                if (c209109wp != null) {
                    C4GG c4ggA0e = C18N.A0e(c209109wp.A01.A01);
                    while (c4ggA0e.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(c4ggA0e);
                        if (messageA0h.A04() == C2A9.A0N && !((C181278g2) c29931Lm.get()).A00(messageA0h)) {
                            break;
                        }
                    }
                    if (((EDI) f0h).A00 != null) {
                        Fragment fragment = (Fragment) f0h.A04();
                        GUS gusA00 = GUS.A00(fragment, 42);
                        C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(fragment, 100133);
                        Context contextRequireContext = fragment.requireContext();
                        MigColorScheme migColorScheme = c34203GCg.A03;
                        C24750yX.A0I(contextRequireContext, migColorScheme);
                        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                        c23061AwO.A0K(false);
                        c23061AwO.A0M(2132032783);
                        c23061AwO.A05(2132032782);
                        c23061AwO.A09(gusA00);
                        c23061AwO.A03();
                    }
                } else if (((EDI) f0h).A00 != null) {
                }
                if (i >= 0) {
                    AbstractC90174Ip.A0I(c44101wk, i);
                    return;
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        C209109wp c209109wp = this.A03;
        AbstractC93764aE.A13(c44101wk, fbUserSession, c209109wp);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(c209109wp.A00(C41681s6.A00(c44101wk), fbUserSession));
        c2q1A00.A04(AbstractC90174Ip.A08(c44101wk, C32111EzB.class, "SelectMessagesMessageListSection"));
        c2q1A00.A03(AbstractC90174Ip.A09(c44101wk, C32111EzB.class, "SelectMessagesMessageListSection"));
        c2q1A00.A05(AbstractC90174Ip.A07(c44101wk, C32111EzB.class, "SelectMessagesMessageListSection"));
        c45131yYA0W.A00(c2q1A00);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32111EzB c32111EzB = (C32111EzB) abstractC874845h;
                C33783Fve c33783Fve = this.A04;
                C33783Fve c33783Fve2 = c32111EzB.A04;
                if (c33783Fve != null) {
                    if (c33783Fve.equals(c33783Fve2)) {
                    }
                } else if (c33783Fve2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A09;
                MigColorScheme migColorScheme2 = c32111EzB.A09;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C33784Fvf c33784Fvf = this.A05;
                C33784Fvf c33784Fvf2 = c32111EzB.A05;
                if (c33784Fvf != null) {
                    if (!c33784Fvf.equals(c33784Fvf2)) {
                        return false;
                    }
                } else if (c33784Fvf2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c32111EzB.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c32111EzB.A00) {
                    C6T9 c6t9 = this.A07;
                    C6T9 c6t92 = c32111EzB.A07;
                    if (c6t9 != null) {
                        if (!c6t9.equals(c6t92)) {
                            return false;
                        }
                    } else if (c6t92 != null) {
                        return false;
                    }
                    C181628gl c181628gl = this.A08;
                    C181628gl c181628gl2 = c32111EzB.A08;
                    if (c181628gl != null) {
                        if (!c181628gl.equals(c181628gl2)) {
                            return false;
                        }
                    } else if (c181628gl2 != null) {
                        return false;
                    }
                    InterfaceC22325Ajm interfaceC22325Ajm = this.A06;
                    InterfaceC22325Ajm interfaceC22325Ajm2 = c32111EzB.A06;
                    if (interfaceC22325Ajm != null) {
                        if (!interfaceC22325Ajm.equals(interfaceC22325Ajm2)) {
                            return false;
                        }
                    } else if (interfaceC22325Ajm2 != null) {
                        return false;
                    }
                    C209109wp c209109wp = this.A03;
                    C209109wp c209109wp2 = c32111EzB.A03;
                    if (c209109wp != null) {
                        if (!c209109wp.equals(c209109wp2)) {
                            return false;
                        }
                    } else if (c209109wp2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A0A;
                    ImmutableList immutableList2 = c32111EzB.A0A;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    InterfaceC187048r6 interfaceC187048r6 = this.A02;
                    InterfaceC187048r6 interfaceC187048r62 = c32111EzB.A02;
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
