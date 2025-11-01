package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8ze */
/* loaded from: classes5.dex */
public abstract class AbstractC191418ze {
    public C9EF A00;
    public boolean A01;
    public final Context A02;
    public final C273418w A08;
    public final C273418w A04 = C273318u.A00(69424);
    public final C273418w A03 = C273518x.A00(132317);
    public final C273418w A05 = C273318u.A00(67693);
    public final C273418w A06 = C273518x.A00(99369);
    public final C273418w A07 = C273318u.A00(67102);

    public AbstractC191418ze(Context context) {
        this.A02 = context;
        this.A08 = C273318u.A01(context, 65552);
    }

    public static C8HU A00(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        return (C8HU) C1C7.A05(anonymousClass473, 66018);
    }

    private int A01(FbUserSession fbUserSession) {
        C8HU c8huA00;
        C8I3 c8i3;
        if (this instanceof C8I1) {
            C24750yX.A0G(fbUserSession, 0);
            c8huA00 = (C8HU) C1C7.A02(null, fbUserSession, 66018);
            c8i3 = ((C8I1) this).A01;
        } else if (this instanceof C175158Fm) {
            c8huA00 = A00(fbUserSession);
            c8i3 = ((C175158Fm) this).A03;
        } else {
            if (this instanceof C8Fn) {
                C24750yX.A0G(fbUserSession, 0);
                return ((C175608Hp) C1C7.A05(fbUserSession, 67694)).A06.size();
            }
            if (this instanceof C175168Fo) {
                C175168Fo c175168Fo = (C175168Fo) this;
                C24750yX.A0G(fbUserSession, 0);
                c8huA00 = (C8HU) AbstractC93754aD.A0m(c175168Fo.A00, fbUserSession, 66018);
                c8i3 = c175168Fo.A03;
            } else if (this instanceof C175148Fl) {
                C175148Fl c175148Fl = (C175148Fl) this;
                C24750yX.A0G(fbUserSession, 0);
                c8huA00 = (C8HU) AbstractC93754aD.A0m(c175148Fl.A00, fbUserSession, 66018);
                c8i3 = c175148Fl.A03;
            } else {
                C193739Ck c193739Ck = (C193739Ck) this;
                C24750yX.A0G(fbUserSession, 0);
                c8huA00 = (C8HU) AbstractC93754aD.A0m(c193739Ck.A01, fbUserSession, 66018);
                c8i3 = c193739Ck.A03;
            }
        }
        return c8huA00.A03(c8i3);
    }

    public C8I3 A02() {
        return this instanceof C175148Fl ? ((C175148Fl) this).A03 : this instanceof C175158Fm ? ((C175158Fm) this).A03 : this instanceof C8Fn ? ((C8Fn) this).A03 : this instanceof C175168Fo ? ((C175168Fo) this).A03 : this instanceof C8I1 ? ((C8I1) this).A01 : ((C193739Ck) this).A03;
    }

    public ImmutableList A03(FbUserSession fbUserSession) {
        C8HU c8huA00;
        C8I3 c8i3;
        if (this instanceof C8I1) {
            c8huA00 = A00(fbUserSession);
            c8i3 = ((C8I1) this).A01;
        } else if (this instanceof C175158Fm) {
            c8huA00 = A00(fbUserSession);
            c8i3 = ((C175158Fm) this).A03;
        } else if (this instanceof C8Fn) {
            c8huA00 = A00(fbUserSession);
            c8i3 = ((C8Fn) this).A03;
        } else if (this instanceof C175168Fo) {
            C175168Fo c175168Fo = (C175168Fo) this;
            C24750yX.A0G(fbUserSession, 0);
            c8huA00 = (C8HU) AbstractC93754aD.A0m(c175168Fo.A00, fbUserSession, 66018);
            c8i3 = c175168Fo.A03;
        } else if (this instanceof C175148Fl) {
            C175148Fl c175148Fl = (C175148Fl) this;
            C24750yX.A0G(fbUserSession, 0);
            c8huA00 = (C8HU) AbstractC93754aD.A0m(c175148Fl.A00, fbUserSession, 66018);
            c8i3 = c175148Fl.A03;
        } else {
            C193739Ck c193739Ck = (C193739Ck) this;
            C24750yX.A0G(fbUserSession, 0);
            c8huA00 = (C8HU) AbstractC93754aD.A0m(c193739Ck.A01, fbUserSession, 66018);
            c8i3 = c193739Ck.A03;
        }
        return c8huA00.A07(c8i3);
    }

