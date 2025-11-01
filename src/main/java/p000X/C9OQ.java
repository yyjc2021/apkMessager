package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import java.util.List;

/* renamed from: X.9OQ */
/* loaded from: classes5.dex */
public final class C9OQ extends C1H4 {
    public final C44101wk A00;
    public final MigColorScheme A01;
    public final C2YN A02;
    public final C113955Wf A03;
    public final InterfaceC22193AhM A04;
    public final Float A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;
    public final C9IL A09;
    public final Capabilities A0A;
    public final InterfaceC875945w A0B;
    public final InterfaceC22078AfE A0C;

    public C9OQ(C9IL c9il, C44101wk c44101wk, MigColorScheme migColorScheme, Capabilities capabilities, InterfaceC875945w interfaceC875945w, C2YN c2yn, C113955Wf c113955Wf, InterfaceC22078AfE interfaceC22078AfE, InterfaceC22193AhM interfaceC22193AhM, Float f, List list, boolean z, boolean z2) {
        C18O.A1M(c44101wk, 1, c113955Wf);
        AbstractC93764aE.A14(interfaceC22078AfE, interfaceC875945w, list);
        AbstractC165637oT.A1O(c2yn, capabilities);
        this.A00 = c44101wk;
        this.A01 = migColorScheme;
        this.A04 = interfaceC22193AhM;
        this.A03 = c113955Wf;
        this.A0C = interfaceC22078AfE;
        this.A0B = interfaceC875945w;
        this.A06 = list;
        this.A02 = c2yn;
        this.A0A = capabilities;
        this.A09 = c9il;
        this.A07 = z;
        this.A05 = f;
        this.A08 = z2;
    }

