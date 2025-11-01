package p000X;

import android.widget.EdgeEffect;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.gestures.ScrollingLogic;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TYi */
/* loaded from: classes11.dex */
public final class C58586TYi implements U7K {
    public final /* synthetic */ ScrollingLogic A00;

    public C58586TYi(ScrollingLogic scrollingLogic) {
        this.A00 = scrollingLogic;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0269  */
    @Override // p000X.U7K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long CuB(long j, int i) {
        float f;
        float f2;
        boolean z;
        boolean zA1O;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        EdgeEffect edgeEffect3;
        EdgeEffect edgeEffect4;
        EdgeEffect edgeEffect5;
        EdgeEffect edgeEffect6;
        boolean z2;
        float fA04;
        boolean z3;
        float fA02;
        EdgeEffect edgeEffectA04;
        float fA00;
        EdgeEffect edgeEffectA02;
        ScrollingLogic scrollingLogic = this.A00;
        scrollingLogic.A00 = i;
        U7J u7j = scrollingLogic.A01;
        if (u7j == null || !(scrollingLogic.A06.Adq() || scrollingLogic.A06.Adp())) {
            return ScrollingLogic.A00(scrollingLogic.A05, scrollingLogic, i, j);
        }
        int i2 = scrollingLogic.A00;
        Function1 function1 = scrollingLogic.A0A;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = (AndroidEdgeEffectOverscrollEffect) u7j;
        if (TMv.A01(androidEdgeEffectOverscrollEffect.A00)) {
            return ((C58570TUn) function1.invoke(new C58570TUn(j))).A00;
        }
        if (!androidEdgeEffectOverscrollEffect.A03) {
            TNH tnh = androidEdgeEffectOverscrollEffect.A04;
            if (TNH.A01(tnh.A05)) {
                AndroidEdgeEffectOverscrollEffect.A01(androidEdgeEffectOverscrollEffect, 0L);
            }
            if (TNH.A01(tnh.A07)) {
                AndroidEdgeEffectOverscrollEffect.A02(androidEdgeEffectOverscrollEffect, 0L);
            }
            if (TNH.A01(tnh.A09)) {
                AndroidEdgeEffectOverscrollEffect.A03(androidEdgeEffectOverscrollEffect, 0L);
            }
            if (TNH.A01(tnh.A03)) {
                AndroidEdgeEffectOverscrollEffect.A00(androidEdgeEffectOverscrollEffect, 0L);
            }
            androidEdgeEffectOverscrollEffect.A03 = true;
        }
        AbstractC57346Slm abstractC57346Slm = AbstractC57346Slm.$redex_init_class;
        float f3 = i2 == 2 ? 4.0f : 1.0f;
        long jA00 = C58570TUn.A00(f3, j);
        float fA042 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        if (fA042 != 0.0f) {
            TNH tnh2 = androidEdgeEffectOverscrollEffect.A04;
            if (!TNH.A01(tnh2.A09) || fA042 >= 0.0f) {
                if (TNH.A01(tnh2.A03) && fA042 > 0.0f) {
                    fA00 = AndroidEdgeEffectOverscrollEffect.A00(androidEdgeEffectOverscrollEffect, jA00);
                    if (!TNH.A01(tnh2.A03)) {
                        edgeEffectA02 = tnh2.A02();
                        edgeEffectA02.finish();
                    }
                    f = fA00 != AbstractC56224RyX.A04(jA00, KeyPairVersion.UINT32MAX) ? fA042 : fA00 / f3;
                }
                f = 0.0f;
            } else {
                fA00 = AndroidEdgeEffectOverscrollEffect.A03(androidEdgeEffectOverscrollEffect, jA00);
                if (!TNH.A01(tnh2.A09)) {
                    edgeEffectA02 = tnh2.A05();
                    edgeEffectA02.finish();
                }
                if (fA00 != AbstractC56224RyX.A04(jA00, KeyPairVersion.UINT32MAX)) {
                }
            }
        } else {
            f = 0.0f;
        }
        float fA01 = AbstractC36439HSu.A01(j);
        if (fA01 != 0.0f) {
            TNH tnh3 = androidEdgeEffectOverscrollEffect.A04;
            if (!TNH.A01(tnh3.A05) || fA01 >= 0.0f) {
                if (TNH.A01(tnh3.A07) && fA01 > 0.0f) {
                    fA02 = AndroidEdgeEffectOverscrollEffect.A02(androidEdgeEffectOverscrollEffect, jA00);
                    if (!TNH.A01(tnh3.A07)) {
                        edgeEffectA04 = tnh3.A04();
                        edgeEffectA04.finish();
                    }
                    f2 = fA02 != AbstractC36439HSu.A01(jA00) ? fA01 : fA02 / f3;
                }
                f2 = 0.0f;
            } else {
                fA02 = AndroidEdgeEffectOverscrollEffect.A01(androidEdgeEffectOverscrollEffect, jA00);
                if (!TNH.A01(tnh3.A05)) {
                    edgeEffectA04 = tnh3.A03();
                    edgeEffectA04.finish();
                }
                if (fA02 != AbstractC36439HSu.A01(jA00)) {
                }
            }
        } else {
            f2 = 0.0f;
        }
        long jA0S = AbstractC56226RyZ.A0S(f2, f);
        if (jA0S != 0) {
            androidEdgeEffectOverscrollEffect.A05.D60(C0Es.A00);
        }
        long jA01 = C58570TUn.A01(j, jA0S);
        long j2 = ((C58570TUn) function1.invoke(new C58570TUn(jA01))).A00;
        long jA012 = C58570TUn.A01(jA01, j2);
        if ((AbstractC36439HSu.A01(jA01) != 0.0f || AbstractC56224RyX.A04(jA01, KeyPairVersion.UINT32MAX) != 0.0f) && (AbstractC36439HSu.A01(j2) != 0.0f || AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX) != 0.0f)) {
            TNH tnh4 = androidEdgeEffectOverscrollEffect.A04;
            if (TNH.A01(tnh4.A05) || TNH.A01(tnh4.A09) || TNH.A01(tnh4.A07) || TNH.A01(tnh4.A03)) {
                AndroidEdgeEffectOverscrollEffect.A04(androidEdgeEffectOverscrollEffect);
            }
        }
        if (i2 == 1) {
            float fA012 = AbstractC36439HSu.A01(jA012);
            if (fA012 > 0.5f) {
                AndroidEdgeEffectOverscrollEffect.A01(androidEdgeEffectOverscrollEffect, jA012);
            } else if (fA012 < -0.5f) {
                AndroidEdgeEffectOverscrollEffect.A02(androidEdgeEffectOverscrollEffect, jA012);
            } else {
                z2 = false;
                fA04 = AbstractC56224RyX.A04(jA012, KeyPairVersion.UINT32MAX);
                if (fA04 <= 0.5f) {
                    AndroidEdgeEffectOverscrollEffect.A03(androidEdgeEffectOverscrollEffect, jA012);
                } else if (fA04 < -0.5f) {
                    AndroidEdgeEffectOverscrollEffect.A00(androidEdgeEffectOverscrollEffect, jA012);
                } else {
                    z3 = false;
                    z = !z2 || z3;
                }
                z3 = true;
                if (z2) {
                }
            }
            z2 = true;
            fA04 = AbstractC56224RyX.A04(jA012, KeyPairVersion.UINT32MAX);
            if (fA04 <= 0.5f) {
            }
            z3 = true;
            if (z2) {
            }
        }
        if (jA01 != 0) {
            TNH tnh5 = androidEdgeEffectOverscrollEffect.A04;
            EdgeEffect edgeEffect7 = tnh5.A05;
            if (!(edgeEffect7 == null ? false : AbstractC56225RyY.A1O(edgeEffect7)) || fA01 >= 0.0f) {
                zA1O = false;
                edgeEffect = tnh5.A07;
                if (edgeEffect != null && AbstractC56225RyY.A1O(edgeEffect) && fA01 > 0.0f) {
                    TV2.A03(tnh5.A04(), fA01);
                    zA1O = !zA1O || ((edgeEffect6 = tnh5.A07) != null && AbstractC56225RyY.A1O(edgeEffect6));
                }
                edgeEffect2 = tnh5.A09;
                if (edgeEffect2 != null && AbstractC56225RyY.A1O(edgeEffect2) && fA042 < 0.0f) {
                    TV2.A03(tnh5.A05(), fA042);
                    zA1O = !zA1O || ((edgeEffect5 = tnh5.A09) != null && AbstractC56225RyY.A1O(edgeEffect5));
                }
                edgeEffect3 = tnh5.A03;
                if (edgeEffect3 == null && AbstractC56225RyY.A1O(edgeEffect3) && fA042 > 0.0f) {
                    TV2.A03(tnh5.A02(), fA042);
                    if (zA1O || ((edgeEffect4 = tnh5.A03) != null && AbstractC56225RyY.A1O(edgeEffect4))) {
                    }
                } else if (zA1O) {
                }
            } else {
                TV2.A03(tnh5.A03(), fA01);
                EdgeEffect edgeEffect8 = tnh5.A05;
                if (edgeEffect8 != null) {
                    zA1O = AbstractC56225RyY.A1O(edgeEffect8);
                }
                edgeEffect = tnh5.A07;
                if (edgeEffect != null) {
                    TV2.A03(tnh5.A04(), fA01);
                    if (zA1O) {
                    }
                }
                edgeEffect2 = tnh5.A09;
                if (edgeEffect2 != null) {
                    TV2.A03(tnh5.A05(), fA042);
                    if (zA1O) {
                    }
                }
                edgeEffect3 = tnh5.A03;
                if (edgeEffect3 == null) {
                    if (zA1O) {
                    }
                }
            }
        } else if (z) {
            androidEdgeEffectOverscrollEffect.A05.D60(C0Es.A00);
        }
        return C58570TUn.A02(jA0S, j2);
    }
}