    public final void A04(FbUserSession fbUserSession, C8I5 c8i5, InterfaceC22254Aia interfaceC22254Aia, Long l, Function1 function1, Function1 function12) {
        C24750yX.A0G(interfaceC22254Aia, 2);
        C18P.A1K(function1, function12);
        if (A02() == C8I3.THIRD_PARTY && !C19510oB.A09() && ((C48248Mxu) C273418w.A0D(this.A06)).A00()) {
            return;
        }
        long jLongValue = l != null ? l.longValue() : ((C175178Fp) C273418w.A0D(this.A05)).A01() ? 0L : C18N.A0A(C1DO.A0A, C177198Rk.A01(this.A07.A00), 36596711954845156L);
        int iA01 = A01(fbUserSession);
        if (this.A01) {
            return;
        }
        FbUserSession fbUserSession2 = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A08);
        C9EF c9ef = this.A00;
        if (c9ef == null || c9ef.getBooleanValue(-1575811850)) {
            int iA012 = A01(fbUserSessionA04);
            boolean z = this instanceof C8I1;
            int i = z ? 1 : this instanceof C175158Fm ? ((C175158Fm) this).A00 : this instanceof C8Fn ? ((C8Fn) this).A00 : 100;
            if (iA012 < i) {
                if (c8i5 == C8I5.A0D || this.A00 == null || iA01 < 10) {
                    int iMin = Math.min(z ? 1 : this instanceof C175158Fm ? 30 : this instanceof C8Fn ? ((C8Fn) this).A01 : 100, i - iA01);
                    Map mapA00 = AbstractC175188Fq.A00(this.A02, interfaceC22254Aia);
                    C24750yX.A0C(mapA00);
                    C58472je c58472jeA00 = C92F.A00(mapA00);
                    C92S c92s = new C92S();
                    GraphQlQueryParamSet graphQlQueryParamSet = c92s.A01;
                    graphQlQueryParamSet.A05("first", Integer.valueOf(iMin));
                    C24750yX.A0F(c58472jeA00);
                    graphQlQueryParamSet.A01(c58472jeA00, "device_capabilities");
                    graphQlQueryParamSet.A06("surface", z ? "MESSENGER__RTC__TOUCH_UP" : this instanceof C175158Fm ? "MESSENGER__RTC__3P" : this instanceof C8Fn ? "MESSENGER__RTC__GROUP_EFFECTS" : this instanceof C175168Fo ? "MESSENGER__RTC__LIGHTING" : this instanceof C175148Fl ? "MESSENGER__RTC__BACKGROUNDS" : "MESSENGER__RTC__AVATAR_SDK_PRESETS");
                    graphQlQueryParamSet.A06("thumbnail_shape", "SQUARE");
                    C9EF c9ef2 = this.A00;
                    graphQlQueryParamSet.A06("after", c9ef2 != null ? c9ef2.A0t(-77796550) : null);
                    if (this instanceof C193739Ck) {
                        graphQlQueryParamSet.A03("includeAvatarTransparentThumbnail");
                    }
                    C84793wt c84793wt = (C84793wt) c92s.ACR();
                    c84793wt.A0C(jLongValue);
                    c84793wt.A0B(jLongValue);
                    if (c8i5 == C8I5.A02) {
                        c84793wt.A0A(0);
                    }
                    C0M4 c0m4 = this.A04.A00;
                    C92X c92x = (C92X) c0m4.get();
                    C92X.A00(c92x);
                    AnonymousClass469 anonymousClass469 = c92x.A00;
                    if (anonymousClass469 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C2AC c2acA00 = C2AA.A00(new EL1(C1918492b.A00, 0), anonymousClass469.submit(new C90V(fbUserSession, c84793wt, 0)), C1E5.A01);
                    this.A01 = true;
                    C187268rU c187268rU = new C187268rU(new C43769Kkr(this, 43), 2);
                    C92X c92x2 = (C92X) c0m4.get();
                    C92X.A00(c92x2);
                    Executor executor = c92x2.A02;
                    if (executor == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C2AH c2ahA02 = C2AA.A02(c187268rU, c2acA00, executor);
                    C190848yh c190848yh = new C190848yh(0, function12, function1, this);
                    C92X c92x3 = (C92X) c0m4.get();
                    C92X.A00(c92x3);
                    Executor executor2 = c92x3.A01;
                    if (executor2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C1E6.A0E(c190848yh, c2ahA02, executor2);
                }
            }
        }
    }
}
