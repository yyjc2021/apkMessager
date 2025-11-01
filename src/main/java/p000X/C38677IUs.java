package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUs */
/* loaded from: classes8.dex */
public final class C38677IUs extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44109KrF A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44641L0b A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C118825ig A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C38677IUs() {
        super("FBNTContainerComponent");
    }

    public static C38393IJq A05(C41681s6 c41681s6) {
        C38677IUs c38677IUs = new C38677IUs();
        C38393IJq c38393IJq = new C38393IJq(c38677IUs, c41681s6, 0, 0);
        c38393IJq.A03 = new String[]{"nativeTemplateView"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38393IJq.A02 = bitSetA1D;
        c38393IJq.A01 = c38677IUs;
        c38393IJq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38393IJq;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0c() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(ContextChain.class, new ContextChain((ContextChain) C1GB.getTreePropFromParent(c45111yW, ContextChain.class), "i", "FBNTContainerComponentSpec"));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String strA0q;
        if (c89744Gn.A01 == -1048037474) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Exception exc = ((C92444Ty) obj).A01;
            C38727IWq c38727IWq = (C38727IWq) AbstractC165617oR.A0K(c41681s6);
            Object obj2 = this.A02;
            C118825ig c118825igA00 = c38727IWq.A01;
            Context context = c41681s6.A0C;
            C36705Hbs c36705Hbs = (C36705Hbs) C28231Dh.A01(context, 114764);
            if (c118825igA00 == null) {
                FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                if (obj2 == null || (strA0q = AbstractC36436HSr.A0q((HT4) obj2)) == null) {
                    strA0q = "";
                }
                c118825igA00 = c36705Hbs.A01(fbUserSessionA0N, strA0q).A00(context);
            }
            AbstractC41934Js0.A00(c118825igA00, exc);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C118825ig c118825igA00;
        HashMap mapA0w;
        Object obj;
        C38727IWq c38727IWq = (C38727IWq) AbstractC165617oR.A0K(c41681s6);
        InterfaceC44641L0b interfaceC44641L0b = this.A02;
        boolean z = this.A06;
        boolean z2 = this.A07;
        boolean z3 = this.A05;
        Map map = this.A04;
        InterfaceC44109KrF interfaceC44109KrFA00 = this.A01;
        C118825ig c118825ig = this.A03;
        String str = c38727IWq.A02;
        C118825ig c118825ig2 = c38727IWq.A01;
        C104284ub c104284ub = c38727IWq.A00;
        Context context = c41681s6.A0C;
        C36600HaB c36600HaB = (C36600HaB) C28231Dh.A01(context, 114911);
        C0NH c0nhA0D = C18O.A0D();
        if (interfaceC44641L0b == 0) {
            return null;
        }
        C38014I4h c38014I4hAbv = interfaceC44641L0b.Abv();
        if (c38014I4hAbv != null) {
            if (map != null) {
                mapA0w = AnonymousClass001.A0w();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    C42618KEn c42618KEn = (C42618KEn) entryA13.getValue();
                    synchronized (c42618KEn) {
                        obj = c42618KEn.A00;
                    }
                    mapA0w.put(key, obj);
                }
            } else {
                mapA0w = null;
            }
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (interfaceC44109KrFA00 == null) {
                interfaceC44109KrFA00 = (!C18N.A1X(interfaceC90164IoA08, 36323294336536704L) || c118825ig == null) ? null : AbstractC42032JuC.A01(c118825ig).A00(InterfaceC44109KrF.class);
            }
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            C58462jc c58462jcA0K = C18N.A0K(c38014I4hAbv, 554395104, 485676659);
            if (c58462jcA0K == null) {
                return null;
            }
            C36800HdU c36800HdU = (C36800HdU) c58462jcA0K.A0K(642956335, C36800HdU.class, -1286178737);
            Map mapA03 = AbstractC36921HfV.A03(c38014I4hAbv);
            String strA0q = AbstractC36436HSr.A0q((HT4) interfaceC44641L0b);
            if (strA0q == null) {
                strA0q = "FBNTContainerComponentSpec";
            }
            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
            if (mapA0w != null) {
                sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0249, mapA0w);
            }
            if (interfaceC44109KrFA00 != null) {
                sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0850, interfaceC44109KrFA00);
            }
            IG7 ig7A05 = IUV.A05(c41681s6);
            IUV iuv = ig7A05.A00;
            iuv.A01 = fbUserSessionA0N;
            BitSet bitSet = ig7A05.A02;
            bitSet.set(0);
            iuv.A02 = c36800HdU;
            iuv.A05 = mapA03;
            iuv.A04 = strA0q;
            bitSet.set(1);
            iuv.A03 = interfaceC44109KrFA00;
            iuv.A00 = sparseArrayA0f;
            AbstractC88894Cm.A00(bitSet, ig7A05.A03);
            ig7A05.A0D();
            return ig7A05.A00;
        }
        if (c118825ig2 == null) {
            c0nhA0D.DBI("FBNTContainerComponentSpec", AbstractC10760Rg.A1D("Was a NT-as-Bloks view, now NT:", interfaceC44641L0b.B1Z() != null));
            return null;
        }
        if (c104284ub != null) {
            c104284ub.A00 = AbstractC36436HSr.A0q((HT4) interfaceC44641L0b);
            c104284ub.A03(c41681s6.A0H());
        }
        AbstractC42032JuC.A06(c118825ig2).ABK("FBNTContainerComponentSpec.onCreateLayout");
        try {
            HT4 ht4 = (HT4) interfaceC44641L0b;
            String strA0t = ht4.A0t(-538310583);
            if (AbstractC54002ao.A01(str, strA0t)) {
                c118825igA00 = c118825ig2;
            } else {
                c118825igA00 = AbstractC40439JEi.A00(c118825ig2, "newContainerView");
                C41623Jke c41623Jke = new C41623Jke();
                if (map != null) {
                    c41623Jke.A04 = map;
                }
                JU1 ju1A00 = C41935Js1.A00(c41623Jke, interfaceC44641L0b, c118825igA00);
                AbstractC42003Jtb.A05(ju1A00, c118825igA00);
                ju1A00.A02.AeZ(32);
                if (c41681s6.A02 != null) {
                    AbstractC165617oR.A1M(c41681s6, new Object[]{c118825igA00}, Integer.MIN_VALUE);
                }
                String strA0t2 = ht4.A0t(-538310583);
                if (c41681s6.A02 != null) {
                    AbstractC165617oR.A1M(c41681s6, new Object[]{strA0t2}, Process.WAIT_RESULT_RUNNING);
                }
            }
            II8 ii8A05 = IUY.A05(c41681s6);
            IUY iuy = ii8A05.A01;
            iuy.A03 = z;
            iuy.A04 = z2;
            iuy.A02 = z3;
            iuy.A01 = c118825igA00;
            ii8A05.A02.set(0);
            ii8A05.A01.A00 = c36600HaB != null ? c36600HaB.A02() : KES.A00;
            ii8A05.A29(strA0t);
            AbstractC88894Cm.A01(ii8A05.A02, ii8A05.A03);
            ii8A05.A0D();
            IUY iuy2 = ii8A05.A01;
            JO8 jo8 = new JO8(c118825ig2);
            C0OO.A00(iuy2);
            C38598IRp c38598IRp = new C38598IRp("PerformanceLoggingComponent");
            c38598IRp.A00 = iuy2;
            c38598IRp.A01 = jo8;
            return c38598IRp;
        } catch (Exception e) {
            AbstractC41934Js0.A00(c118825ig2, e);
            return null;
        } finally {
            L00.A00(c118825ig2);
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38727IWq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        String strA0q;
        C38727IWq c38727IWq = (C38727IWq) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C1287464t c1287464t2 = new C1287464t();
        C1287464t c1287464t3 = new C1287464t();
        InterfaceC44641L0b interfaceC44641L0b = this.A02;
        FbUserSession fbUserSession = this.A00;
        Map map = this.A04;
        InterfaceC44109KrF interfaceC44109KrF = this.A01;
        C118825ig c118825igA00 = this.A03;
        c41681s6.A0L(InterfaceC44095Kr0.class);
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        Context context = c41681s6.A0C;
        C36705Hbs c36705Hbs = (C36705Hbs) C28231Dh.A01(context, 114764);
        if (interfaceC44641L0b == 0 || interfaceC44641L0b.Abv() == null) {
            if (c118825igA00 == null) {
                C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
                if (interfaceC44641L0b != 0) {
                    c104284ub.A00 = AbstractC36436HSr.A0q((HT4) interfaceC44641L0b);
                }
                c104284ub.A03(c41681s6.A0H());
                c1287464t3.A00 = c104284ub;
                FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                if (fbUserSession != null) {
                    fbUserSessionA0N = fbUserSession;
                }
                if (interfaceC44641L0b == 0 || (strA0q = AbstractC36436HSr.A0q((HT4) interfaceC44641L0b)) == null) {
                    strA0q = "";
                }
                C40266J7h c40266J7hA00 = c36705Hbs.A00(fbUserSessionA0N, c104284ub, strA0q);
                c40266J7hA00.A03 = interfaceC44109KrF;
                c118825igA00 = c40266J7hA00.A00(context);
            }
            c1287464t2.A00 = c118825igA00;
            if (interfaceC44641L0b != 0) {
                try {
                    c1287464t.A00 = ((HT4) interfaceC44641L0b).A0t(-538310583);
                    C41623Jke c41623Jke = new C41623Jke();
                    if (map != null) {
                        c41623Jke.A04 = map;
                    }
                    JU1 ju1A00 = C41935Js1.A00(c41623Jke, interfaceC44641L0b, c118825igA00);
                    AbstractC42003Jtb.A05(ju1A00, c118825igA00);
                    if (ju1A00.A06 != null) {
                        AbstractC40445JEo.A00(ju1A00, c2dt != null ? new JO7(c2dt) : null);
                    }
                } catch (Exception e) {
                    AbstractC41934Js0.A00(c118825igA00, e);
                }
            }
        }
        c38727IWq.A02 = (String) c1287464t.A00;
        c38727IWq.A01 = (C118825ig) c1287464t2.A00;
        c38727IWq.A00 = (C104284ub) c1287464t3.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, null, null, null, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A04, null, this.A01, this.A00, this.A03, null, this.A02};
    }
}
