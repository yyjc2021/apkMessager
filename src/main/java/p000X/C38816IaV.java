package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IaV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38816IaV extends C8r3 {
    public Context A00;
    public FbUserSession A01;
    public C4BO A02;
    public InterfaceC22214Ahr A03;
    public AbstractC190188xX A04;
    public InterfaceC44304KuP A05;
    public AbstractC200819fu A06;
    public AbstractC190198xY A07;
    public InterfaceC44306KuR A08;
    public C4JB A09;
    public ImmutableList A0A;
    public String A0B;
    public Function0 A0C;

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C38816IaV c38816IaV) {
        boolean z;
        float fMin;
        C40895JWy c40895JWy;
        FbUserSession fbUserSession = c38816IaV.A01;
        Context context = c38816IaV.A00;
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        C8HQ c8hq = (C8HQ) AbstractC29061Hl.A04(context, fbUserSession, 66477);
        boolean z2 = false;
        if (c8hq.A02 == 3) {
            z = true;
            if (!((InterfaceC22289Aj9) C273418w.A0D(c273418wA00)).A9Q()) {
                z = false;
                if (c38816IaV.A0U().isPresent() && !((C42590KDk) c38816IaV.A0U().get()).A05) {
                    return;
                }
            }
        }
        c8hq.A03(C18N.A0d(((C41994JtP) AbstractC29061Hl.A04(c38816IaV.A00, fbUserSession, 115085)).A0A));
        if (((C40531pn) ((C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713))).A0N) {
            ImmutableList immutableList = c8hq.A09;
            if (immutableList.size() == c38816IaV.A0A.size()) {
                ImmutableList immutableList2 = c38816IaV.A0A;
                C24750yX.A0B(immutableList2);
                if (!immutableList.containsAll(immutableList2)) {
                    ((C8BY) AbstractC29061Hl.A04(c38816IaV.A00, c38816IaV.A01, 66419)).A0q(immutableList);
                    c38816IaV.A0A = immutableList;
                }
            }
        }
        JYG jyg = (JYG) AbstractC29061Hl.A04(context, fbUserSession, 114754);
        C8J7 c8j7 = (C8J7) AbstractC29061Hl.A04(context, fbUserSession, 66071);
        C0M4 c0m4 = c273418wA00.A00;
        if (((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A03 == 4 || ((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A05 == 4) {
            fMin = 0.0f;
        } else {
            float f = ((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A00;
            fMin = Math.min(1.0f - (f != 0.0f ? Math.max(0.0f, f) : 0.0f), 1.0f) / 4.0f;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) "SELF_ID");
        builder.addAll(c8hq.A09);
        if (c38816IaV.A0U().isPresent()) {
            L6E l6e = (L6E) c38816IaV.A0U().get();
            c40895JWy = new C40895JWy();
            c40895JWy.A03 = AnonymousClass001.A0x();
            C2N6.A06(l6e);
            if (l6e instanceof C42590KDk) {
                C42590KDk c42590KDk = (C42590KDk) l6e;
                c40895JWy.A04 = c42590KDk.A05;
                c40895JWy.A00 = c42590KDk.A00;
                c40895JWy.A02 = c42590KDk.A02;
                c40895JWy.A05 = c42590KDk.A06;
                c40895JWy.A01 = c42590KDk.A01;
                c40895JWy.A03 = new HashSet(c42590KDk.A03);
            } else {
                C42590KDk c42590KDk2 = (C42590KDk) l6e;
                c40895JWy.A04 = c42590KDk2.A05;
                c40895JWy.A00 = c42590KDk2.A00;
                ImmutableList immutableList3 = c42590KDk2.A02;
                c40895JWy.A02 = immutableList3;
                C2N6.A07(immutableList3, "participantIds");
                c40895JWy.A05 = c42590KDk2.A06;
                c40895JWy.A00(l6e.BOl());
            }
        } else {
            c40895JWy = new C40895JWy();
        }
        c40895JWy.A00 = fMin;
        c40895JWy.A00(c8j7.A06);
        ImmutableList immutableListBuild = builder.build();
        c40895JWy.A02 = immutableListBuild;
        C2N6.A07(immutableListBuild, "participantIds");
        Context context2 = c38816IaV.A00;
        C273418w c273418wA002 = AbstractC29061Hl.A00(context2, fbUserSession, 114754);
        if ((!((InterfaceC22289Aj9) AbstractC29061Hl.A04(context2, fbUserSession, 68165)).A9S() || ((JYG) C273418w.A0D(c273418wA002)).A07) && z) {
            z2 = true;
        }
        c40895JWy.A04 = z2;
        c40895JWy.A05 = ((C8Q7) AbstractC29061Hl.A04(c38816IaV.A00, fbUserSession, 66476)).A01;
        boolean z3 = jyg.A07;
        C42590KDk c42590KDk3 = new C42590KDk();
        c42590KDk3.A04 = z3;
        c42590KDk3.A05 = c40895JWy.A04;
        c42590KDk3.A00 = c40895JWy.A00;
        ImmutableList immutableList4 = c40895JWy.A02;
        C2N6.A07(immutableList4, "participantIds");
        c42590KDk3.A02 = immutableList4;
        c42590KDk3.A06 = c40895JWy.A05;
        c42590KDk3.A01 = c40895JWy.A01;
        c42590KDk3.A03 = Collections.unmodifiableSet(c40895JWy.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38816IaV.A0a(c42590KDk3);
    }

    @Override // p000X.C8r3
    public void A0W() {
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        ((C8HQ) AbstractC29061Hl.A04(context, fbUserSession, 66477)).Cow(this.A07);
        Function0 function0 = this.A0C;
        if (function0 != null) {
            function0.invoke();
        }
        this.A0C = null;
        ((C40601pw) AbstractC29061Hl.A04(context, fbUserSession, 68132)).A03(this.A09);
        ((InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession, 68165)).Cov(this.A03);
        ((C8J7) AbstractC29061Hl.A04(context, fbUserSession, 66071)).A09(this.A04);
        ((JYG) AbstractC29061Hl.A04(context, fbUserSession, 114754)).A02(this.A05);
        ((C8Q7) AbstractC29061Hl.A04(context, fbUserSession, 66476)).A02(this.A06);
        ((C40561pr) AbstractC29061Hl.A04(context, fbUserSession, 68177)).A02(this.A02);
        ((C41994JtP) AbstractC29061Hl.A04(context, fbUserSession, 115085)).A06(this.A08);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        ((C8HQ) AbstractC29061Hl.A04(context, fbUserSession, 66477)).A6N(this.A07);
        this.A0C = AbstractC79973nY.A02(this.A0B).A01(new C22819AsD(this, 28), true);
        ((C40601pw) AbstractC29061Hl.A04(context, fbUserSession, 68132)).A02(this.A09);
        ((InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession, 68165)).A6M(this.A03);
        ((C8J7) AbstractC29061Hl.A04(context, fbUserSession, 66071)).A08(this.A04);
        ((JYG) AbstractC29061Hl.A04(context, fbUserSession, 114754)).A01(this.A05);
        ((C8Q7) AbstractC29061Hl.A04(context, fbUserSession, 66476)).A01(this.A06);
        ((C41994JtP) AbstractC29061Hl.A04(context, fbUserSession, 115085)).A05(this.A08);
        ((C40561pr) AbstractC29061Hl.A04(context, fbUserSession, 68177)).A03(this.A02, AnonymousClass001.A0x());
        A00(this);
    }

    public void A0b() {
        ((InterfaceC22289Aj9) AbstractC29061Hl.A04(this.A00, this.A01, 68165)).CrE();
    }
}
