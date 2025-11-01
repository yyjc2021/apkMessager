package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC57391SmV;
import p000X.AbstractC57763Sul;
import p000X.AbstractC58634Ta7;
import p000X.AnonymousClass001;
import p000X.C09670Ly;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C58566TSu;
import p000X.C58614TZn;
import p000X.C58679Tar;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60178UCi;
import p000X.S6O;
import p000X.S72;
import p000X.S73;
import p000X.TCs;
import p000X.TMv;
import p000X.TNH;
import p000X.TSS;
import p000X.TV2;
import p000X.U0P;
import p000X.U6A;
import p000X.U7J;
import p000X.UBB;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class AndroidEdgeEffectOverscrollEffect implements U7J {
    public long A00;
    public long A01;
    public long A02 = 9205357640488583168L;
    public boolean A03;
    public final TNH A04;
    public final MutableState A05;
    public final U6A A06;
    public final SuspendingPointerInputModifierNode A07;
    public final InterfaceC60178UCi A08;

    public AndroidEdgeEffectOverscrollEffect(Context context, UBB ubb, InterfaceC60178UCi interfaceC60178UCi, long j) {
        U6A s73;
        this.A08 = interfaceC60178UCi;
        int iA01 = TSS.A01(j);
        TNH tnh = new TNH();
        tnh.A02 = context;
        tnh.A00 = iA01;
        tnh.A01 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = tnh;
        this.A05 = AbstractC58634Ta7.A02(C58614TZn.A00, C0Es.A00, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        this.A00 = 0L;
        this.A01 = -1L;
        C58679Tar c58679Tar = new C58679Tar(this, 0);
        TCs tCs = AbstractC57763Sul.A00;
        S6O s6o = new S6O(c58679Tar, null);
        this.A07 = s6o;
        if (Build.VERSION.SDK_INT >= 31) {
            s73 = new S73(this, tnh, s6o);
        } else {
            S72 s72 = new S72();
            s72.A00 = this;
            s72.A01 = tnh;
            s72.A02 = ubb;
            s72.A0F(s6o);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            s73 = s72;
        }
        this.A06 = s73;
    }

    public static final float A00(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, long j) {
        float fA00 = AbstractC36440HSv.A00(androidEdgeEffectOverscrollEffect.A05());
        float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        float fA042 = fA04 / AbstractC56224RyX.A04(androidEdgeEffectOverscrollEffect.A00, KeyPairVersion.UINT32MAX);
        EdgeEffect edgeEffectA02 = androidEdgeEffectOverscrollEffect.A04.A02();
        return TV2.A00(edgeEffectA02) == 0.0f ? (-TV2.A01(edgeEffectA02, -fA042, 1.0f - fA00)) * AbstractC56224RyX.A04(androidEdgeEffectOverscrollEffect.A00, KeyPairVersion.UINT32MAX) : fA04;
    }

    public static final float A01(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, long j) {
        float fA03 = AbstractC56224RyX.A03(androidEdgeEffectOverscrollEffect.A05());
        float fA01 = AbstractC36439HSu.A01(j);
        float fA012 = fA01 / AbstractC36439HSu.A01(androidEdgeEffectOverscrollEffect.A00);
        EdgeEffect edgeEffectA03 = androidEdgeEffectOverscrollEffect.A04.A03();
        return TV2.A00(edgeEffectA03) == 0.0f ? TV2.A01(edgeEffectA03, fA012, 1.0f - fA03) * AbstractC36439HSu.A01(androidEdgeEffectOverscrollEffect.A00) : fA01;
    }

    public static final float A02(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, long j) {
        float fA03 = AbstractC56224RyX.A03(androidEdgeEffectOverscrollEffect.A05());
        float fA01 = AbstractC36439HSu.A01(j);
        float fA012 = fA01 / AbstractC36439HSu.A01(androidEdgeEffectOverscrollEffect.A00);
        EdgeEffect edgeEffectA04 = androidEdgeEffectOverscrollEffect.A04.A04();
        return TV2.A00(edgeEffectA04) == 0.0f ? (-TV2.A01(edgeEffectA04, -fA012, fA03)) * AbstractC36439HSu.A01(androidEdgeEffectOverscrollEffect.A00) : fA01;
    }

    public static final float A03(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, long j) {
        float fA00 = AbstractC36440HSv.A00(androidEdgeEffectOverscrollEffect.A05());
        float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        float fA042 = fA04 / AbstractC56224RyX.A04(androidEdgeEffectOverscrollEffect.A00, KeyPairVersion.UINT32MAX);
        EdgeEffect edgeEffectA05 = androidEdgeEffectOverscrollEffect.A04.A05();
        return TV2.A00(edgeEffectA05) == 0.0f ? TV2.A01(edgeEffectA05, fA042, fA00) * AbstractC56224RyX.A04(androidEdgeEffectOverscrollEffect.A00, KeyPairVersion.UINT32MAX) : fA04;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect) {
        boolean zA1O;
        TNH tnh = androidEdgeEffectOverscrollEffect.A04;
        EdgeEffect edgeEffect = tnh.A09;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zA1O = AbstractC56225RyY.A1O(edgeEffect);
        } else {
            zA1O = false;
        }
        EdgeEffect edgeEffect2 = tnh.A03;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            if (edgeEffect2.isFinished()) {
                boolean z = zA1O;
                zA1O = false;
                if (z) {
                    zA1O = true;
                }
            }
        }
        EdgeEffect edgeEffect3 = tnh.A05;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            if (edgeEffect3.isFinished()) {
                boolean z2 = zA1O;
                zA1O = false;
                if (z2) {
                    zA1O = true;
                }
            }
        }
        EdgeEffect edgeEffect4 = tnh.A07;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished()) {
                if (!zA1O) {
                    return;
                }
            }
        }
        androidEdgeEffectOverscrollEffect.A05.D60(C0Es.A00);
    }

    public final long A05() {
        long jA00 = this.A02;
        if ((9223372034707292159L & jA00) == 9205357640488583168L) {
            jA00 = AbstractC57391SmV.A00(this.A00);
        }
        float fA01 = AbstractC36439HSu.A01(jA00);
        long j = this.A00;
        return AbstractC56226RyZ.A0T(fA01 / AbstractC36439HSu.A01(j), AbstractC56224RyX.A04(jA00, KeyPairVersion.UINT32MAX) / AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX));
    }

    public final void A06(long j) {
        long j2 = this.A00;
        boolean zA1O = AnonymousClass001.A1O((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)));
        boolean zA1O2 = AnonymousClass001.A1O((j > j2 ? 1 : (j == j2 ? 0 : -1)));
        this.A00 = j;
        if (!zA1O2) {
            TNH tnh = this.A04;
            long jA0Q = AbstractC56225RyY.A0Q(C09670Ly.A01(AbstractC36439HSu.A01(j)), C09670Ly.A01(AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX)));
            tnh.A01 = jA0Q;
            EdgeEffect edgeEffect = tnh.A09;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jA0Q >> 32), (int) (jA0Q & KeyPairVersion.UINT32MAX));
            }
            EdgeEffect edgeEffect2 = tnh.A03;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jA0Q >> 32), (int) (jA0Q & KeyPairVersion.UINT32MAX));
            }
            EdgeEffect edgeEffect3 = tnh.A05;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jA0Q & KeyPairVersion.UINT32MAX), (int) (jA0Q >> 32));
            }
            EdgeEffect edgeEffect4 = tnh.A07;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jA0Q & KeyPairVersion.UINT32MAX), (int) (jA0Q >> 32));
            }
            EdgeEffect edgeEffect5 = tnh.A0A;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jA0Q >> 32), (int) (jA0Q & KeyPairVersion.UINT32MAX));
            }
            EdgeEffect edgeEffect6 = tnh.A04;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jA0Q >> 32), (int) (jA0Q & KeyPairVersion.UINT32MAX));
            }
            EdgeEffect edgeEffect7 = tnh.A06;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jA0Q & KeyPairVersion.UINT32MAX), (int) (jA0Q >> 32));
            }
            EdgeEffect edgeEffect8 = tnh.A08;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (KeyPairVersion.UINT32MAX & jA0Q), (int) (jA0Q >> 32));
            }
        }
        if (zA1O || zA1O2) {
            return;
        }
        A04(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0169  */
    @Override // p000X.U7J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A9I(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, long j) {
        U0P u0p;
        float fA05;
        float fA052;
        long jA01;
        float fA00;
        EdgeEffect edgeEffectA04;
        int iA01;
        float fA03;
        EdgeEffect edgeEffectA02;
        int iA012;
        if (U0P.A00(0, interfaceC09350Kg)) {
            u0p = (U0P) interfaceC09350Kg;
            int i = u0p.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0p.A00 = i - Integer.MIN_VALUE;
            } else {
                u0p = new U0P(this, interfaceC09350Kg, 0);
            }
        }
        Object objInvoke = u0p.A02;
        Object obj = C0AY.A02;
        int i2 = u0p.A00;
        if (i2 == 0) {
            C0AX.A01(objInvoke);
            if (TMv.A01(this.A00)) {
                Object c58566TSu = new C58566TSu(j);
                u0p.A00 = 1;
                if (function2.invoke(c58566TSu, u0p) == obj) {
                    return obj;
                }
            } else {
                TNH tnh = this.A04;
                if (TNH.A01(tnh.A05)) {
                    float fA01 = AbstractC36439HSu.A01(j);
                    if (fA01 < 0.0f) {
                        fA05 = TV2.A00.A05(tnh.A03(), this.A08, fA01, AbstractC36439HSu.A01(this.A00));
                    } else if (TNH.A01(tnh.A07)) {
                        float fA012 = AbstractC36439HSu.A01(j);
                        if (fA012 > 0.0f) {
                            fA05 = -TV2.A00.A05(tnh.A04(), this.A08, -fA012, AbstractC36439HSu.A01(this.A00));
                        } else {
                            fA05 = 0.0f;
                        }
                    }
                    if (TNH.A01(tnh.A09)) {
                        float fA032 = AbstractC56224RyX.A03(j);
                        if (fA032 < 0.0f) {
                            fA052 = TV2.A00.A05(tnh.A05(), this.A08, fA032, AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, this.A00));
                        } else if (TNH.A01(tnh.A03)) {
                            float fA033 = AbstractC56224RyX.A03(j);
                            if (fA033 > 0.0f) {
                                fA052 = -TV2.A00.A05(tnh.A02(), this.A08, -fA033, AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, this.A00));
                            } else {
                                fA052 = 0.0f;
                            }
                        }
                        long jA0Q = AbstractC56226RyZ.A0Q(fA05, fA052);
                        if (jA0Q != 0) {
                            this.A05.D60(C0Es.A00);
                        }
                        jA01 = C58566TSu.A01(j, jA0Q);
                        Object c58566TSu2 = new C58566TSu(jA01);
                        u0p.A01 = jA01;
                        u0p.A00 = 2;
                        objInvoke = function2.invoke(c58566TSu2, u0p);
                        if (objInvoke == obj) {
                            return obj;
                        }
                        long jA012 = C58566TSu.A01(jA01, ((C58566TSu) objInvoke).A00);
                        this.A03 = false;
                        fA00 = AbstractC36440HSv.A00(jA012);
                        if (fA00 <= 0.0f) {
                        }
                        TV2.A04(edgeEffectA04, iA01);
                        fA03 = AbstractC56224RyX.A03(jA012);
                        if (fA03 > 0.0f) {
                        }
                        TV2.A04(edgeEffectA02, iA012);
                        A04(this);
                    }
                }
            }
        } else if (i2 == 1) {
            C0AX.A01(objInvoke);
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            jA01 = u0p.A01;
            C0AX.A01(objInvoke);
            long jA0122 = C58566TSu.A01(jA01, ((C58566TSu) objInvoke).A00);
            this.A03 = false;
            fA00 = AbstractC36440HSv.A00(jA0122);
            if (fA00 <= 0.0f) {
                edgeEffectA04 = this.A04.A03();
                iA01 = C09670Ly.A01(fA00);
            } else {
                if (fA00 < 0.0f) {
                    edgeEffectA04 = this.A04.A04();
                    iA01 = -C09670Ly.A01(fA00);
                }
                fA03 = AbstractC56224RyX.A03(jA0122);
                if (fA03 > 0.0f) {
                    edgeEffectA02 = this.A04.A05();
                    iA012 = C09670Ly.A01(fA03);
                } else {
                    if (fA03 < 0.0f) {
                        edgeEffectA02 = this.A04.A02();
                        iA012 = -C09670Ly.A01(fA03);
                    }
                    A04(this);
                }
                TV2.A04(edgeEffectA02, iA012);
                A04(this);
            }
            TV2.A04(edgeEffectA04, iA01);
            fA03 = AbstractC56224RyX.A03(jA0122);
            if (fA03 > 0.0f) {
            }
            TV2.A04(edgeEffectA02, iA012);
            A04(this);
        }
        return C0Es.A00;
    }
}
