package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188048ta implements InterfaceC22152Agc {
    public final MigColorScheme A00;
    public final InterfaceC875945w A01;
    public final InterfaceC22278Aiy A02;
    public final InterfaceC22290AjA A03;
    public final AbstractC187958sr A04;
    public final InterfaceC22078AfE A05;
    public final Function1 A06;
    public final InterfaceC21903AcN A07;
    public final InterfaceC22133AgJ A08;
    public final C2YN A09;
    public final C168067tc A0A;

    public C188048ta(MigColorScheme migColorScheme, InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC875945w interfaceC875945w, C2YN c2yn, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, AbstractC187958sr abstractC187958sr, InterfaceC22078AfE interfaceC22078AfE) {
        C18Q.A0J(1, interfaceC22290AjA, migColorScheme, interfaceC22078AfE, interfaceC875945w);
        AbstractC93754aD.A1M(c2yn, interfaceC22278Aiy);
        C24750yX.A0G(interfaceC22133AgJ, 8);
        this.A03 = interfaceC22290AjA;
        this.A00 = migColorScheme;
        this.A05 = interfaceC22078AfE;
        this.A01 = interfaceC875945w;
        this.A09 = c2yn;
        this.A02 = interfaceC22278Aiy;
        this.A04 = abstractC187958sr;
        this.A08 = interfaceC22133AgJ;
        this.A07 = AnonymousClass709.A0q;
        this.A0A = new C168067tc();
        this.A06 = AbstractC144746pK.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        List list2;
        C186318pn c186318pn;
        AbstractC187088rA abstractC187088rAA01;
        CharSequence charSequenceA18;
        C169377vq c169377vq;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        if (!this.A0A.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C113955Wf c113955Wf = (C113955Wf) c131016Ek.A00;
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
        if (c186288pk == null || (list2 = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) list2.get(0)) == null) {
            throw AnonymousClass001.A0O();
        }
        C131006Ej c131006Ej = c131016Ek.A01;
        C169437vw c169437vw = (C169437vw) c131006Ej.A01.A00(C169437vw.A01);
        Boolean boolValueOf = c169437vw != null ? Boolean.valueOf(C18O.A1Y(c169437vw.A00, false)) : null;
        Capabilities capabilities = c131006Ej.A00;
        C1GB c1gbA00 = C2YR.A00(c44101wk, this.A09, c186318pn.A01, new C188138tl(capabilities, c113955Wf, boolValueOf, 60, false, false, false));
        C186228pe c186228pe = (C186228pe) c113955Wf.B09(C69H.A00);
        Integer numValueOf = c186228pe != null ? Integer.valueOf(c186228pe.A00) : null;
        if (c1gbA00 == null) {
            return null;
        }
        OnXmaRendered.A00(this.A01, c113955Wf);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        c26uA01.A27("custom_template_item");
        String str = c113955Wf.A0C;
        if (str.length() == 0) {
            c169377vq = null;
        } else {
            C189688wc c189688wc = new C189688wc(c44101wk, new C189638wX());
            C189638wX c189638wX = c189688wc.A01;
            c189638wX.A01 = fbUserSessionA0G;
            BitSet bitSet = c189688wc.A02;
            bitSet.set(1);
            c189638wX.A03 = this.A00;
            bitSet.set(0);
            AbstractC187958sr abstractC187958sr = this.A04;
            if (abstractC187958sr == null || (abstractC187088rAA01 = abstractC187958sr.A01(capabilities, c113955Wf)) == null) {
                abstractC187088rAA01 = c113955Wf;
            }
            C130956Dz c130956DzA04 = AbstractC187088rA.A04(abstractC187088rAA01);
            if (c130956DzA04 == null || (charSequenceA18 = c130956DzA04.A00) == null) {
                charSequenceA18 = AbstractC165607oQ.A18(c6ba, str);
            }
            c189638wX.A06 = charSequenceA18;
            bitSet.set(2);
            InterfaceC22290AjA interfaceC22290AjA = this.A03;
            c189638wX.A00 = interfaceC22290AjA.BIY(context, c113955Wf);
            bitSet.set(3);
            AbstractC165617oR.A1C(c189688wc, EnumC45451zD.A05);
            AbstractC93744aC.A1D(c189688wc, EnumC45451zD.A04);
            AbstractC88894Cm.A02(bitSet, c189688wc.A03);
            C18Q.A0O(c189688wc);
            c169377vq = new C169377vq(fbUserSessionA0G, c189638wX, c44101wk, this.A02, (String) this.A06.invoke(c113955Wf), interfaceC22290AjA.AzO(context, c113955Wf), interfaceC22290AjA.AzL(context, c113955Wf), 255);
        }
        c26uA01.A2P(c169377vq);
        c26uA01.A2P(c1gbA00);
        Object obj = c186318pn.A00;
        if (obj != null) {
            AbstractC165617oR.A1L(c26uA01, new C22428AlS(31, obj, fbUserSessionA0G, c113955Wf, this));
            AbstractC165607oQ.A1M(c26uA01);
        }
        if (this.A08.BWl(c113955Wf)) {
            c26uA01.A0e(270.0f);
        }
        if (numValueOf != null) {
            c26uA01.A1J(numValueOf.intValue());
        }
        return c26uA01.A00;
    }
}
