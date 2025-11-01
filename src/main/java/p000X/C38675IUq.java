package p000X;

import android.content.Context;
import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUq */
/* loaded from: classes8.dex */
public final class C38675IUq extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44641L0b A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40861JVn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JO9 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C118825ig A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    public C38675IUq() {
        super("FBNTRecyclerComponent");
    }

    public static IJX A05(C41681s6 c41681s6) {
        C38675IUq c38675IUq = new C38675IUq();
        IJX ijx = new IJX(c38675IUq, c41681s6, 0, 0);
        ijx.A03 = new String[]{"fbUserSession", "nativeTemplateView"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ijx.A02 = bitSetA1D;
        ijx.A01 = c38675IUq;
        ijx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ijx;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0c() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(ContextChain.class, new ContextChain((ContextChain) C1GB.getTreePropFromParent(c45111yW, ContextChain.class), "i", "FBNTRecyclerComponentSpec"));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String strA0q;
        if (c89744Gn.A01 == -1048037474) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Exception exc = ((C92444Ty) obj).A01;
            IWU iwu = (IWU) AbstractC165617oR.A0K(c41681s6);
            Object obj2 = this.A02;
            FbUserSession fbUserSession = this.A01;
            C118825ig c118825igA00 = iwu.A00;
            Context context = c41681s6.A0C;
            C36705Hbs c36705Hbs = (C36705Hbs) C28231Dh.A01(context, 114764);
            if (c118825igA00 == null) {
                if (obj2 == null || (strA0q = AbstractC36436HSr.A0q((HT4) obj2)) == null) {
                    strA0q = "";
                }
                c118825igA00 = c36705Hbs.A01(fbUserSession, strA0q).A00(context);
            }
            AbstractC41934Js0.A00(c118825igA00, exc);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C118825ig c118825igA00;
        IWU iwu = (IWU) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        InterfaceC44641L0b interfaceC44641L0b = this.A02;
        AbstractC89334Eq abstractC89334Eq = this.A00;
        String str = this.A06;
        JO9 jo9 = this.A04;
        String str2 = iwu.A01;
        C118825ig c118825ig = iwu.A00;
        c41681s6.A0L(InterfaceC44095Kr0.class);
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        C38014I4h c38014I4hAbv = interfaceC44641L0b.Abv();
        if (c38014I4hAbv != null && C18N.A0K(c38014I4hAbv, 554395104, 485676659) != null) {
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            AbstractC22358AkJ.A1L(new C2SW(), AbstractC36440HSv.A0P(new C2SX(), AbstractC1287864x.A00()), c2SdA05);
            c2SdA05.A2a(true);
            AbstractC22352AkD.A1I(c41681s6);
            IXL ixl = new IXL();
            ixl.A00 = fbUserSession;
            ixl.A01 = interfaceC44641L0b;
            c2SdA05.A2W(ixl);
            return c2SdA05.A2N();
        }
        try {
            HT4 ht4 = (HT4) interfaceC44641L0b;
            String strA0t = ht4.A0t(-538310583);
            if (AbstractC54002ao.A01(str2, strA0t)) {
                c118825igA00 = c118825ig;
            } else {
                c118825igA00 = AbstractC40439JEi.A00(c118825ig, "newRecyclerView");
                C41623Jke c41623Jke = new C41623Jke();
                c41623Jke.A04 = null;
                JU1 ju1A00 = C41935Js1.A00(c41623Jke, interfaceC44641L0b, c118825igA00);
                AbstractC42003Jtb.A05(ju1A00, c118825igA00);
                if (c41681s6.A02 != null) {
                    AbstractC165617oR.A1M(c41681s6, new Object[]{c118825igA00}, Integer.MIN_VALUE);
                }
                String strA0t2 = ht4.A0t(-538310583);
                if (c41681s6.A02 != null) {
                    AbstractC165617oR.A1M(c41681s6, new Object[]{strA0t2}, Process.WAIT_RESULT_STOPPED);
                }
                if (ju1A00.A06 != null && c2dt != null) {
                    AbstractC40445JEo.A00(ju1A00, new JO7(c2dt));
                }
            }
            II9 ii9A05 = C38651ITs.A05(c41681s6);
            C38651ITs c38651ITs = ii9A05.A01;
            c38651ITs.A02 = c118825igA00;
            ii9A05.A02.set(0);
            c38651ITs.A00 = abstractC89334Eq;
            c38651ITs.A01 = jo9;
            ii9A05.A29(strA0t);
            if (str != null) {
                ii9A05.A15(Color.parseColor(AbstractC10760Rg.A0Z("#", str)));
            }
            return ii9A05.A2N();
        } catch (Exception e) {
            AbstractC41934Js0.A00(c118825ig, e);
            return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWU();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWU iwu = (IWU) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C1287464t c1287464t2 = new C1287464t();
        InterfaceC44641L0b interfaceC44641L0b = this.A02;
        C40861JVn c40861JVn = this.A03;
        C118825ig c118825igA00 = this.A05;
        FbUserSession fbUserSession = this.A01;
        c41681s6.A0L(InterfaceC44095Kr0.class);
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        Context context = c41681s6.A0C;
        C36705Hbs c36705Hbs = (C36705Hbs) C28231Dh.A01(context, 114764);
        C38014I4h c38014I4hAbv = interfaceC44641L0b.Abv();
        if (c38014I4hAbv == null || C18N.A0K(c38014I4hAbv, 554395104, 485676659) == null) {
            if (c118825igA00 == null) {
                C40266J7h c40266J7hA01 = c36705Hbs.A01(fbUserSession, AbstractC36436HSr.A0q((HT4) interfaceC44641L0b));
                c40266J7hA01.A08 = true;
                c40266J7hA01.A03 = null;
                c118825igA00 = c40266J7hA01.A00(context);
            }
            c1287464t2.A00 = c118825igA00;
            try {
                c1287464t.A00 = ((HT4) interfaceC44641L0b).A0t(-538310583);
                if (c40861JVn != null) {
                    C37777HxI c37777HxI = c40861JVn.A00;
                    ((C40905JXi) c37777HxI.A06.get()).A00(c37777HxI.A01, "VC_PARSE_START");
                }
                C118825ig c118825ig = (C118825ig) c1287464t2.A00;
                C41623Jke c41623Jke = new C41623Jke();
                c41623Jke.A04 = null;
                JU1 ju1A00 = C41935Js1.A00(c41623Jke, interfaceC44641L0b, c118825ig);
                AbstractC42003Jtb.A05(ju1A00, c118825ig);
                List listA00 = C40992JaM.A00((C118825ig) c1287464t2.A00);
                AbstractC40445JEo.A00(ju1A00, c2dt != null ? new JO7(c2dt) : null);
                if (c40861JVn != null) {
                    if (listA00.isEmpty()) {
                        c40861JVn.A00();
                    } else {
                        C37777HxI c37777HxI2 = c40861JVn.A00;
                        C0M4 c0m4 = c37777HxI2.A06;
                        ((C40905JXi) c0m4.get()).A00(c37777HxI2.A01, "VC_PARSE_END");
                        ((C40905JXi) c0m4.get()).A00(c37777HxI2.A01, "FINAL_RENDER_START");
                    }
                }
            } catch (Exception e) {
                if (c40861JVn != null) {
                    c40861JVn.A00();
                }
                AbstractC41934Js0.A00((C118825ig) c1287464t2.A00, e);
            }
        }
        iwu.A01 = (String) c1287464t.A00;
        iwu.A00 = (C118825ig) c1287464t2.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        String str = this.A06;
        JO9 jo9 = this.A04;
        FbUserSession fbUserSession = this.A01;
        C118825ig c118825ig = this.A05;
        InterfaceC44641L0b interfaceC44641L0b = this.A02;
        C40861JVn c40861JVn = this.A03;
        AbstractC89334Eq abstractC89334Eq = this.A00;
        Boolean boolA0g = C18N.A0g();
        return new Object[]{str, null, jo9, null, null, fbUserSession, c118825ig, interfaceC44641L0b, c40861JVn, abstractC89334Eq, null, boolA0g, boolA0g};
    }
}
