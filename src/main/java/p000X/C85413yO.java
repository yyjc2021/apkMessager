package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.3yO */
/* loaded from: classes3.dex */
public final class C85413yO {
    public long A00;
    public Context A01;
    public C58462jc A02;
    public C1080355j A03;
    public String A04;
    public boolean A05;
    public final C49Y A06;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C4EB A0D;
    public final C48J A0E;
    public final C0M4 A07 = new C271818c(131160);
    public final C0M4 A0A = new C271818c(66068);

    public C85413yO() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        C49Y c49y = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A06 = c49y;
        this.A09 = new C271918d(16987);
        this.A0B = new C271818c(49616);
        this.A0C = new C271918d(FbInjector.A00(), 99067);
        this.A0E = (C48J) AbstractC272018e.A05(16442);
        this.A08 = new C271818c(65727);
        C4NH c4nh = new C4NH(this, 2);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(c4nh, "com.facebook.orca.ACTION_ADMINED_PAGES_INVALIDATE");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A0D = c28301DrA02;
        c28301DrA02.Cm1();
        this.A04 = A01();
    }

    private synchronized ListenableFuture A00(FbUserSession fbUserSession, String str) {
        ListenableFuture listenableFutureSubmit;
        if (this.A03 != null) {
            this.A03 = null;
        }
        listenableFutureSubmit = this.A0E.submit(new HGC(fbUserSession, this, str));
        C1080355j c1080355j = new C1080355j();
        c1080355j.A01 = str;
        c1080355j.A00 = listenableFutureSubmit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c1080355j;
        return listenableFutureSubmit;
    }

    public static String A01() {
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66264);
        ViewerContext viewerContext2 = (ViewerContext) AbstractC272018e.A05(98345);
        if (viewerContext2 != null) {
            return viewerContext2.mUserId;
        }
        if (viewerContext != null) {
            return viewerContext.mUserId;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A02(C58462jc c58462jc, C85413yO c85413yO) {
        C58462jc c58462jcA16;
        C58462jc c58462jcA0z;
        ImmutableList immutableListA1K;
        String strA0t;
        c85413yO.A02 = c58462jc;
        A03(c85413yO);
        C58462jc c58462jc2 = c85413yO.A02;
        String str = null;
        if (c58462jc2 != null && (c58462jcA16 = c58462jc2.A16()) != null && (c58462jcA0z = c58462jcA16.A0z()) != null && (immutableListA1K = c58462jcA0z.A1K(-64262029, 1252421754)) != null && immutableListA1K.size() == 1 && (strA0t = ((HT4) c85413yO.A02.A16().A0z().A1K(-64262029, 1252421754).get(0)).A0t(1615086568)) != null && strA0t.length() <= 30) {
            str = strA0t;
        }
        C48c c48cEdit = ((FbSharedPreferences) ((C23A) c85413yO.A09.get()).A00.get()).edit();
        C28061Ce c28061Ce = C23A.A0p;
        if (str == null) {
            c48cEdit.Co4(c28061Ce);
        } else {
            c48cEdit.CkF(c28061Ce, str);
        }
        c48cEdit.commit();
    }

    public static void A03(C85413yO c85413yO) {
        C58462jc c58462jcA16;
        C58462jc c58462jcA0z;
        ImmutableList immutableListA1K;
        String strA0t;
        C0M4 c0m4 = c85413yO.A09;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) ((C23A) c0m4.get()).A00.get();
        C28051Cd c28051Cd = C23A.A0e;
        long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
        C58462jc c58462jc = c85413yO.A02;
        long jHashCode = 0;
        if (c58462jc != null && (c58462jcA16 = c58462jc.A16()) != null && (c58462jcA0z = c58462jcA16.A0z()) != null && (immutableListA1K = c58462jcA0z.A1K(-64262029, 1252421754)) != null) {
            C4GG it = immutableListA1K.iterator();
            while (it.hasNext()) {
                HT4 ht4 = (HT4) it.next();
                if (ht4 != null && (strA0t = ht4.A0t(3355)) != null) {
                    jHashCode ^= strA0t.hashCode();
                }
            }
        }
        if (jAxM != jHashCode) {
            C48c c48cA0V = C18P.A0V(((C23A) c0m4.get()).A00);
            c48cA0V.CkB(c28051Cd, jHashCode);
            c48cA0V.commit();
            ((C32874Fdm) c85413yO.A0C.get()).A00();
        }
    }

    public synchronized C58462jc A04() {
        return this.A02;
    }

    public synchronized ListenableFuture A05(FbUserSession fbUserSession, String str) {
        C1080355j c1080355j;
        c1080355j = this.A03;
        return (c1080355j == null || (ECE.A00(23).equals(str) && ECE.A00(130).equals(c1080355j.A01))) ? A00(fbUserSession, str) : C1E6.A07(c1080355j.A00);
    }
}
