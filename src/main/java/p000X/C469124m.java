package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.24m */
/* loaded from: classes2.dex */
public final class C469124m {
    public CSU A00;
    public Integer A01;
    public String A02;
    public final FbUserSession A03;
    public final C23J A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;

    public C469124m(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A06 = C273518x.A00(67219);
        this.A07 = C273518x.A00(67682);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66213);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 82245);
        this.A04 = new C23J(C469224n.A00);
        this.A01 = C0RG.A00;
    }

    public final Boolean A00() {
        C469324p c469324p;
        Object value = this.A04.getValue();
        if (!(value instanceof C469324p) || (c469324p = (C469324p) value) == null) {
            return null;
        }
        return Boolean.valueOf(c469324p.A01);
    }

    public final Set A01() {
        CPT cpt = (CPT) this.A04.getValue();
        if (cpt instanceof C469324p) {
            return ((C469324p) cpt).A00;
        }
        return null;
    }

    @NeverInline
    public final void A02() {
        ((C22G) C273418w.A0D(this.A07)).A01(this.A04, C2u.A00);
        ((C22A) C273418w.A0D(this.A05)).A07().A04(new C22391Akr(this, 1));
    }
}
