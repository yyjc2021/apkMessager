package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1KL */
/* loaded from: classes2.dex */
public final class C1KL extends AbstractC90364Jq implements C4JA {
    public C1KW A00;
    public C1KX A01;
    public int[] A02;
    public final Context A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C29771Ks A0A;
    public final C1KR A0B;
    public final C1KO A0C;
    public final C1KP A0D;
    public final List A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1KL() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C1KO c1ko = (C1KO) C272118f.A01(65593);
        C1KP c1kp = (C1KP) AbstractC272018e.A05(65594);
        C1KR c1kr = (C1KR) C272118f.A01(16561);
        super(c1kr);
        this.A02 = new int[0];
        this.A0C = c1ko;
        this.A0D = c1kp;
        this.A03 = contextA00.getApplicationContext();
        this.A0B = c1kr;
        C1KW.A0A = this;
        this.A01 = new C1KX(contextA00, new SparseArray(), null);
        C1KU c1kuA01 = c1kr.A01();
        super.A00 = c1kuA01;
        this.A0A = new C29771Ks(super.A01, C1KQ.A01, c1kr, this, c1kuA01, super.A03);
        this.A0E = new ArrayList();
        Integer num = C0RG.A01;
        this.A0G = AnonymousClass016.A00(num, new C61812rB(this, 47));
        this.A0H = AnonymousClass016.A00(num, new C61812rB(this, 48));
        this.A09 = C273518x.A00(65596);
        this.A08 = C273518x.A00(65595);
        this.A07 = C273518x.A00(65592);
        this.A04 = C273518x.A00(65589);
        this.A05 = C273518x.A00(65590);
        this.A06 = C273518x.A00(65591);
        this.A0F = AnonymousClass016.A00(num, C29791Ku.A00);
    }

    public static final boolean A00(C1KL c1kl, int i) {
        C4Ki c4KiA00 = c1kl.A0D.A04.A00(5);
        if (c4KiA00 == null) {
            c4KiA00 = null;
        }
        C1LF c1lf = (C1LF) c4KiA00;
        return c1lf != null && !c1kl.A01.A00(5) && c1lf.A01 && c1lf.A00 >= i;
    }

    public C1KW A05(int i) {
        C1KW c1kw = (C1KW) super.A01.get(i);
        if (c1kw != null || (c1kw = this.A00) != null) {
            return c1kw;
        }
        C1KR c1kr = this.A0B;
        C1ME c1me = (C1ME) c1kr.A02.get();
        C1KU c1kuA01 = c1kr.A01();
        C1KS c1ksA00 = C1KS.A00();
        C1L2 c1l2 = C1L2.A01;
        if (c1l2 == null) {
            c1l2 = new C1L2(c1ksA00);
            C1L2.A01 = c1l2;
        }
        C1KW c1kw2 = new C1KW(c1kr, c1me != null ? c1me.A00 : null, c1l2, c1kuA01, Integer.MIN_VALUE);
        this.A00 = c1kw2;
        return c1kw2;
    }

    @Override // p000X.C4JA
    public void A8j() {
        C1KW.A09 = false;
    }

    @Override // p000X.C4JA
    public void A8k() {
        C1KW.A09 = true;
    }
}
