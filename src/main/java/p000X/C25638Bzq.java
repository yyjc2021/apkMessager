package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Bzq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25638Bzq extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7B A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public QuickPerformanceLogger A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C25638Bzq() {
        super("InitialTTILoggingSection");
        this.A01 = 0;
    }

    public static void A00(C44101wk c44101wk, C26072CQp c26072CQp, boolean z) {
        if (C18N.A1X(C1CO.A08(), 36311685040311914L)) {
            c26072CQp.A00 = z;
        } else if (c44101wk.A0V() != null) {
            c44101wk.A0T(AbstractC22360AkL.A0S(Boolean.valueOf(z)), "updateState:InitialTTILoggingSection.updateInitialLoad");
        }
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 == -939748803) {
            C1289465r c1289465r = (C1289465r) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            boolean z = c1289465r.A02;
            Integer num = c1289465r.A00;
            Throwable th = c1289465r.A01;
            C25638Bzq c25638Bzq = (C25638Bzq) c4aq;
            C25514Bxq c25514Bxq = (C25514Bxq) super.A03;
            int i = c25638Bzq.A00;
            QuickPerformanceLogger quickPerformanceLogger = c25638Bzq.A04;
            int i2 = c25638Bzq.A01;
            C26072CQp c26072CQp = c25514Bxq.A00;
            if (quickPerformanceLogger != null) {
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    short s = 2;
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue == 3 && !c26072CQp.A00) {
                                s = 97;
                                quickPerformanceLogger.markerEnd(i, i2, s);
                                A00(c44101wk, c26072CQp, true);
                            }
                        } else if (!c26072CQp.A00) {
                            quickPerformanceLogger.markerEnd(i, i2, s);
                            A00(c44101wk, c26072CQp, true);
                        }
                    } else if (!c26072CQp.A00) {
                        quickPerformanceLogger.markerPoint(i, i2, "DATA_LOAD_START");
                    }
                } else if (!c26072CQp.A00) {
                    quickPerformanceLogger.markerPoint(i, i2, AnonymousClass000.A00(279));
                    A00(c44101wk, c26072CQp, false);
                }
            }
            AbstractC90174Ip.A0L(c44101wk, num, th, z);
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25514Bxq) abstractC64162vT2).A00 = ((C25514Bxq) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C25514Bxq c25514Bxq = (C25514Bxq) super.A03;
        C26072CQp c26072CQp = new C26072CQp();
        c26072CQp.A00 = false;
        c25514Bxq.A00 = c26072CQp;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        E7B e7b = this.A03;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        AbstractC90174Ip.A05(C1GE.A02, c44101wk, C25638Bzq.class, "InitialTTILoggingSection", null, -939748803);
        c45131yYA0W.A01(e7b.ALj(c44101wk));
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25514Bxq();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C25514Bxq();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25638Bzq c25638Bzq = (C25638Bzq) abstractC874845h;
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c25638Bzq.A02;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                QuickPerformanceLogger quickPerformanceLogger = this.A04;
                QuickPerformanceLogger quickPerformanceLogger2 = c25638Bzq.A04;
                if (quickPerformanceLogger != null) {
                    if (!quickPerformanceLogger.equals(quickPerformanceLogger2)) {
                        return false;
                    }
                } else if (quickPerformanceLogger2 != null) {
                    return false;
                }
                if (this.A00 == c25638Bzq.A00 && this.A01 == c25638Bzq.A01) {
                    E7B e7b = this.A03;
                    E7B e7b2 = c25638Bzq.A03;
                    if (e7b != null) {
                        if (!e7b.equals(e7b2)) {
                            return false;
                        }
                    } else if (e7b2 != null) {
                        return false;
                    }
                    String str = this.A05;
                    String str2 = c25638Bzq.A05;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
