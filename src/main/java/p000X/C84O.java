package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.facebook.xapp.messaging.xma.event.OnXmaLoadingRendered;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.84O */
/* loaded from: classes5.dex */
public final class C84O implements InterfaceC22152Agc {
    public final C188138tl A00;
    public final MigColorScheme A01;
    public final InterfaceC875945w A02;
    public final InterfaceC22051Aen A03;
    public final InterfaceC22278Aiy A04;
    public final InterfaceC22290AjA A05;
    public final InterfaceC21912AcW A06;
    public final InterfaceC22078AfE A07;
    public final InterfaceC21913AcX A08;
    public final AnonymousClass277 A09;
    public final Float A0A;
    public final Function1 A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final C83N A0E;
    public final InterfaceC21903AcN A0F;
    public final AbstractC187958sr A0G;
    public final InterfaceC147926v3 A0H;
    public final Integer A0I;
    public final Integer A0J;
    public final boolean A0K;
    public final boolean A0L;

    public C84O(C188138tl c188138tl, MigColorScheme migColorScheme, C83N c83n, InterfaceC875945w interfaceC875945w, InterfaceC22051Aen interfaceC22051Aen, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, AbstractC187958sr abstractC187958sr, InterfaceC21912AcW interfaceC21912AcW, InterfaceC22078AfE interfaceC22078AfE, InterfaceC21913AcX interfaceC21913AcX, InterfaceC147926v3 interfaceC147926v3, AnonymousClass277 anonymousClass277, Float f, Integer num, Integer num2, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(interfaceC22290AjA, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(interfaceC21913AcX, 3);
        C24750yX.A0G(interfaceC22078AfE, 4);
        C24750yX.A0G(interfaceC875945w, 5);
        C24750yX.A0G(interfaceC147926v3, 6);
        C24750yX.A0G(interfaceC22278Aiy, 7);
        this.A05 = interfaceC22290AjA;
        this.A01 = migColorScheme;
        this.A08 = interfaceC21913AcX;
        this.A07 = interfaceC22078AfE;
        this.A02 = interfaceC875945w;
        this.A0H = interfaceC147926v3;
        this.A04 = interfaceC22278Aiy;
        this.A0G = abstractC187958sr;
        this.A0L = z;
        this.A06 = interfaceC21912AcW;
        this.A0D = z2;
        this.A03 = interfaceC22051Aen;
        this.A09 = anonymousClass277;
        this.A0C = z3;
        this.A0K = z4;
        this.A0J = num;
        this.A0I = num2;
        this.A0A = f;
        this.A00 = c188138tl;
        this.A0E = c83n;
        this.A0F = AnonymousClass709.A0q;
        this.A0B = AbstractC144746pK.A01;
    }

    private final CharSequence A00(C6BA c6ba, Capabilities capabilities, C113955Wf c113955Wf) {
        AbstractC187088rA abstractC187088rAA01;
        CharSequence charSequenceA18;
        AbstractC187958sr abstractC187958sr = this.A0G;
        if (abstractC187958sr == null || (abstractC187088rAA01 = abstractC187958sr.A01(capabilities, c113955Wf)) == null) {
            abstractC187088rAA01 = c113955Wf;
        }
        C130956Dz c130956Dz = (C130956Dz) abstractC187088rAA01.B09(C130946Dy.A00);
        if (c130956Dz == null || (charSequenceA18 = c130956Dz.A00) == null) {
            charSequenceA18 = AbstractC165607oQ.A18(c6ba, c113955Wf.A0C);
        }
        return charSequenceA18;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A0F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0423  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C186418px c186418px;
        C1GB c1gbMakeShallowCopy;
        boolean z;
        InterfaceC22290AjA interfaceC22290AjA;
        C1H4 c9ns;
        C1GB c1gbMakeShallowCopy2;
        boolean z2;
        C26T c26t;
        boolean z3;
        C1GB c1gbA00;
        String str;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        final C113955Wf c113955Wf = (C113955Wf) c131016Ek.A00;
        C186228pe c186228pe = (C186228pe) c113955Wf.B09(C69H.A00);
        Integer numValueOf = c186228pe != null ? Integer.valueOf(c186228pe.A00) : null;
        C186228pe c186228pe2 = (C186228pe) c113955Wf.B09(C6RO.A00);
        Integer numValueOf2 = c186228pe2 != null ? Integer.valueOf(c186228pe2.A00) : null;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C139876gd c139876gd = (C139876gd) c113955Wf.B09(AnonymousClass690.A00);
        Integer num = c139876gd != null ? c139876gd.A02 : null;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (num == C0RG.A01) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36321082428638470L) && mobileConfigUnsafeContext.Ac4(36321082428704007L)) {
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082429490445L)) {
                    this.A02.Cjl(new OnXmaLoadingRendered(c113955Wf));
                    final MigColorScheme migColorScheme = this.A01;
                    return new C1H4(fbUserSessionA06, migColorScheme) { // from class: X.8w0
                        public final FbUserSession A00;
                        public final MigColorScheme A01;

                        {
                            C24750yX.A0G(fbUserSessionA06, 1);
                            this.A00 = fbUserSessionA06;
                            this.A01 = migColorScheme;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a) {
                            boolean zA1b = AbstractC93734aB.A1b(c479229a);
                            MigColorScheme migColorScheme2 = this.A01;
                            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme2.Az7())));
                            long jA05 = C18O.A05(EnumC45451zD.A04);
                            C29X c29xA0L = AbstractC165637oT.A0L(c29xA0d, AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A05));
                            C41681s6 c41681s6 = c479229a.A06;
                            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                            C29X c29xA00 = C61682qx.A00(null, C0RG.A05, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07));
                            C41681s6 c41681s62 = c2h4A0V.A00;
                            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                            C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V2.A00, zA1b ? 1 : 0);
                            c1071951tA05.A0p(12.0f);
                            c1071951tA05.A0a(12.0f);
                            c1071951tA05.A2P(migColorScheme2.BCT());
                            c1071951tA05.A0D();
                            AbstractC165627oS.A1H(c1071951tA05.A01, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
                            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme2, zA1b ? 1 : 0);
                            AbstractC165627oS.A1O(c2heA0n, "facebook.com");
                            AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
                            return C2H5.A0W(c41681s6, c2h4A0V, c29xA0L);
                        }
                    };
                }
                C79553mp c79553mp = (C79553mp) AbstractC29061Hl.A06(fbUserSessionA06, 68591);
                this.A02.Cjl(new OnTypingIndicatorRendered(c113955Wf, null));
                C187068r8 c187068r8A06 = HUJ.A06(c44101wk);
                MigColorScheme migColorScheme2 = this.A01;
                c187068r8A06.A15(migColorScheme2.Az7());
                c187068r8A06.A1r(AnonymousClass277.HORIZONTAL);
                c187068r8A06.A1O(C01882._name_removed__res_0x7f190004);
                C187068r8.A06(c187068r8A06, c79553mp, migColorScheme2.BCT());
                c187068r8A06.A2L(c44101wk.A0P(2132035613));
                return c187068r8A06.A2N();
            }
        }
        this.A02.Cjl(new OnXmaRendered(c113955Wf));
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c44101wk);
        C186328po c186328po = c113955Wf.A02;
        if (c186328po == null) {
            c186418px = null;
        } else {
            CharSequence charSequence = (CharSequence) c186328po.A01;
            Object obj = c186328po.A02;
            c186418px = new C186418px(charSequence, (Integer) c186328po.A00, obj != null ? obj.toString() : null);
        }
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A05 = c186418px;
        InterfaceC21912AcW interfaceC21912AcW = this.A06;
        if (interfaceC21912AcW != null) {
            C7qE c7qE = (C7qE) interfaceC21912AcW;
            AnonymousClass832 anonymousClass832 = (AnonymousClass832) AbstractC272018e.A07(context, 66326);
            C82M c82m = (C82M) c113955Wf.B09(C1297168w.A00);
            if (c82m == null || (str = c82m.A00) == null) {
                c1gbMakeShallowCopy = null;
            } else {
                ITZ itzA00 = AbstractC40436JEf.A00(AnonymousClass832.A00(Long.valueOf(AbstractC08010Dg.A01.A08()), str), fbUserSessionA06, c44101wk, null, (C203449kp) anonymousClass832.A01.get(), c7qE.A00.AWt(), ((MigColorScheme) anonymousClass832.A02.get()).BPB());
                if (itzA00 != null) {
                    c1gbMakeShallowCopy = itzA00.makeShallowCopy();
                }
            }
        }
        anonymousClass835.A06 = c1gbMakeShallowCopy;
        MigColorScheme migColorScheme3 = this.A01;
        anonymousClass837A05.A2R(migColorScheme3);
        anonymousClass835.A0R = numValueOf2;
        anonymousClass835.A0P = c113955Wf.A0E;
        anonymousClass835.A0D = C29V.A09;
        Integer num2 = c113955Wf.A08;
        anonymousClass835.A04 = (num2 == null && (num2 = this.A0J) == null) ? 3 : num2.intValue();
        Integer num3 = c113955Wf.A09;
        if (num3 != null) {
            z = num3.intValue() == 4;
        }
        anonymousClass835.A0E = z ? C29T.A02 : C29T.A03;
        anonymousClass835.A0O = c113955Wf.A0D;
        anonymousClass835.A0C = C29V.A0B;
        Integer num4 = c113955Wf.A07;
        anonymousClass835.A03 = (num4 == null && (num4 = this.A0I) == null) ? 3 : num4.intValue();
        C169717wQ c169717wQ = (C169717wQ) c113955Wf.B09(C130186Ar.A00);
        anonymousClass835.A0X = c169717wQ == null ? false : c169717wQ.A00;
        anonymousClass835.A0L = c113955Wf.A0B;
        anonymousClass835.A00 = c113955Wf.A00;
        Uri uri = c113955Wf.A01;
        anonymousClass835.A0S = uri != null ? uri.toString() : null;
        Capabilities capabilities = c131016Ek.A01.A00;
        if (c113955Wf.A0C.length() == 0) {
            c1gbMakeShallowCopy2 = null;
        } else {
            InterfaceC22051Aen interfaceC22051Aen = this.A03;
            if (interfaceC22051Aen == null && this.A09 == null) {
                C189688wc c189688wc = new C189688wc(c44101wk, new C189638wX());
                C189638wX c189638wX = c189688wc.A01;
                c189638wX.A01 = fbUserSessionA06;
                BitSet bitSet = c189688wc.A02;
                bitSet.set(1);
                c189638wX.A03 = migColorScheme3;
                bitSet.set(0);
                c189638wX.A06 = A00(c6ba, capabilities, c113955Wf);
                bitSet.set(2);
                interfaceC22290AjA = this.A05;
                c189638wX.A00 = interfaceC22290AjA.BIY(context, c113955Wf);
                bitSet.set(3);
                c189638wX.A05 = c113955Wf;
                c189638wX.A02 = this.A00;
                c189688wc.A1t(AnonymousClass277.VERTICAL, EnumC45451zD.A05.A00());
                c189688wc.A1t(AnonymousClass277.HORIZONTAL, EnumC45451zD.A04.A00());
                c189638wX.A04 = C190348xo.A00;
                AbstractC88894Cm.A02(bitSet, c189688wc.A03);
                c9ns = c189638wX;
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c189688wc.A0D();
                    c9ns = c189638wX;
                }
            } else {
                CharSequence charSequenceA00 = A00(c6ba, capabilities, c113955Wf);
                interfaceC22290AjA = this.A05;
                c9ns = new C9NS(this.A09, charSequenceA00, interfaceC22051Aen != null ? Integer.valueOf(interfaceC22051Aen.AzN(c113955Wf)) : null, interfaceC22290AjA.BIY(context, c113955Wf), this.A0C);
            }
            C1H4 c169377vq = c9ns;
            if (!this.A0D) {
                c169377vq = new C169377vq(fbUserSessionA06, c9ns, c44101wk, this.A04, (String) this.A0B.invoke(c113955Wf), interfaceC22290AjA.AzO(context, c113955Wf), interfaceC22290AjA.AzL(context, c113955Wf), 255);
            }
            c1gbMakeShallowCopy2 = c169377vq.makeShallowCopy();
        }
        anonymousClass835.A0B = c1gbMakeShallowCopy2;
        C139816gW c139816gW = c113955Wf.A05;
        C1732186w c1732186wA2N = null;
        C6SD c6sd = c139816gW != null ? c139816gW.A01 : null;
        C6SD c6sd2 = C6SD.A05;
        if (c6sd == c6sd2) {
            z2 = c113955Wf.A06 != null;
        }
        MigColorScheme migColorScheme4 = (MigColorScheme) AbstractC272018e.A07(context, 66204);
        if (c139816gW != null) {
            C1732286x c1732286xA05 = C1732186w.A05(c44101wk);
            c1732286xA05.A2P(fbUserSessionA06);
            if (!z2) {
                migColorScheme4 = migColorScheme3;
            }
            c1732286xA05.A2Q(migColorScheme4);
            c1732286xA05.A2R(c139816gW.A04);
            String str2 = c139816gW.A03;
            C1732186w c1732186w = c1732286xA05.A01;
            c1732186w.A06 = str2;
            C186288pk c186288pk = (C186288pk) c113955Wf.B09(C189588wS.A00);
            c1732186w.A03 = c186288pk == null ? EnumC188648up.A02 : (EnumC188648up) c186288pk.A00;
            Uri uri2 = c139816gW.A00;
            c1732286xA05.A2S(uri2 != null ? uri2.toString() : null);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            c1732286xA05.A1s(anonymousClass277, enumC45451zD.A00());
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
            Float f = this.A0A;
            c1732286xA05.A1s(anonymousClass2772, f != null ? f.floatValue() : enumC45451zD.A00());
            c1732286xA05.A1t(AnonymousClass277.HORIZONTAL, enumC45451zD.A00());
            c1732186w.A00 = AbstractC139906gg.A01(c139816gW.A02);
            c1732186w.A08 = z2;
            c1732186wA2N = c1732286xA05.A2N();
        }
        anonymousClass837A05.A2P(c1732186wA2N);
        InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
        if (interfaceC22064Af0 == null || (c1gbA00 = C2YR.A00(c44101wk, (C2YN) ((C166177pb) this.A08).A04.getValue(), interfaceC22064Af0, c113955Wf)) == null) {
            c26t = null;
        } else {
            C26u c26uA01 = C26D.A01(c44101wk, null, 0);
            c26uA01.A2P(c1gbA00);
            c26uA01.A15(migColorScheme3.Az7());
            c26uA01.A0Y(1.0f);
            c26t = c26uA01.A00;
        }
        anonymousClass837A05.A2Q(c26t);
        anonymousClass835.A0H = c113955Wf.A04 == C6FS.A1W ? null : new AnonymousClass834(null, C6GG.A02, null, new InterfaceC22008Ae5() { // from class: X.84T
            @Override // p000X.InterfaceC22008Ae5
            public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
                C24750yX.A0G(view, 1);
                C84O c84o = this;
                C113955Wf c113955Wf2 = c113955Wf;
                InterfaceC1519178w interfaceC1519178w = c113955Wf2.A04;
                if (!c84o.A07.Buz(view, interfaceC1519178w, c113955Wf2)) {
                    C18960nH.A0G("StandardXmaRenderer", AbstractC165647oU.A0a(interfaceC1519178w));
                }
                OnXmaCtaClicked.A00(interfaceC1519178w, c84o.A02, c113955Wf2, null);
            }
        }, null, null, null, true);
        List list2 = c113955Wf.A0G;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list2, 10));
        int i2 = 0;
        for (Object obj2 : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            final C186418px c186418px2 = (C186418px) obj2;
            final Integer numValueOf3 = Integer.valueOf(i2);
            arrayList.add(new AnonymousClass834(null, C6GG.A02, null, new InterfaceC22008Ae5() { // from class: X.86n
                @Override // p000X.InterfaceC22008Ae5
                public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
                    C24750yX.A0G(view, 1);
                    C84O c84o = this;
                    C113955Wf c113955Wf2 = c113955Wf;
                    InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c186418px2.A00;
                    Integer num5 = numValueOf3;
                    if (!c84o.A07.Buz(view, interfaceC1519178w, c113955Wf2)) {
                        C18960nH.A0G("StandardXmaRenderer", AbstractC165647oU.A0a(interfaceC1519178w));
                    }
                    OnXmaCtaClicked.A00(interfaceC1519178w, c84o.A02, c113955Wf2, num5);
                }
            }, c186418px2.A02, null, null, true));
            i2 = i3;
        }
        anonymousClass835.A0V = arrayList;
        anonymousClass835.A0Y = true;
        anonymousClass835.A0W = this.A0H.AyY(fbUserSessionA06, c113955Wf, new C83B(AnonymousClass839.A00(context, uri)), 0);
        anonymousClass835.A0a = this.A0L;
        anonymousClass835.A0b = z;
        if (c139816gW != null) {
            z3 = c139816gW.A01 == c6sd2;
        }
        anonymousClass835.A0c = z3;
        anonymousClass835.A0d = (c139816gW != null ? c139816gW.A01 : null) == C6SD.A03;
        anonymousClass835.A0Z = this.A0K;
        anonymousClass835.A0J = this.A0E;
        if (numValueOf != null) {
            anonymousClass837A05.A1J(numValueOf.intValue());
        }
        return anonymousClass837A05.A2N();
    }
}