    public static final void A05(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf, C9OQ c9oq, Integer num) {
        if (!c9oq.A0C.Buz(view, interfaceC1519178w, c113955Wf)) {
            C18960nH.A0E("VStackXmaComponent", AbstractC165647oU.A0a(interfaceC1519178w));
        }
        OnXmaCtaClicked.A00(interfaceC1519178w, c9oq.A0B, c113955Wf, num);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271;
        C22766ArI c22766ArIA2N;
        C22571Anq c22571Anq;
        C186418px c186418px;
        C36550HYd c36550HYd;
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c479229a.A06.A0C);
        C113955Wf c113955Wf = this.A03;
        AnonymousClass834 anonymousClass834A00 = c113955Wf.A04 == C6FS.A1W ? null : AnonymousClass833.A00(new C21258AEn(4, fbUserSessionA0G, c113955Wf, this));
        C167377sO c167377sO = (C167377sO) C2J4.A00(c479229a, new C187658sI(c479229a, 23), new Object[0]);
        C44101wk c44101wk = this.A00;
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        c26uA01.A0K();
        InterfaceC22193AhM interfaceC22193AhM = this.A04;
        c26uA01.A1Q(AbstractC50172Iv.A04(0.0f, interfaceC22193AhM.BPQ(), interfaceC22193AhM.BPR(), interfaceC22193AhM.BPP()));
        if (anonymousClass834A00 != null && anonymousClass834A00.A07) {
            AbstractC165617oR.A1L(c26uA01, C187128rE.A00(this, fbUserSessionA0G, 42));
        }
        boolean z = this.A07;
        if (!z) {
            c26uA01.A0p(270.0f);
        }
        C9IL c9il = this.A09;
        if (c9il == null || (c36550HYd = (C36550HYd) c9il.A01) == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A01.A0T();
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            AbstractC165617oR.A1D(anonymousClass273A01, enumC45451zD);
            AbstractC165617oR.A1B(anonymousClass273A01, EnumC45451zD.A07);
            anonymousClass273A01.A2V();
            C26u c26uA012 = C26D.A01(c44101wk, null, 0);
            String str = c36550HYd.A03;
            C2HE c2heA05 = C2H9.A05(c44101wk, 0);
            c2heA05.A2q(str);
            c2heA05.A2L(str);
            MigColorScheme migColorScheme = this.A01;
            c2heA05.A2p(migColorScheme);
            c2heA05.A2d();
            c2heA05.A2U();
            AbstractC93744aC.A1D(c2heA05, enumC45451zD);
            c2heA05.A2Q();
            AbstractC165607oQ.A1L(c26uA012, c2heA05);
            String str2 = c36550HYd.A02;
            if (str2 == null) {
                c2h9A2N = null;
            } else {
                C2HE c2heA052 = C2H9.A05(c44101wk, 0);
                c2heA052.A2q(str2);
                c2heA052.A2L(str2);
                c2heA052.A2p(migColorScheme);
                c2heA052.A2W();
                c2heA052.A2V();
                c2heA052.A2Q();
                AbstractC93744aC.A1D(c2heA052, enumC45451zD);
                c2h9A2N = c2heA052.A2N();
            }
            anonymousClass273A01.A2P(AbstractC165607oQ.A0X(c26uA012, c2h9A2N));
            anonymousClass271 = anonymousClass273A01.A00;
        }
        c26uA01.A2P(anonymousClass271);
        Capabilities capabilities = this.A0A;
        List list = this.A06;
        int size = list.size() - 1;
        int i = 0;
        C26u c26uA013 = C26D.A01(c44101wk, null, 0);
        c26uA013.A0T();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        AbstractC165617oR.A1F(c26uA013, enumC45451zD2);
        int i2 = 0;
        for (Object obj : list) {
            i++;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C186318pn c186318pn = (C186318pn) obj;
            C188138tl c188138tl = new C188138tl(capabilities, c113955Wf, null, 88, AbstractC93754aD.A1U(i2, size), false, z);
            C2YN c2yn = this.A02;
            Object obj2 = c186318pn.A01;
            C1GB c1gbA00 = C2YR.A00(c44101wk, c2yn, obj2, c188138tl);
            if (c1gbA00 != null) {
                C26u c26uA014 = C26D.A01(c44101wk, null, 0);
                c26uA014.A27(AbstractC10760Rg.A0V("custom_template_item_", i2));
                c26uA014.A0K();
                c26uA014.A2P(c1gbA00);
                Object obj3 = c186318pn.A00;
                if (obj3 != null) {
                    AbstractC165617oR.A1L(c26uA014, new C22565Ank(i2, 8, obj3, this, fbUserSessionA0G, c113955Wf));
                    AbstractC165607oQ.A1M(c26uA014);
                }
                Float f = this.A05;
                if (f != null) {
                    c26uA014.A0c(f.floatValue());
                    c26uA014.A2F(true);
                }
                C26T c26t = c26uA014.A00;
                c26uA013.A2P(this.A08 ? new C169417vu(c26t, null, c167377sO.A00(15)) : c26t);
            } else {
                C18960nH.A0G("VStackXmaComponent", AnonymousClass001.A0Z(obj2, "No content rendered for ", AnonymousClass001.A0k()));
            }
            i2 = i;
        }
        c26uA01.A2P(c26uA013.A00);
        if (c9il == null || (c22571Anq = (C22571Anq) c9il.A00) == null || (c186418px = (C186418px) c22571Anq.A00) == null) {
            c22766ArIA2N = null;
        } else {
            AnonymousClass834 anonymousClass834A01 = AnonymousClass833.A01(new C21260AEp(3, c113955Wf, c186418px, this, fbUserSessionA0G), c186418px.A02);
            C22765ArH c22765ArHA05 = C22766ArI.A05(c44101wk);
            EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
            AbstractC165617oR.A1H(c22765ArHA05, enumC45451zD3);
            AbstractC93744aC.A1E(c22765ArHA05, enumC45451zD2);
            AbstractC165617oR.A1G(c22765ArHA05, enumC45451zD3);
            c22765ArHA05.A2R(this.A01);
            c22765ArHA05.A2T(String.valueOf(anonymousClass834A01.A05));
            AbstractC165617oR.A1L(c22765ArHA05, new C22428AlS(34, fbUserSessionA0G, c113955Wf, c186418px, this));
            c22765ArHA05.A2M(anonymousClass834A01.A07);
            c22765ArHA05.A0K();
            c22766ArIA2N = c22765ArHA05.A2N();
        }
        c26uA01.A2P(c22766ArIA2N);
        AbstractC165607oQ.A1M(c26uA01);
        C26T c26t2 = c26uA01.A00;
        return this.A08 ? new C169417vu(c26t2, null, c167377sO.A00(15)) : c26t2;
    }
}
