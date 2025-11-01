package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableMap;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.8I4 */
/* loaded from: classes5.dex */
public final class C8I4 {
    public int A00;
    public final C1Ae A01;
    public final C273418w A04;
    public final C273418w A02 = C273518x.A00(16422);
    public final C273418w A03 = C273518x.A00(65728);
    public final AbstractC191298zS A05 = new C191408zd(this, 1);

    public C8I4(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A04 = C273318u.A03(c1Ae.A00.A00, 66453);
    }

    public static final void A00(FbUserSession fbUserSession, C8I4 c8i4, C8I5 c8i5) throws Resources.NotFoundException {
        C175488Hc c175488Hc = (C175488Hc) AbstractC165617oR.A0m(c8i4.A01, fbUserSession, 67691);
        C9Y2 c9y2 = C9Y2.A03;
        C24750yX.A0G(c8i5, 2);
        EnumMap enumMap = new EnumMap(C8I3.class);
        C8I3 c8i3 = C8I3.EFFECT;
        C273418w.A0G(c8i4.A04);
        C209279xH c209279xH = new C209279xH(c8i3, 0);
        enumMap.put((EnumMap) c209279xH.A01, (C8I3) c209279xH);
        c175488Hc.A06(new C209399xV(c8i5, c9y2, AbstractC165607oQ.A0y(enumMap), null, null));
    }

    public static final void A01(FbUserSession fbUserSession, C8I4 c8i4, C8I5 c8i5) {
        if (c8i4.A02(fbUserSession)) {
            C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A05(c8i4.A01.A00.A00, fbUserSession, 67691);
            C24750yX.A0G(c8i5, 2);
            C24750yX.A0C(ImmutableMap.copyOf((Map) new EnumMap(C8I3.class)));
            if (((C177158Rg) c175488Hc.A0E.A00.get()).A09()) {
                FbUserSession fbUserSession2 = c175488Hc.A05;
                if (((C175608Hp) AbstractC29061Hl.A06(fbUserSession2, 67694)).A02 == null) {
                    C8I1 c8i1 = (C8I1) c175488Hc.A0S.A00.get();
                    c8i1.A04(fbUserSession2, c8i5, (C175138Fk) c8i1.A00.A00.get(), null, c8i1.A04, c8i1.A03);
                }
            }
        }
    }

    private final boolean A02(FbUserSession fbUserSession) {
        if (!((C49W) AbstractC29061Hl.A05(this.A01.A00.A00, fbUserSession, 65713)).BYq()) {
            return false;
        }
        this.A04.A00.get();
        return C123995sc.A00();
    }

    public void A03(final FbUserSession fbUserSession, final C8I5 c8i5) {
        C24750yX.A0G(fbUserSession, 0);
        if (c8i5 == C8I5.A0C || A02(fbUserSession)) {
            if (C8I5.A05 == c8i5 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323406006603978L)) {
                ((Executor) this.A03.A00.get()).execute(new Runnable() { // from class: X.8Fi
                    public static final String __redex_internal_original_name = "EffectListQueryManagerImpl$fetchEffectsList$1";

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        C8I4.A00(fbUserSession, this, c8i5);
                    }
                });
            } else {
                A00(fbUserSession, this, c8i5);
            }
        }
    }
}
