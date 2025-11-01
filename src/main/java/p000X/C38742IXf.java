package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.IXf */
/* loaded from: classes8.dex */
public final class C38742IXf extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 13)
    public InterfaceC140006gt A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44261Kti A05;
    public C41636Jks A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C38742IXf() {
        super("GraphQLRootQuerySection");
        this.A07 = true;
        this.A00 = -1L;
        this.A01 = -1L;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C38742IXf) abstractC874845h).A06;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        IX5 ix5 = (IX5) abstractC64162vT;
        IX5 ix52 = (IX5) abstractC64162vT2;
        ix52.A05 = ix5.A05;
        ix52.A01 = ix5.A01;
        ix52.A07 = ix5.A07;
        ix52.A02 = ix5.A02;
        ix52.A06 = ix5.A06;
        ix52.A03 = ix5.A03;
        ix52.A00 = ix5.A00;
        ix52.A04 = ix5.A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0V(C45111yW c45111yW) {
        if (c45111yW != null) {
            this.A02 = (InterfaceC140006gt) c45111yW.A01(InterfaceC140006gt.class);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C38742IXf) abstractC874845h2).A06 = ((C38742IXf) abstractC874845h).A06;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Z(C44101wk c44101wk) {
        boolean z;
        IX5 ix5 = (IX5) super.A03;
        C41636Jks c41636Jks = this.A06;
        JW4 jw4 = ix5.A03;
        InterfaceC140006gt interfaceC140006gt = this.A02;
        if (c41636Jks != null) {
            synchronized (jw4) {
                jw4.A01 = c44101wk;
            }
            synchronized (jw4) {
                jw4.A00 = interfaceC140006gt;
            }
            synchronized (c41636Jks) {
                c41636Jks.A05 = jw4;
                List list = c41636Jks.A08;
                if (!list.isEmpty()) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                    list.clear();
                    int size = arrayListA0v.size();
                    for (int i = 0; i < size; i++) {
                        jw4.A00((GraphQLResult) arrayListA0v.get(i));
                    }
                }
            }
            synchronized (c41636Jks) {
                z = !c41636Jks.A0A;
            }
            if (z) {
                AbstractC90174Ip.A0L(c44101wk, C0RG.A00, null, false);
                C41636Jks.A00(c41636Jks);
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        IX5 ix5 = (IX5) super.A03;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.INITIAL_STATE;
        EnumC36982HgW enumC36982HgW = EnumC36982HgW.UNSET;
        JW4 jw4 = new JW4();
        C36945Hfv c36945Hfv = new C36945Hfv();
        ix5.A02 = enumC46569MFw;
        ix5.A01 = enumC36982HgW;
        ix5.A03 = jw4;
        ix5.A04 = c36945Hfv;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A03;
        InterfaceC44261Kti interfaceC44261Kti = this.A05;
        long j = this.A01;
        long j2 = this.A00;
        boolean z = this.A07;
        if (C18N.A1X(C1CO.A03(), 72342264470512157L)) {
            z = false;
        }
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        C95214d3 c95214d3 = (C95214d3) AbstractC272018e.A07(c44101wk.A0C, 49455);
        C272118f.A01(16414);
        C41636Jks c41636Jks = new C41636Jks();
        c41636Jks.A02 = fbUserSession;
        c41636Jks.A03 = c95214d3;
        c41636Jks.A04 = interfaceC44261Kti;
        c41636Jks.A00 = j;
        c41636Jks.A01 = j2;
        c41636Jks.A09 = z;
        c41636Jks.A07 = AbstractC10760Rg.A0Z("root_query_service_", C18O.A0e());
        c41636Jks.A06 = quickPerformanceLoggerA0m;
        c41636Jks.A08 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c41636Jks;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0d(C44101wk c44101wk) {
        C41636Jks c41636Jks = this.A06;
        if (c41636Jks != null) {
            synchronized (c41636Jks) {
                c41636Jks.A0A = false;
            }
            C41636Jks.A00(c41636Jks);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0e(C44101wk c44101wk) {
        IX5 ix5 = (IX5) super.A03;
        C41636Jks c41636Jks = this.A06;
        JW4 jw4 = ix5.A03;
        if (c41636Jks != null) {
            synchronized (jw4) {
                jw4.A01 = null;
            }
            synchronized (jw4) {
                jw4.A00 = null;
            }
            synchronized (c41636Jks) {
                c41636Jks.A05 = null;
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        IX5 ix5 = (IX5) super.A03;
        EnumC46569MFw enumC46569MFw = ix5.A02;
        Object obj = ix5.A06;
        Object obj2 = ix5.A05;
        EnumC36982HgW enumC36982HgW = ix5.A01;
        Throwable th = ix5.A07;
        AnonymousClass066.A06(enumC46569MFw != EnumC46569MFw.DOWNLOAD_ERROR || (obj == null && th != null), "Fetch state is DOWNLOAD_ERROR but response model/fetch error are not properly set.");
        C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C38742IXf) c44101wk.A0V()).A04;
        JTJ jtj = new JTJ();
        jtj.A03 = obj;
        jtj.A02 = obj2;
        jtj.A01 = enumC46569MFw;
        jtj.A04 = th;
        jtj.A00 = enumC36982HgW;
        return (C45141yZ) c89744Gn.A00(jtj);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new IX5();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new IX5();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38742IXf c38742IXf = (C38742IXf) abstractC874845h;
                if (this.A07 == c38742IXf.A07) {
                    FbUserSession fbUserSession = this.A03;
                    FbUserSession fbUserSession2 = c38742IXf.A03;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A00 == c38742IXf.A00 && this.A01 == c38742IXf.A01) {
                        InterfaceC44261Kti interfaceC44261Kti = this.A05;
                        InterfaceC44261Kti interfaceC44261Kti2 = c38742IXf.A05;
                        if (interfaceC44261Kti != null) {
                            if (!interfaceC44261Kti.equals(interfaceC44261Kti2)) {
                                return false;
                            }
                        } else if (interfaceC44261Kti2 != null) {
                            return false;
                        }
                        InterfaceC140006gt interfaceC140006gt = this.A02;
                        InterfaceC140006gt interfaceC140006gt2 = c38742IXf.A02;
                        if (interfaceC140006gt != null) {
                            if (!interfaceC140006gt.equals(interfaceC140006gt2)) {
                                return false;
                            }
                        } else if (interfaceC140006gt2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
