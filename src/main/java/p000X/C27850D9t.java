package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.D9t */
/* loaded from: classes6.dex */
public final class C27850D9t {
    public static final List A06 = AbstractC16250gj.A1H(CLB.A03, CLB.A05, CLB.A02);
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final FbUserSession A05;

    public C27850D9t(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A03 = C273318u.A00(82133);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 82162);
        this.A01 = AbstractC22354AkF.A0E();
        this.A00 = C273518x.A00(67221);
        this.A02 = C273518x.A00(82164);
    }

    private final boolean A00() {
        return C18O.A1Y(AbstractC22357AkI.A0U(this.A04).A00(), true) || "true".equals(System.getProperty(AnonymousClass000.A00(128)));
    }

    private final boolean A01() {
        C26854Cke c26854Cke = (C26854Cke) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A05;
        Set setA01 = ((C469124m) C1C7.A05(fbUserSession, 82162)).A01();
        if (setA01 == null || !setA01.contains(CLS.A08)) {
            return false;
        }
        C0M4 c0m4 = c26854Cke.A00.A00;
        if (((AnonymousClass223) c0m4.get()).A0C() && AbstractC22359AkK.A1Y(((C469124m) C1C7.A05(fbUserSession, 82162)).A00())) {
            return false;
        }
        return !setA01.contains(CLS.A06) || ((AnonymousClass223) c0m4.get()).A0D();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CPZ A02(AbstractC26031CPa abstractC26031CPa, boolean z) {
        EnumC26000CMu enumC26000CMu;
        C25677C3k c25677C3k;
        C24750yX.A0G(abstractC26031CPa, 0);
        if (!abstractC26031CPa.equals(C25680C3n.A00)) {
            if (abstractC26031CPa.equals(C25681C3o.A00)) {
                Uri uriA0G = AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/431055522328649?ref=learn_more");
                C25677C3k c25677C3k2 = new C25677C3k();
                c25677C3k2.A00 = uriA0G;
                c25677C3k = c25677C3k2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25677C3k;
            }
            if (abstractC26031CPa.equals(C3p.A00)) {
                enumC26000CMu = EnumC26000CMu.A0o;
            } else if (abstractC26031CPa.equals(C25679C3m.A00)) {
                enumC26000CMu = (!A01() || z) ? EnumC26000CMu.A0w : EnumC26000CMu.A0q;
            } else {
                if (!(abstractC26031CPa instanceof C25678C3l)) {
                    throw C18N.A16();
                }
                int iOrdinal = ((C25678C3l) abstractC26031CPa).A00.ordinal();
                if (iOrdinal == 0) {
                    enumC26000CMu = EnumC26000CMu.A0j;
                } else if (iOrdinal == 1) {
                    enumC26000CMu = EnumC26000CMu.A0r;
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    enumC26000CMu = EnumC26000CMu.A0o;
                } else {
                    enumC26000CMu = EnumC26000CMu.A0v;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c25677C3k;
        }
        enumC26000CMu = EnumC26000CMu.A0l;
        C25676C3j c25676C3j = new C25676C3j();
        c25676C3j.A00 = enumC26000CMu;
        c25677C3k = c25676C3j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25677C3k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0132, code lost:
    
        if (A01() != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0135, code lost:
    
        if (r8 == r3) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0139, code lost:
    
        return p000X.C25679C3m.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0153, code lost:
    
        if (r2.size() > 2) goto L138;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC26031CPa A03(CLB clb, boolean z) {
        C0M4 c0m4 = this.A04.A00;
        C23J c23j = ((C469124m) c0m4.get()).A04;
        if (C24750yX.areEqual(c23j.getValue(), C469224n.A00) || C24750yX.areEqual(c23j.getValue(), C2t.A00)) {
            C273418w.A0G(this.A03);
        }
        if (!z || AbstractC22357AkI.A0V(this.A01).A0B()) {
            List list = A06;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                CLB clb2 = (CLB) obj;
                Set setA01 = ((C469124m) c0m4.get()).A01();
                if (setA01 != null && AbstractC12100Xa.A15(setA01, clb2.type)) {
                    arrayListA0t.add(obj);
                }
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj2 : arrayListA0t) {
                if (obj2 != CLB.A03 || !AbstractC22357AkI.A0V(this.A01).A0D()) {
                    arrayListA0t2.add(obj2);
                }
            }
            CLB clb3 = CLB.A05;
            if (clb == clb3) {
                C273418w.A0G(this.A00);
            }
            if (arrayListA0t2.indexOf(clb) == 0) {
                if ((arrayListA0t2.size() <= 2 && (arrayListA0t2.size() != 2 || !A00() || !AbstractC22357AkI.A0V(this.A01).A0C())) || !AbstractC22357AkI.A0V(this.A01).A0B()) {
                    if (!A00() || !AbstractC22357AkI.A0V(this.A01).A0C()) {
                        if (arrayListA0t2.size() > 1) {
                            if (!AbstractC22357AkI.A0V(this.A01).A0B()) {
                                CLB clb4 = (CLB) arrayListA0t2.get(1);
                                C24750yX.A0G(clb4, 1);
                                C25678C3l c25678C3l = new C25678C3l();
                                c25678C3l.A00 = clb4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c25678C3l;
                            }
                        } else if (arrayListA0t2.size() == 1) {
                            if (clb == clb3) {
                            }
                        }
                    }
                    return C3p.A00;
                }
                return C25680C3n.A00;
            }
            C0M4 c0m42 = this.A01.A00;
            if (((AnonymousClass223) c0m42.get()).A0B()) {
                if (!A00() || !((AnonymousClass223) c0m42.get()).A0C()) {
                }
                return C3p.A00;
            }
            if (clb == CLB.A04) {
                if (arrayListA0t2.size() <= 1) {
                }
                return C25680C3n.A00;
            }
            if (arrayListA0t2.indexOf(clb) == 1) {
            }
        }
        return C25681C3o.A00;
    }
}
