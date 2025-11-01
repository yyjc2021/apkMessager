package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PJ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22305AjS A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21979Adc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadViewColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187018r0 A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C9PJ() {
        super("NativeTemplateAttachmentComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object[] objArr = c89744Gn.A03;
            HT4 ht4 = (HT4) objArr[0];
            boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
            C9PJ c9pj = (C9PJ) c4aq;
            FbUserSession fbUserSession = c9pj.A00;
            Message message = c9pj.A02;
            AbstractC93764aE.A0j(1, fbUserSession, message, ht4);
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 163903);
            if (zA1b) {
                ((GBX) c29931LmA0L.get()).A01(message);
            } else {
                String strA0t = ht4.A0t(1997908585);
                if (strA0t != null) {
                    if ((EnumHelper.A00(strA0t, C6GL.A1K) == C6GL.A11 ? 1 : 0) > ht4.getIntValue(351608024)) {
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        I8U i8u;
        C1GB c1gbA2N;
        C9QE c9qe = (C9QE) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        Message message = this.A02;
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        InterfaceC21979Adc interfaceC21979Adc = this.A03;
        ThreadViewColorScheme threadViewColorScheme = this.A04;
        boolean z = this.A06;
        AFJ afj = c9qe.A00;
        int iA04 = AbstractC93754aD.A04(fbUserSession, message, 1);
        C24750yX.A0G(interfaceC22305AjS, 3);
        C24750yX.A0G(interfaceC21979Adc, 4);
        C24750yX.A0G(threadViewColorScheme, 5);
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66205);
        C58462jc c58462jcA00 = AbstractC202759jX.A00(interfaceC22305AjS);
        if (c58462jcA00 == null || (i8u = (I8U) c58462jcA00.A0L(-801074910, I8U.class, -1682063580)) == null || i8u.B1Z().isEmpty()) {
            i8u = null;
        }
        boolean z2 = false;
        if (i8u != null) {
            ImmutableList immutableListB1Z = i8u.B1Z();
            C24750yX.A0C(immutableListB1Z);
            if (!immutableListB1Z.isEmpty()) {
                C4GG c4ggA0e = C18N.A0e(immutableListB1Z);
                while (true) {
                    if (!c4ggA0e.hasNext()) {
                        z2 = true;
                        break;
                    }
                    String strA0t = ((HT4) ((L0X) c4ggA0e.next())).A0t(-318902206);
                    if (strA0t == null || strA0t.length() == 0) {
                        break;
                    }
                }
            }
        }
        if (z2) {
            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
            if (i8u == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c38393IJqA05.A29(i8u.A0t(-538310583));
            c38393IJqA05.A2P(i8u);
            C38677IUs c38677IUs = c38393IJqA05.A01;
            c38677IUs.A01 = afj;
            c38677IUs.A06 = true;
            c38677IUs.A07 = true;
            c38677IUs.A05 = true;
            if (c58462jcA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c38393IJqA05.A1l(c41681s6.A0G(C9PJ.class, "NativeTemplateAttachmentComponent", new Object[]{c58462jcA00, false}, 1803022739));
            if (!z) {
                c38393IJqA05.A15(migColorSchemeA0Z.Az7());
            }
            c1gbA2N = c38393IJqA05.A2N();
        } else {
            C195219Iu c195219IuA05 = C9QA.A05(c41681s6);
            C9QA c9qa = c195219IuA05.A01;
            c9qa.A00 = fbUserSession;
            BitSet bitSet = c195219IuA05.A02;
            bitSet.set(iA04);
            c9qa.A02 = message;
            bitSet.set(3);
            c9qa.A01 = interfaceC22305AjS;
            bitSet.set(5);
            c9qa.A05 = false;
            bitSet.set(4);
            c9qa.A03 = interfaceC21979Adc;
            bitSet.set(0);
            if (c58462jcA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c195219IuA05.A1l(c41681s6.A0G(C9PJ.class, "NativeTemplateAttachmentComponent", new Object[]{c58462jcA00, true}, 1803022739));
            c195219IuA05.A01.A04 = threadViewColorScheme;
            BitSet bitSet2 = c195219IuA05.A02;
            bitSet2.set(1);
            AbstractC165617oR.A1K(c195219IuA05, bitSet2, c195219IuA05.A03);
            c1gbA2N = c195219IuA05.A01;
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QE();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        FbUserSession fbUserSession = this.A00;
        Message message = this.A02;
        InterfaceC187018r0 interfaceC187018r0 = this.A05;
        ThreadViewColorScheme threadViewColorScheme = this.A04;
        AbstractC93764aE.A0k(2, fbUserSession, message, interfaceC187018r0);
        C24750yX.A0G(threadViewColorScheme, 5);
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        GBX gbx = (GBX) C1C7.A05(fbUserSession, 163903);
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        C24750yX.A0C(migColorScheme);
        C24750yX.A0G(gbx, 1);
        C199909ch c199909ch = new C199909ch();
        c199909ch.A01 = gbx;
        c199909ch.A00 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(c30851Pw, 1);
        AFJ afj = new AFJ();
        afj.A00 = c30851Pw;
        afj.A01 = message;
        afj.A03 = interfaceC187018r0;
        afj.A04 = migColorScheme;
        afj.A02 = c199909ch;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C9QE) abstractC64162vT).A00 = afj;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, this.A00, Boolean.valueOf(this.A06), this.A02, this.A01, this.A05};
    }
}
