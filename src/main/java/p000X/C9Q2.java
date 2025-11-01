package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q2 extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("ImageShareAttachmentComponentSpec");
    public static final C53F A03 = new C53F(AbstractC165627oS.A0Q());

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22305AjS A01;

    public C9Q2() {
        super("ImageShareAttachmentComponent");
    }

    public static final C200289du A05(InterfaceC22305AjS interfaceC22305AjS) {
        int iA05;
        int iA04;
        C119085j7 c119085j7A0x;
        String strA15;
        String strA152;
        Uri uriA04 = null;
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        if (c138736efAyI == null || (c119085j7A0x = c138736efAyI.A0y()) == null || (strA152 = AbstractC165607oQ.A15(c119085j7A0x)) == null) {
            if (interfaceC22305AjS instanceof C118265hN) {
                C138736ef c138736efAyI2 = ((C118265hN) interfaceC22305AjS).AyI();
                if (c138736efAyI != null && c138736efAyI2 != null && (c119085j7A0x = c138736efAyI2.A0x()) != null && (strA15 = AbstractC165607oQ.A15(c119085j7A0x)) != null) {
                    uriA04 = C0C4.A04(strA15);
                }
            }
            iA05 = -1;
            iA04 = -1;
            C200289du c200289du = new C200289du();
            c200289du.A02 = uriA04;
            c200289du.A01 = iA05;
            c200289du.A00 = iA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c200289du;
        }
        uriA04 = C0C4.A04(strA152);
        iA05 = AbstractC165607oQ.A05(c119085j7A0x);
        iA04 = AbstractC165607oQ.A04(c119085j7A0x);
        C200289du c200289du2 = new C200289du();
        c200289du2.A02 = uriA04;
        c200289du2.A01 = iA05;
        c200289du2.A00 = iA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c200289du2;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        String strA0o;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C9Q2 c9q2 = (C9Q2) c4aq;
            FbUserSession fbUserSession = c9q2.A00;
            Object obj2 = c9q2.A01;
            C24750yX.A0I(c41681s6, fbUserSession);
            C140926iV c140926iV = (C140926iV) C272118f.A01(100027);
            if (obj2 != null && (strA0o = ((HT4) obj2).A0o()) != null && strA0o.length() != 0) {
                try {
                    Uri uriA04 = C0C4.A04(strA0o);
                    if (uriA04 != null) {
                        c140926iV.A0M(C41681s6.A00(c41681s6), uriA04, fbUserSession, "ImageShareAttachmentComponentSpec.onClick");
                        return null;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        float f;
        float f2;
        C53C c53c;
        AnonymousClass271 anonymousClass271;
        String strA0q;
        String strA0o;
        C9QZ c9qz = (C9QZ) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        Uri uri = c9qz.A04;
        int i = c9qz.A03;
        int i2 = c9qz.A02;
        int i3 = c9qz.A01;
        int i4 = c9qz.A00;
        int iA04 = AbstractC93754aD.A04(fbUserSession, interfaceC22305AjS, 1);
        C200289du c200289duA05 = A05(interfaceC22305AjS);
        if ((!C24750yX.areEqual(c200289duA05.A02, uri) || c200289duA05.A01 != i || c200289duA05.A00 != i2) && c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC165627oS.A0W(c200289duA05, 1), "updateState:ImageShareAttachmentComponent.onUpdateDraweeControllerState");
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC165607oQ.A1N(c26uA01, c41681s6, C9Q2.class, "ImageShareAttachmentComponent");
        if (uri == null) {
            c53c = null;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2P(uri);
            c53eA06.A2T(A02);
            c53eA06.A2R(A03);
            c53eA06.A2Q(new C37947I1r(c41681s6, 5));
            if (i3 <= 0 || i4 <= 0) {
                if (i > 0 && i2 > 0) {
                    f = i;
                    f2 = i2;
                }
                c53eA06.A0D();
                c53c = c53eA06.A00;
            } else {
                f = i3;
                f2 = i4;
            }
            float f3 = f / f2;
            c53eA06.A2O(f3);
            c53eA06.A0V(f3);
            c53eA06.A0D();
            c53c = c53eA06.A00;
        }
        c26uA01.A2P(c53c);
        ImmutableList immutableListAXE = interfaceC22305AjS.AXE();
        C24750yX.A0C(immutableListAXE);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListAXE);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            if (ht4A0V != null && (strA0q = ht4A0V.A0q()) != null && strA0q.length() != 0 && (strA0o = ht4A0V.A0o()) != null && strA0o.length() != 0) {
                builder.add((Object) ht4A0V);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        if (immutableListA01.isEmpty()) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
            anonymousClass273A01.A15(-1);
            C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
            while (c4ggA0e2.hasNext()) {
                C184738mV c184738mV = (C184738mV) c4ggA0e2.next();
                C24750yX.A0F(c184738mV);
                C24750yX.A0G(c184738mV, iA04);
                C9K4 c9k4 = new C9K4();
                c9k4.A00 = fbUserSession;
                c9k4.A01 = c184738mV;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A01.A2P(c9k4);
            }
            anonymousClass271 = anonymousClass273A01.A00;
        }
        return AbstractC165607oQ.A0X(c26uA01, anonymousClass271);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QZ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QZ c9qz = (C9QZ) abstractC64162vT;
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        C24750yX.A0G(interfaceC22305AjS, 1);
        C200289du c200289duA05 = A05(interfaceC22305AjS);
        C24750yX.A0G(c200289duA05, 0);
        Uri uri = c200289duA05.A02;
        Integer numValueOf = Integer.valueOf(c200289duA05.A01);
        Integer numValueOf2 = Integer.valueOf(c200289duA05.A00);
        c9qz.A04 = uri;
        c9qz.A03 = numValueOf.intValue();
        c9qz.A02 = numValueOf2.intValue();
        c9qz.A01 = 0;
        c9qz.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
