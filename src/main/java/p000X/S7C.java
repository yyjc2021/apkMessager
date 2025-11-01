package p000X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class S7C extends AbstractC56446S6v implements InterfaceC60153UAx, UCI, InterfaceC21919Acd {
    public float A00;
    public C57317SlG A02;
    public UB7 A03;
    public GraphicsLayer A04;
    public GraphicsLayer A05;
    public InterfaceC60141UAh A06;
    public S7C A07;
    public S7C A08;
    public InterfaceC60142UAi A09;
    public InterfaceC60178UCi A0A;
    public Function1 A0B;
    public Function2 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public C56375S3u A0H;
    public C58404TDj A0I;
    public EnumC56738STv A0J;
    public final C58734Tbl A0K;
    public static final Function1 A0R = U2T.A00;
    public static final Function1 A0P = U2S.A00;
    public static final C58654TaR A0M = new C58654TaR();
    public static final C58404TDj A0Q = new C58404TDj();
    public static final float[] A0S = TST.A03();
    public static final UAV A0N = new C58723Tba();
    public static final UAV A0O = new C58724Tbb();
    public float A0G = 0.8f;
    public long A01 = 0;
    public final Function0 A0L = new C56252Rz4(this, 13);

    public S7C(C58734Tbl c58734Tbl) {
        this.A0K = c58734Tbl;
        this.A0A = c58734Tbl.A0H;
        this.A0J = c58734Tbl.A0I;
    }

    public static final long A05(float f, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(f) << 32);
    }

    private final long A06(long j) {
        return AbstractC56226RyZ.A0T(Math.max(0.0f, (AbstractC36439HSu.A01(j) - A0T()) / 2.0f), Math.max(0.0f, (AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) - A0S()) / 2.0f));
    }

    public static long A07(S7C s7c, long j) {
        long j2 = s7c.A01;
        long jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) - ((int) (j2 >> 32)), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) - ((int) (j2 & KeyPairVersion.UINT32MAX)));
        InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
        if (interfaceC60142UAi != null) {
            C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
            float[] fArrA02 = C58725Tbc.A02(c58725Tbc);
            if (fArrA02 == null) {
                return 9187343241974906880L;
            }
            if (!c58725Tbc.A09) {
                return TST.A00(fArrA02, jA0S);
            }
        }
        return jA0S;
    }

    public static long A08(S7C s7c, long j) {
        InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
        if (interfaceC60142UAi != null) {
            C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
            C58725Tbc.A00(c58725Tbc);
            float[] fArr = c58725Tbc.A0J;
            if (!c58725Tbc.A09) {
                j = TST.A00(fArr, j);
            }
        }
        long j2 = s7c.A01;
        return AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) + ((int) (j2 >> 32)), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) + ((int) (j2 & KeyPairVersion.UINT32MAX)));
    }

    private final long A09(S7C s7c, long j) {
        if (s7c == this) {
            return j;
        }
        S7C s7c2 = this.A08;
        return (s7c2 == null || C24750yX.areEqual(s7c, s7c2)) ? A07(this, j) : A07(this, s7c2.A09(s7c, j));
    }

    private final AbstractC58722TbZ A0A(int i) {
        C56375S3u c56375S3u = TVb.A00;
        AbstractC58722TbZ abstractC58722TbZ = A0h().A04;
        if (abstractC58722TbZ != null) {
            for (AbstractC58722TbZ abstractC58722TbZA0C = A0C(this, false); abstractC58722TbZA0C != null && (abstractC58722TbZA0C.A00 & i) != 0; abstractC58722TbZA0C = abstractC58722TbZA0C.A02) {
                if ((abstractC58722TbZA0C.A01 & i) != 0) {
                    return abstractC58722TbZA0C;
                }
                if (abstractC58722TbZA0C == abstractC58722TbZ) {
                    break;
                }
            }
        }
        return null;
    }

    public static AbstractC58722TbZ A0B(C56374S3t c56374S3t, U6A u6a, UAV uav, long j) {
        c56374S3t.A00(j);
        int iAS2 = uav.AS2();
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) u6a).A03.A02;
        if (abstractC58722TbZ != null && (abstractC58722TbZ.A00 & iAS2) != 0) {
            do {
                int i = abstractC58722TbZ.A01;
                if ((i & 2) != 0) {
                    break;
                }
                if ((i & iAS2) != 0) {
                    return abstractC58722TbZ;
                }
                abstractC58722TbZ = abstractC58722TbZ.A02;
            } while (abstractC58722TbZ != null);
        }
        return null;
    }

    public static final AbstractC58722TbZ A0C(S7C s7c, boolean z) {
        AbstractC58722TbZ abstractC58722TbZA0h;
        TV7 tv7 = s7c.A0K.A0a;
        if (tv7.A09 == s7c) {
            return tv7.A03;
        }
        S7C s7c2 = s7c.A08;
        if (!z) {
            if (s7c2 != null) {
                return s7c2.A0h();
            }
            return null;
        }
        if (s7c2 == null || (abstractC58722TbZA0h = s7c2.A0h()) == null) {
            return null;
        }
        return abstractC58722TbZA0h.A02;
    }

    private final void A0D(AbstractC58722TbZ abstractC58722TbZ, C59767TxJ c59767TxJ, UAV uav, float f, int i, long j, boolean z) {
        if (abstractC58722TbZ == null) {
            A0s(c59767TxJ, uav, i, j, z);
            return;
        }
        int i2 = c59767TxJ.A00;
        A0K(c59767TxJ, abstractC58722TbZ, i2 + 1, c59767TxJ.size());
        A0F(A0B(c59767TxJ.A01, abstractC58722TbZ, uav, A05(f, z, false)), c59767TxJ, uav, this, f, i, j, z, true);
        c59767TxJ.A00 = i2;
    }

    private final void A0E(AbstractC58722TbZ abstractC58722TbZ, C59767TxJ c59767TxJ, UAV uav, int i, long j, boolean z) {
        if (abstractC58722TbZ == null) {
            A0s(c59767TxJ, uav, i, j, z);
            return;
        }
        int i2 = c59767TxJ.A00;
        A0K(c59767TxJ, abstractC58722TbZ, i2 + 1, c59767TxJ.size());
        A0E(A0B(c59767TxJ.A01, abstractC58722TbZ, uav, A05(-1.0f, z, false)), c59767TxJ, uav, i, j, z);
        c59767TxJ.A00 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0131 A[PHI: r6
      0x0131: PHI (r6v9 X.TxW) = (r6v1 X.TxW), (r6v1 X.TxW), (r6v11 X.TxW) binds: [B:158:0x0106, B:160:0x010a, B:170:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0139 A[EDGE_INSN: B:222:0x0139->B:175:0x0139 BREAK  A[LOOP:1: B:127:0x0028->B:225:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[LOOP:1: B:127:0x0028->B:225:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0F(AbstractC58722TbZ abstractC58722TbZ, C59767TxJ c59767TxJ, UAV uav, S7C s7c, float f, int i, long j, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (abstractC58722TbZ == null) {
            s7c.A0s(c59767TxJ, uav, i, j, z);
            return;
        }
        AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ;
        if (i == 3 || i == 4) {
            C59779TxW c59779TxWA0V = null;
            while (true) {
                if (abstractC58722TbZA00 instanceof InterfaceC60170UCa) {
                    long j2 = AbstractC57770Sus.A00;
                    float fA00 = AbstractC36440HSv.A00(j);
                    EnumC56738STv enumC56738STv = s7c.A0K.A0I;
                    EnumC56738STv enumC56738STv2 = EnumC56738STv.A02;
                    if (fA00 >= (-(((int) (j2 >> (enumC56738STv == enumC56738STv2 ? (char) 0 : (char) 30))) & 32767))) {
                        if (fA00 < s7c.A0T() + (((int) (j2 >> (enumC56738STv == enumC56738STv2 ? (char) 30 : (char) 0))) & 32767)) {
                            float fA03 = AbstractC56224RyX.A03(j);
                            if (fA03 < (-(((int) (j2 >> 15)) & 32767)) || fA03 >= s7c.A0S() + (((int) (j2 >> 45)) & 32767)) {
                                break;
                            }
                            i2 = c59767TxJ.A00;
                            if (i2 != c59767TxJ.size() - 1) {
                                long jA00 = C59767TxJ.A00(c59767TxJ);
                                i2 = c59767TxJ.A00;
                                if ((jA00 & 2) != 0) {
                                    int size = c59767TxJ.size();
                                    int i6 = size - 1;
                                    c59767TxJ.A00 = i6;
                                    A0K(c59767TxJ, abstractC58722TbZ, i6 + 1, size);
                                    A0F(A0B(c59767TxJ.A01, abstractC58722TbZ, uav, A05(0.0f, z, true)), c59767TxJ, uav, s7c, f, i, j, z, z2);
                                    c59767TxJ.A00 = i6;
                                    if (AbstractC36440HSv.A00(C59767TxJ.A00(c59767TxJ)) < 0.0f) {
                                        i3 = i2 + 1;
                                        i4 = c59767TxJ.A00;
                                    }
                                } else {
                                    if (AbstractC36440HSv.A00(jA00) <= 0.0f) {
                                        return;
                                    }
                                    A0K(c59767TxJ, abstractC58722TbZ, i2 + 1, c59767TxJ.size());
                                    A0F(A0B(c59767TxJ.A01, abstractC58722TbZ, uav, A05(0.0f, z, true)), c59767TxJ, uav, s7c, f, i, j, z, z2);
                                }
                            } else {
                                A0K(c59767TxJ, abstractC58722TbZ, i2 + 1, c59767TxJ.size());
                                A0F(A0B(c59767TxJ.A01, abstractC58722TbZ, uav, A05(0.0f, z, true)), c59767TxJ, uav, s7c, f, i, j, z, z2);
                            }
                        }
                    }
                } else if ((abstractC58722TbZA00.A01 & 16) == 0 || !(abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                    abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                    if (abstractC58722TbZA00 != null) {
                        break;
                    }
                } else {
                    int i7 = 0;
                    for (AbstractC58722TbZ abstractC58722TbZ2 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
                        if ((abstractC58722TbZ2.A01 & 16) != 0) {
                            i7++;
                            if (i7 == 1) {
                                abstractC58722TbZA00 = abstractC58722TbZ2;
                            } else {
                                c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                c59779TxWA0V.A0E(abstractC58722TbZ2);
                            }
                        }
                    }
                    if (i7 == 1) {
                    }
                    if (abstractC58722TbZA00 != null) {
                    }
                }
            }
            if (!z2) {
                s7c.A0D(abstractC58722TbZ, c59767TxJ, uav, f, i, j, z);
                return;
            }
            if (!uav.BUR(abstractC58722TbZ)) {
                int iAS2 = uav.AS2();
                AbstractC58722TbZ abstractC58722TbZ3 = abstractC58722TbZ.A03.A02;
                AbstractC58722TbZ abstractC58722TbZ4 = null;
                if (abstractC58722TbZ3 != null && (abstractC58722TbZ3.A00 & iAS2) != 0) {
                    while (true) {
                        int i8 = abstractC58722TbZ3.A01;
                        if ((i8 & 2) != 0) {
                            break;
                        }
                        if ((i8 & iAS2) != 0) {
                            abstractC58722TbZ4 = abstractC58722TbZ3;
                            break;
                        } else {
                            abstractC58722TbZ3 = abstractC58722TbZ3.A02;
                            if (abstractC58722TbZ3 == null) {
                                break;
                            }
                        }
                    }
                }
                A0F(abstractC58722TbZ4, c59767TxJ, uav, s7c, f, i, j, z, false);
                return;
            }
            int i9 = c59767TxJ.A00;
            int size2 = c59767TxJ.size();
            if (i9 == size2 - 1) {
                int i10 = i9 + 1;
                C59767TxJ.A01(c59767TxJ, i10, size2);
                c59767TxJ.A00++;
                C56376S3v c56376S3v = c59767TxJ.A02;
                c56376S3v.A06(abstractC58722TbZ);
                C56374S3t c56374S3t = c59767TxJ.A01;
                A0F(A0B(c56374S3t, abstractC58722TbZ, uav, A05(f, z, false)), c59767TxJ, uav, s7c, f, i, j, z, false);
                c59767TxJ.A00 = i9;
                if (i10 == c59767TxJ.size() - 1 || (C59767TxJ.A00(c59767TxJ) & 2) != 0) {
                    int i11 = c59767TxJ.A00 + 1;
                    c56376S3v.A03(i11);
                    if (i11 < 0 || i11 >= (i5 = c56374S3t.A00)) {
                        THX.A01("Index must be between 0 and size");
                        throw C0RU.createAndThrow();
                    }
                    long[] jArr = c56374S3t.A01;
                    if (i11 != i5 - 1) {
                        int i12 = i11 + 1;
                        System.arraycopy(jArr, i12, jArr, i11, i5 - i12);
                    }
                    c56374S3t.A00--;
                    return;
                }
                return;
            }
            long jA002 = C59767TxJ.A00(c59767TxJ);
            i2 = c59767TxJ.A00;
            int size3 = c59767TxJ.size();
            int i13 = size3 - 1;
            c59767TxJ.A00 = i13;
            A0K(c59767TxJ, abstractC58722TbZ, i13 + 1, size3);
            A0F(A0B(c59767TxJ.A01, abstractC58722TbZ, uav, A05(f, z, false)), c59767TxJ, uav, s7c, f, i, j, z, false);
            c59767TxJ.A00 = i13;
            long jA003 = C59767TxJ.A00(c59767TxJ);
            i4 = c59767TxJ.A00;
            i3 = i4 + 1;
            int size4 = c59767TxJ.size();
            if (i3 < size4 - 1 && AbstractC57406Smk.A00(jA002, jA003) > 0) {
                i3 = i2 + 1;
                size4 = i4 + 2;
                if (!AnonymousClass001.A1N(((jA003 & 2) > 0L ? 1 : ((jA003 & 2) == 0L ? 0 : -1)))) {
                    size4 = i4 + 1;
                }
            }
            C59767TxJ.A01(c59767TxJ, i3, size4);
        } else if (!z2) {
        }
        c59767TxJ.A00 = i2;
    }

    private final void A0G(C57317SlG c57317SlG, S7C s7c, boolean z) {
        if (s7c != this) {
            S7C s7c2 = this.A08;
            if (s7c2 != null) {
                s7c2.A0G(c57317SlG, s7c, z);
            }
            long j = this.A01;
            float f = (int) (j >> 32);
            c57317SlG.A01 -= f;
            c57317SlG.A02 -= f;
            float f2 = (int) (j & KeyPairVersion.UINT32MAX);
            c57317SlG.A03 -= f2;
            c57317SlG.A00 -= f2;
            InterfaceC60142UAi interfaceC60142UAi = this.A09;
            if (interfaceC60142UAi != null) {
                C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
                float[] fArrA02 = C58725Tbc.A02(c58725Tbc);
                if (!c58725Tbc.A09) {
                    if (fArrA02 == null) {
                        c57317SlG.A01 = 0.0f;
                        c57317SlG.A03 = 0.0f;
                        c57317SlG.A02 = 0.0f;
                        c57317SlG.A00 = 0.0f;
                    } else {
                        TST.A01(c57317SlG, fArrA02);
                    }
                }
                if (this.A0D && z) {
                    long j2 = ((TUX) this).A03;
                    c57317SlG.A00(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & KeyPairVersion.UINT32MAX));
                }
            }
        }
    }

    private final void A0H(C57317SlG c57317SlG, boolean z, boolean z2) {
        InterfaceC60142UAi interfaceC60142UAi = this.A09;
        if (interfaceC60142UAi != null) {
            if (this.A0D) {
                if (z2) {
                    long jDFD = this.A0A.DFD(this.A0K.A0G.B0b());
                    float fA01 = AbstractC36439HSu.A01(jDFD) / 2.0f;
                    float fA04 = AbstractC56224RyX.A04(jDFD, KeyPairVersion.UINT32MAX) / 2.0f;
                    long j = ((TUX) this).A03;
                    c57317SlG.A00(-fA01, -fA04, ((int) (j >> 32)) + fA01, ((int) (KeyPairVersion.UINT32MAX & j)) + fA04);
                } else if (z) {
                    long j2 = ((TUX) this).A03;
                    c57317SlG.A00(0.0f, 0.0f, (int) (j2 >> 32), (int) (KeyPairVersion.UINT32MAX & j2));
                }
                if (c57317SlG.A01()) {
                    return;
                }
            }
            C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
            C58725Tbc.A00(c58725Tbc);
            float[] fArr = c58725Tbc.A0J;
            if (!c58725Tbc.A09) {
                TST.A01(c57317SlG, fArr);
            }
        }
        long j3 = this.A01;
        float fA0A = AbstractC56224RyX.A0A(j3);
        c57317SlG.A01 += fA0A;
        c57317SlG.A02 += fA0A;
        float fA07 = AbstractC36437HSs.A07(j3);
        c57317SlG.A03 += fA07;
        c57317SlG.A00 += fA07;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void A0I(UB7 ub7, GraphicsLayer graphicsLayer, S7C s7c) {
        AbstractC56408S5c abstractC56408S5cA0A = s7c.A0A(4);
        if (abstractC56408S5cA0A == 0) {
            s7c.A0p(ub7, graphicsLayer);
            return;
        }
        C58668Taf c58668Taf = ((AndroidComposeView) TIq.A00(s7c.A0K)).A0h;
        long jA00 = AbstractC57430Sn9.A00(((TUX) s7c).A03);
        C59779TxW c59779TxWA0V = null;
        do {
            if (abstractC56408S5cA0A instanceof UCW) {
                C58668Taf.A00(ub7, graphicsLayer, (UCW) abstractC56408S5cA0A, c58668Taf, s7c, jA00);
            } else if ((abstractC56408S5cA0A.A01 & 4) != 0 && (abstractC56408S5cA0A instanceof AbstractC56408S5c)) {
                AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5cA0A.A00;
                int i = 0;
                abstractC56408S5cA0A = abstractC56408S5cA0A;
                while (abstractC58722TbZ != null) {
                    if ((abstractC58722TbZ.A01 & 4) != 0) {
                        i++;
                        if (i == 1) {
                            abstractC56408S5cA0A = abstractC58722TbZ;
                        } else {
                            c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                            abstractC56408S5cA0A = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0A);
                            c59779TxWA0V.A0E(abstractC58722TbZ);
                        }
                    }
                    abstractC58722TbZ = abstractC58722TbZ.A02;
                    abstractC56408S5cA0A = abstractC56408S5cA0A;
                }
                if (i == 1) {
                }
            }
            abstractC56408S5cA0A = TVU.A00(c59779TxWA0V);
        } while (abstractC56408S5cA0A != 0);
    }

    public static final void A0J(GraphicsLayer graphicsLayer, S7C s7c, Function1 function1, float f, long j) {
        if (graphicsLayer == null) {
            if (s7c.A05 != null) {
                s7c.A05 = null;
                s7c.A0u(null, false);
            }
            s7c.A0u(function1, false);
        } else {
            if (function1 != null) {
                throw AnonymousClass001.A0L("both ways to create layers shouldn't be used together");
            }
            if (s7c.A05 != graphicsLayer) {
                s7c.A05 = null;
                s7c.A0u(null, false);
                s7c.A05 = graphicsLayer;
            }
            if (s7c.A09 == null) {
                C58734Tbl c58734Tbl = s7c.A0K;
                UCE uceA00 = TIq.A00(c58734Tbl);
                Function2 c22476AmG = s7c.A0C;
                if (c22476AmG == null) {
                    c22476AmG = new C22476AmG(2, s7c, new C56252Rz4(s7c, 12));
                    s7c.A0C = c22476AmG;
                }
                Function0 function0 = s7c.A0L;
                C58725Tbc c58725Tbc = new C58725Tbc(null, graphicsLayer, (AndroidComposeView) uceA00, function0, c22476AmG);
                c58725Tbc.Cs8(((TUX) s7c).A03);
                c58725Tbc.Bkc(j);
                s7c.A09 = c58725Tbc;
                c58734Tbl.A0M = true;
                function0.invoke();
            }
        }
        if (s7c.A01 != j) {
            C58734Tbl c58734Tbl2 = s7c.A0K;
            TIq.A00(c58734Tbl2).DLD(-4.0f);
            s7c.A01 = j;
            c58734Tbl2.A0Y.A06.A0Z();
            InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
            if (interfaceC60142UAi != null) {
                interfaceC60142UAi.Bkc(j);
            } else {
                S7C s7c2 = s7c.A08;
                if (s7c2 != null) {
                    s7c2.A0l();
                }
            }
            c58734Tbl2.A0O();
            AbstractC56446S6v.A04(s7c);
            UCE uce = c58734Tbl2.A0F;
            if (uce != null) {
                uce.CBU(c58734Tbl2);
            }
        }
        s7c.A00 = f;
        if (!((AbstractC56446S6v) s7c).A04) {
            s7c.A0e(s7c.A0b());
        }
        C58734Tbl c58734Tbl3 = s7c.A0K;
        if (s7c == c58734Tbl3.A0a.A09) {
            ((AndroidComposeView) TIq.A00(c58734Tbl3)).A0w.A08(c58734Tbl3, !c58734Tbl3.A0Y.A06.A0U);
        }
    }

    public static void A0K(C59767TxJ c59767TxJ, Object obj, int i, int i2) {
        C59767TxJ.A01(c59767TxJ, i, i2);
        c59767TxJ.A00++;
        c59767TxJ.A02.A06(obj);
    }

    public static final boolean A0L(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fA00 = AbstractC36440HSv.A00(j);
        float fA03 = AbstractC56224RyX.A03(j);
        return ((f5 * f5) / (fA00 * fA00)) + ((f6 * f6) / (fA03 * fA03)) <= 1.0f;
    }

    public static final boolean A0M(UBQ ubq, float f, float f2) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        Path pathA0W = AbstractC36435HSq.A0W();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            throw AnonymousClass001.A0P("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = new RectF();
        rectF.set(f3, f4, f5, f6);
        pathA0W.addRect(rectF, Path.Direction.CCW);
        Path pathA0W2 = AbstractC36435HSq.A0W();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Path.Op op = Path.Op.INTERSECT;
        if (!(ubq instanceof C58657TaU)) {
            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Path");
        }
        pathA0W2.op(((C58657TaU) ubq).A00, pathA0W, op);
        boolean zIsEmpty = pathA0W2.isEmpty();
        pathA0W2.reset();
        pathA0W.reset();
        return !zIsEmpty;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0N(S7C s7c, boolean z) {
        boolean z2;
        UCE uce;
        boolean z3 = false;
        if (s7c.A05 == null) {
            InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
            if (interfaceC60142UAi != null) {
                Function1 function1 = s7c.A0B;
                if (function1 == null) {
                    throw AnonymousClass001.A0P("updateLayerParameters requires a non-null layerBlock");
                }
                C58654TaR c58654TaR = A0M;
                c58654TaR.D4H(1.0f);
                c58654TaR.D4I(1.0f);
                c58654TaR.Cw7(1.0f);
                if (c58654TaR.A04 != 0.0f) {
                    c58654TaR.A06 |= 32;
                    c58654TaR.A04 = 0.0f;
                }
                long j = AbstractC57759Suh.A00;
                c58654TaR.CwA(j);
                c58654TaR.D4r(j);
                if (c58654TaR.A01 != 8.0f) {
                    c58654TaR.A06 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    c58654TaR.A01 = 8.0f;
                }
                c58654TaR.D5m(TGS.A01);
                c58654TaR.D4Z(AbstractC57760Sui.A00);
                c58654TaR.CxM(false);
                if (c58654TaR.A05 != 3) {
                    c58654TaR.A06 |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                    c58654TaR.A05 = 3;
                }
                c58654TaR.A08 = 9205357640488583168L;
                c58654TaR.A0B = null;
                c58654TaR.A06 = 0;
                C58734Tbl c58734Tbl = s7c.A0K;
                c58654TaR.A0D = c58734Tbl.A0H;
                c58654TaR.A0E = c58734Tbl.A0I;
                c58654TaR.A08 = AbstractC57430Sn9.A00(((TUX) s7c).A03);
                ((AndroidComposeView) TIq.A00(c58734Tbl)).A0j.A00(s7c, new C56252Rz4(function1, 14), A0R);
                C58404TDj c58404TDj = s7c.A0I;
                if (c58404TDj == null) {
                    c58404TDj = new C58404TDj();
                    s7c.A0I = c58404TDj;
                }
                C58404TDj c58404TDj2 = A0Q;
                c58404TDj2.A04 = c58404TDj.A04;
                c58404TDj2.A05 = c58404TDj.A05;
                c58404TDj2.A06 = c58404TDj.A06;
                c58404TDj2.A07 = c58404TDj.A07;
                c58404TDj2.A01 = c58404TDj.A01;
                c58404TDj2.A02 = c58404TDj.A02;
                c58404TDj2.A03 = c58404TDj.A03;
                c58404TDj2.A00 = c58404TDj.A00;
                c58404TDj2.A08 = c58404TDj.A08;
                c58404TDj.A04 = c58654TaR.A02;
                c58404TDj.A05 = c58654TaR.A03;
                c58404TDj.A06 = 0.0f;
                c58404TDj.A07 = 0.0f;
                c58404TDj.A01 = 0.0f;
                c58404TDj.A02 = 0.0f;
                c58404TDj.A03 = 0.0f;
                c58404TDj.A00 = c58654TaR.A01;
                c58404TDj.A08 = c58654TaR.A0A;
                interfaceC60142UAi.DIL(c58654TaR);
                boolean z4 = s7c.A0D;
                boolean z5 = c58654TaR.A0F;
                s7c.A0D = z5;
                s7c.A0G = c58654TaR.A00;
                if (c58404TDj2.A04 == c58404TDj.A04 && c58404TDj2.A05 == c58404TDj.A05 && c58404TDj2.A06 == c58404TDj.A06 && c58404TDj2.A07 == c58404TDj.A07 && c58404TDj2.A01 == c58404TDj.A01 && c58404TDj2.A02 == c58404TDj.A02 && c58404TDj2.A03 == c58404TDj.A03 && c58404TDj2.A00 == c58404TDj.A00) {
                    z2 = true;
                    if (c58404TDj2.A08 != c58404TDj.A08) {
                    }
                    z3 = !z2;
                    if (z) {
                        uce.CBU(c58734Tbl);
                    }
                } else {
                    z2 = false;
                    z3 = !z2;
                    if (z && ((!z2 || z4 != z5) && (uce = c58734Tbl.A0F) != null)) {
                        uce.CBU(c58734Tbl);
                    }
                }
            } else if (s7c.A0B != null) {
                AbstractC58463THh.A01("null layer with a non-null layerBlock");
                throw C0RU.createAndThrow();
            }
        }
        return z3;
    }

    private final float A0f(long j, long j2) {
        float fA0T = A0T();
        if (fA0T < AbstractC36439HSu.A01(j2) || A0S() < AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX)) {
            long jA06 = A06(j2);
            float fA01 = AbstractC36439HSu.A01(jA06);
            float fA04 = AbstractC56224RyX.A04(jA06, KeyPairVersion.UINT32MAX);
            float fA012 = AbstractC36439HSu.A01(j);
            float fMax = Math.max(0.0f, fA012 < 0.0f ? -fA012 : fA012 - fA0T);
            float fA042 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
            long jA0T = AbstractC56226RyZ.A0T(fMax, Math.max(0.0f, fA042 < 0.0f ? -fA042 : fA042 - A0S()));
            if (fA01 > 0.0f || fA04 > 0.0f) {
                float fA013 = AbstractC36439HSu.A01(jA0T);
                if (fA013 <= fA01) {
                    float fA043 = AbstractC56224RyX.A04(jA0T, KeyPairVersion.UINT32MAX);
                    if (fA043 <= fA04) {
                        return (fA013 * fA013) + (fA043 * fA043);
                    }
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v6, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v9 */
    private void A0s(C59767TxJ c59767TxJ, UAV uav, int i, long j, boolean z) {
        boolean z2 = z;
        if (!(this instanceof S80)) {
            S7C s7c = this.A07;
            if (s7c != null) {
                s7c.A0t(c59767TxJ, uav, i, A07(s7c, j), z2);
                return;
            }
            return;
        }
        C58734Tbl c58734Tbl = this.A0K;
        if (uav.D7x(c58734Tbl)) {
            if (!A0w(j)) {
                if (i != 1 || (Float.floatToRawIntBits(A0f(j, this.A0A.DFD(c58734Tbl.A0G.B0b()))) & Integer.MAX_VALUE) >= 2139095040) {
                    return;
                } else {
                    z2 = false;
                }
            }
            int i2 = c59767TxJ.A00;
            C59779TxW c59779TxWA0D = c58734Tbl.A0D();
            Object[] objArr = c59779TxWA0D.A01;
            loop0: for (int i3 = c59779TxWA0D.A00 - 1; i3 >= 0; i3--) {
                C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i3];
                if (c58734Tbl2.A0Y.A06.A0L) {
                    uav.AF1(c59767TxJ, c58734Tbl2, i, j, z2);
                    long jA00 = C59767TxJ.A00(c59767TxJ);
                    if (AbstractC36440HSv.A00(jA00) < 0.0f && (jA00 & 1) != 0 && (jA00 & 2) == 0) {
                        S7C s7c2 = c58734Tbl2.A0a.A09;
                        C56375S3u c56375S3u = TVb.A00;
                        AbstractC58722TbZ abstractC58722TbZA0C = A0C(s7c2, false);
                        if (abstractC58722TbZA0C == null || !abstractC58722TbZA0C.A09) {
                            break;
                        }
                        AbstractC58722TbZ abstractC58722TbZ = abstractC58722TbZA0C.A03;
                        if (!abstractC58722TbZ.A09) {
                            AbstractC58463THh.A01("visitLocalDescendants called on an unattached node");
                            throw C0RU.createAndThrow();
                        }
                        if ((abstractC58722TbZ.A00 & 16) == 0) {
                            break;
                        }
                        do {
                            if ((abstractC58722TbZ.A01 & 16) != 0) {
                                C59779TxW c59779TxWA0V = null;
                                AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ;
                                do {
                                    if (abstractC56408S5cA0W instanceof InterfaceC60170UCa) {
                                        if (((InterfaceC60170UCa) abstractC56408S5cA0W).D7G()) {
                                            c59767TxJ.A00 = c59767TxJ.size() - 1;
                                        }
                                    } else if ((abstractC56408S5cA0W.A01 & 16) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                        AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA0W.A00;
                                        int i4 = 0;
                                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                                        while (abstractC58722TbZ2 != null) {
                                            if ((abstractC58722TbZ2.A01 & 16) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    abstractC56408S5cA0W = abstractC58722TbZ2;
                                                } else {
                                                    c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                                    abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                                    c59779TxWA0V.A0E(abstractC58722TbZ2);
                                                }
                                            }
                                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                                } while (abstractC56408S5cA0W != 0);
                            }
                            abstractC58722TbZ = abstractC58722TbZ.A02;
                        } while (abstractC58722TbZ != null);
                    }
                }
            }
            c59767TxJ.A00 = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0w(long j) {
        boolean zA0M;
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        InterfaceC60142UAi interfaceC60142UAi = this.A09;
        if (interfaceC60142UAi != null && this.A0D) {
            float fA01 = AbstractC36439HSu.A01(j);
            float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
            GraphicsLayer graphicsLayer = ((C58725Tbc) interfaceC60142UAi).A04;
            if (graphicsLayer.A0J) {
                AbstractC57225SjC abstractC57225SjCA04 = graphicsLayer.A04();
                if (abstractC57225SjCA04 instanceof S6R) {
                    TNO tno = ((S6R) abstractC57225SjCA04).A00;
                    if (tno.A01 > fA01 || fA01 >= tno.A02 || tno.A03 > fA04 || fA04 >= tno.A00) {
                        return false;
                    }
                } else {
                    if (abstractC57225SjCA04 instanceof S6S) {
                        TN6 tn6 = ((S6S) abstractC57225SjCA04).A00;
                        float f = tn6.A01;
                        if (fA01 < f) {
                            return false;
                        }
                        float f2 = tn6.A02;
                        if (fA01 >= f2) {
                            return false;
                        }
                        float f3 = tn6.A03;
                        if (fA04 < f3) {
                            return false;
                        }
                        float f4 = tn6.A00;
                        if (fA04 >= f4) {
                            return false;
                        }
                        long j2 = tn6.A06;
                        float fA012 = AbstractC36439HSu.A01(j2);
                        long j3 = tn6.A07;
                        float fA013 = AbstractC36439HSu.A01(j3);
                        float f5 = f2 - f;
                        if (fA012 + fA013 <= f5) {
                            long j4 = tn6.A04;
                            float fA014 = AbstractC36439HSu.A01(j4);
                            long j5 = tn6.A05;
                            float fA015 = AbstractC36439HSu.A01(j5);
                            if (fA014 + fA015 <= f5) {
                                float fA042 = AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX);
                                float fA043 = AbstractC56224RyX.A04(j4, KeyPairVersion.UINT32MAX);
                                float f6 = f4 - f3;
                                if (fA042 + fA043 <= f6) {
                                    float fA044 = AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX);
                                    float fA045 = AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, j5);
                                    if (fA044 + fA045 <= f6) {
                                        float f7 = fA012 + f;
                                        float f8 = fA042 + f3;
                                        float f9 = f2 - fA013;
                                        float f10 = fA044 + f3;
                                        float f11 = f2 - fA015;
                                        float f12 = f4 - fA045;
                                        float f13 = f4 - fA043;
                                        float f14 = fA014 + f;
                                        if (fA01 < f7 && fA04 < f8) {
                                            zA0M = A0L(fA01, fA04, f7, f8, j2);
                                        } else if (fA01 < f14 && fA04 > f13) {
                                            zA0M = A0L(fA01, fA04, f14, f13, j4);
                                        } else if (fA01 > f9 && fA04 < f10) {
                                            zA0M = A0L(fA01, fA04, f9, f10, j3);
                                        } else if (fA01 > f11 && fA04 > f12) {
                                            zA0M = A0L(fA01, fA04, f11, f12, j5);
                                        }
                                    } else {
                                        C58657TaU c58657TaUA00 = C58657TaU.A00();
                                        c58657TaUA00.A7T(tn6);
                                        zA0M = A0M(c58657TaUA00, fA01, fA04);
                                    }
                                }
                            }
                        }
                    } else {
                        if (!(abstractC57225SjCA04 instanceof S6Q)) {
                            throw C18N.A16();
                        }
                        zA0M = A0M(((S6Q) abstractC57225SjCA04).A00, fA01, fA04);
                    }
                    if (!zA0M) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // p000X.TUX
    public void A0W(GraphicsLayer graphicsLayer, float f, long j) {
        A0J(graphicsLayer, this, null, f, j);
    }

    @Override // p000X.TUX
    public void A0X(Function1 function1, float f, long j) {
        A0J(null, this, function1, f, j);
    }

    public long A0g(InterfaceC60153UAx interfaceC60153UAx, long j) {
        if (interfaceC60153UAx instanceof C58688Tb0) {
            C58688Tb0 c58688Tb0 = (C58688Tb0) interfaceC60153UAx;
            c58688Tb0.A00.A05.A0K.A0Y.A01();
            return c58688Tb0.A02(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        C24750yX.A0K(interfaceC60153UAx, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        S7C s7c = (S7C) interfaceC60153UAx;
        s7c.A0K.A0Y.A01();
        S7C s7cA0k = A0k(s7c);
        while (s7c != s7cA0k) {
            j = A08(s7c, j);
            s7c = s7c.A08;
            C24750yX.A0F(s7c);
        }
        return A09(s7cA0k, j);
    }

    public AbstractC58722TbZ A0h() {
        return this instanceof S81 ? ((AbstractC58722TbZ) ((S81) this).A01).A03 : ((S80) this).A01;
    }

    public final TNO A0i() {
        if (A0h().A09) {
            InterfaceC60153UAx interfaceC60153UAxA01 = AbstractC58464THi.A01(this);
            C57317SlG c57317SlG = this.A02;
            if (c57317SlG == null) {
                c57317SlG = new C57317SlG();
                c57317SlG.A01 = 0.0f;
                c57317SlG.A03 = 0.0f;
                c57317SlG.A02 = 0.0f;
                c57317SlG.A00 = 0.0f;
                this.A02 = c57317SlG;
            }
            long jA06 = A06(this.A0A.DFD(this.A0K.A0G.B0b()));
            float fA00 = AbstractC36440HSv.A00(jA06);
            c57317SlG.A01 = -fA00;
            float fA03 = AbstractC56224RyX.A03(jA06);
            c57317SlG.A03 = -fA03;
            c57317SlG.A02 = A0T() + fA00;
            c57317SlG.A00 = A0S() + fA03;
            S7C s7c = this;
            while (s7c != interfaceC60153UAxA01) {
                s7c.A0H(c57317SlG, false, true);
                if (!c57317SlG.A01()) {
                    s7c = s7c.A08;
                    C24750yX.A0F(s7c);
                }
            }
            return new TNO(c57317SlG.A01, c57317SlG.A03, c57317SlG.A02, c57317SlG.A00);
        }
        return TNO.A04;
    }

    public S7F A0j() {
        return this instanceof S81 ? ((S81) this).A02 : ((S80) this).A00;
    }

    public final S7C A0k(S7C s7c) {
        C58734Tbl c58734Tbl = s7c.A0K;
        C58734Tbl c58734TblA0F = c58734Tbl;
        C58734Tbl c58734Tbl2 = this.A0K;
        C58734Tbl c58734TblA0F2 = c58734Tbl2;
        if (c58734Tbl == c58734Tbl2) {
            AbstractC58722TbZ abstractC58722TbZA0h = s7c.A0h();
            AbstractC58722TbZ abstractC58722TbZ = A0h().A03;
            if (!abstractC58722TbZ.A09) {
                AbstractC58463THh.A01("visitLocalAncestors called on an unattached node");
                throw C0RU.createAndThrow();
            }
            while (true) {
                abstractC58722TbZ = abstractC58722TbZ.A04;
                if (abstractC58722TbZ == null) {
                    break;
                }
                if ((abstractC58722TbZ.A01 & 2) != 0 && abstractC58722TbZ == abstractC58722TbZA0h) {
                    break;
                }
            }
            return s7c;
        }
        while (c58734TblA0F.A00 > c58734Tbl2.A00) {
            c58734TblA0F = c58734TblA0F.A0F();
            C24750yX.A0F(c58734TblA0F);
        }
        while (c58734TblA0F2.A00 > c58734TblA0F.A00) {
            c58734TblA0F2 = c58734TblA0F2.A0F();
            C24750yX.A0F(c58734TblA0F2);
        }
        while (c58734TblA0F != c58734TblA0F2) {
            c58734TblA0F = c58734TblA0F.A0F();
            c58734TblA0F2 = c58734TblA0F2.A0F();
            if (c58734TblA0F == null || c58734TblA0F2 == null) {
                throw AnonymousClass001.A0L("layouts are not part of the same hierarchy");
            }
        }
        if (c58734TblA0F2 != c58734Tbl2) {
            if (c58734TblA0F != c58734Tbl) {
                return c58734TblA0F.A0a.A05;
            }
            return s7c;
        }
        return this;
    }

    public void A0l() {
        InterfaceC60142UAi interfaceC60142UAi = this.A09;
        if (interfaceC60142UAi != null) {
            interfaceC60142UAi.invalidate();
            return;
        }
        S7C s7c = this.A08;
        if (s7c != null) {
            s7c.A0l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x007c A[LOOP:1: B:79:0x003a->B:102:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x007d A[EDGE_INSN: B:115:0x007d->B:103:0x007d BREAK  A[LOOP:1: B:79:0x003a->B:102:0x007c], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0m() {
        AbstractC58722TbZ abstractC58722TbZA00;
        C56375S3u c56375S3u = TVb.A00;
        AbstractC58722TbZ abstractC58722TbZA0C = A0C(this, true);
        if (abstractC58722TbZA0C == null || (abstractC58722TbZA0C.A03.A00 & 128) == 0) {
            return;
        }
        Snapshot snapshotA02 = TUt.A02();
        Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
        Snapshot snapshotA03 = TUt.A03(snapshotA02);
        try {
            AbstractC58722TbZ abstractC58722TbZA0h = A0h();
            for (AbstractC58722TbZ abstractC58722TbZA0C2 = A0C(this, true); abstractC58722TbZA0C2 != null; abstractC58722TbZA0C2 = abstractC58722TbZA0C2.A02) {
                if ((abstractC58722TbZA0C2.A00 & 128) == 0) {
                    break;
                }
                if ((abstractC58722TbZA0C2.A01 & 128) != 0) {
                    C59779TxW c59779TxWA01 = null;
                    AbstractC56408S5c abstractC56408S5c = abstractC58722TbZA0C2;
                    while (true) {
                        if (abstractC56408S5c instanceof UCX) {
                            ((UCX) abstractC56408S5c).COx(((TUX) this).A03);
                        } else if ((abstractC56408S5c.A01 & 128) != 0 && (abstractC56408S5c instanceof AbstractC56408S5c)) {
                            AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5c.A00;
                            int i = 0;
                            abstractC58722TbZA00 = abstractC56408S5c;
                            c59779TxWA01 = c59779TxWA01;
                            while (abstractC58722TbZ != null) {
                                if ((abstractC58722TbZ.A01 & 128) != 0) {
                                    i++;
                                    c59779TxWA01 = c59779TxWA01;
                                    if (i == 1) {
                                        abstractC58722TbZA00 = abstractC58722TbZ;
                                    } else {
                                        if (c59779TxWA01 == null) {
                                            c59779TxWA01 = C59779TxW.A01();
                                        }
                                        if (abstractC58722TbZA00 != null) {
                                            c59779TxWA01.A0E(abstractC58722TbZA00);
                                            abstractC58722TbZA00 = null;
                                        }
                                        c59779TxWA01.A0E(abstractC58722TbZ);
                                    }
                                }
                                abstractC58722TbZ = abstractC58722TbZ.A02;
                                abstractC58722TbZA00 = abstractC58722TbZA00;
                                c59779TxWA01 = c59779TxWA01;
                            }
                            if (i != 1) {
                            }
                            if (abstractC58722TbZA00 != null) {
                                break;
                            }
                            abstractC56408S5c = abstractC58722TbZA00;
                            c59779TxWA01 = c59779TxWA01;
                        }
                        abstractC58722TbZA00 = TVU.A00(c59779TxWA01);
                        if (abstractC58722TbZA00 != null) {
                        }
                    }
                }
                if (abstractC58722TbZA0C2 == abstractC58722TbZA0h) {
                    break;
                }
            }
        } finally {
            TUt.A06(snapshotA02, snapshotA03, function1A07);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void A0n() {
        C56375S3u c56375S3u = TVb.A00;
        AbstractC58722TbZ abstractC58722TbZA0h = A0h();
        for (AbstractC58722TbZ abstractC58722TbZA0C = A0C(this, true); abstractC58722TbZA0C != null && (abstractC58722TbZA0C.A00 & 128) != 0; abstractC58722TbZA0C = abstractC58722TbZA0C.A02) {
            if ((abstractC58722TbZA0C.A01 & 128) != 0) {
                C59779TxW c59779TxWA0V = null;
                AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZA0C;
                do {
                    if (abstractC56408S5cA0W instanceof UCX) {
                        ((UCX) abstractC56408S5cA0W).CKD(this);
                    } else if ((abstractC56408S5cA0W.A01 & 128) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                        AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5cA0W.A00;
                        int i = 0;
                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                        while (abstractC58722TbZ != null) {
                            if ((abstractC58722TbZ.A01 & 128) != 0) {
                                i++;
                                if (i == 1) {
                                    abstractC56408S5cA0W = abstractC58722TbZ;
                                } else {
                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                    abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                    c59779TxWA0V.A0E(abstractC58722TbZ);
                                }
                            }
                            abstractC58722TbZ = abstractC58722TbZ.A02;
                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                        }
                        if (i == 1) {
                        }
                    }
                    abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                } while (abstractC56408S5cA0W != 0);
            }
            if (abstractC58722TbZA0C == abstractC58722TbZA0h) {
                return;
            }
        }
    }

    public final void A0o() {
        if (this.A09 != null) {
            if (this.A05 != null) {
                this.A05 = null;
            }
            A0u(null, false);
            this.A0K.A0d(false);
        }
    }

    public void A0p(UB7 ub7, GraphicsLayer graphicsLayer) {
        S7C s7c;
        if (this instanceof S81) {
            S7C s7c2 = this.A07;
            C24750yX.A0F(s7c2);
            s7c2.A0q(ub7, graphicsLayer);
            if (!TIq.A00(this.A0K).BE6() || (s7c = this.A07) == null) {
                return;
            }
            if (((TUX) this).A03 == ((TUX) s7c).A03 && s7c.A01 == 0) {
                return;
            }
            ub7.APn(S81.A03, 0.5f, 0.5f, AbstractC56224RyX.A0A(r0) - 0.5f, AbstractC36437HSs.A07(r0) - 0.5f);
            return;
        }
        C58734Tbl c58734Tbl = this.A0K;
        UCE uceA00 = TIq.A00(c58734Tbl);
        C59779TxW c59779TxWA0D = c58734Tbl.A0D();
        Object[] objArr = c59779TxWA0D.A01;
        int i = c59779TxWA0D.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            if (c58734Tbl2.A0Y.A06.A0L) {
                c58734Tbl2.A0X(ub7, graphicsLayer);
            }
        }
        if (uceA00.BE6()) {
            U9C u9c = S80.A02;
            long j = ((TUX) this).A03;
            ub7.APn(u9c, 0.5f, 0.5f, AbstractC56224RyX.A0A(j) - 0.5f, AbstractC36437HSs.A07(j) - 0.5f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0q(UB7 ub7, GraphicsLayer graphicsLayer) {
        UBQ ubqA00;
        InterfaceC60142UAi interfaceC60142UAi = this.A09;
        if (interfaceC60142UAi == null) {
            long j = this.A01;
            float fA0A = AbstractC56224RyX.A0A(j);
            float fA07 = AbstractC36437HSs.A07(j);
            ub7.DFr(fA0A, fA07);
            A0I(ub7, graphicsLayer, this);
            ub7.DFr(-fA0A, -fA07);
            return;
        }
        C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
        c58725Tbc.DHu();
        GraphicsLayer graphicsLayer2 = c58725Tbc.A04;
        c58725Tbc.A07 = C18O.A1T((graphicsLayer2.A0E.BDU() > 0.0f ? 1 : (graphicsLayer2.A0E.BDU() == 0.0f ? 0 : -1)));
        C58666Tad c58666Tad = (C58666Tad) c58725Tbc.A0H.A03;
        c58666Tad.A02.A02.A01 = ub7;
        c58666Tad.A00 = graphicsLayer;
        if (graphicsLayer2.A0K) {
            return;
        }
        GraphicsLayer.A01(graphicsLayer2);
        if (!graphicsLayer2.A0E.Ar0()) {
            try {
                graphicsLayer2.A0E.ClN(graphicsLayer2, graphicsLayer2.A0F, graphicsLayer2.A0G, graphicsLayer2.A0H);
            } catch (Throwable unused) {
            }
        }
        boolean z = true;
        boolean z2 = false;
        if (graphicsLayer2.A0E.BDU() > 0.0f) {
            z2 = true;
            ub7.AQl();
        }
        Canvas canvasA00 = AbstractC58481TIl.A00(ub7);
        boolean zIsHardwareAccelerated = canvasA00.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j2 = graphicsLayer2.A06;
            float f = (int) (j2 >> 32);
            float f2 = (int) (j2 & KeyPairVersion.UINT32MAX);
            long j3 = graphicsLayer2.A05;
            float f3 = f + ((int) (j3 >> 32));
            float f4 = f2 + ((int) (j3 & KeyPairVersion.UINT32MAX));
            InterfaceC60154UBb interfaceC60154UBb = graphicsLayer2.A0E;
            float fAYi = interfaceC60154UBb.AYi();
            int iAbj = interfaceC60154UBb.Abj();
            if (fAYi < 1.0f || iAbj != 3) {
                U9C c58656TaT = graphicsLayer2.A09;
                if (c58656TaT == null) {
                    c58656TaT = new C58656TaT();
                    graphicsLayer2.A09 = c58656TaT;
                }
                c58656TaT.Cw7(fAYi);
                c58656TaT.Cwg(iAbj);
                C58656TaT c58656TaT2 = (C58656TaT) c58656TaT;
                c58656TaT2.A02 = null;
                c58656TaT2.A01.setColorFilter(null);
                canvasA00.saveLayer(f, f2, f3, f4, c58656TaT2.A01);
            } else {
                canvasA00.save();
            }
            canvasA00.translate(f, f2);
            canvasA00.concat(graphicsLayer2.A0E.ADB());
            if (graphicsLayer2.A0J) {
                ub7.CtZ();
                AbstractC57225SjC abstractC57225SjCA04 = graphicsLayer2.A04();
                if (abstractC57225SjCA04 instanceof S6R) {
                    TNO tno = ((S6R) abstractC57225SjCA04).A00;
                    ub7.AGA(tno.A01, tno.A03, tno.A02, tno.A00);
                } else {
                    if (abstractC57225SjCA04 instanceof S6S) {
                        ubqA00 = graphicsLayer2.A0B;
                        if (ubqA00 != null) {
                            ((C58657TaU) ubqA00).A00.rewind();
                        } else {
                            ubqA00 = C58657TaU.A00();
                            graphicsLayer2.A0B = ubqA00;
                        }
                        ubqA00.A7T(((S6S) abstractC57225SjCA04).A00);
                    } else {
                        if (!(abstractC57225SjCA04 instanceof S6Q)) {
                            throw C18N.A16();
                        }
                        ubqA00 = ((S6Q) abstractC57225SjCA04).A00;
                    }
                    ub7.AG9(ubqA00);
                }
            } else {
                z = false;
            }
        }
        if (graphicsLayer != null) {
            TDA tda = graphicsLayer.A0D;
            if (!tda.A04) {
                throw AnonymousClass001.A0L("Only add dependencies during a tracking");
            }
            C2JQ c2jq = tda.A00;
            if (c2jq != null) {
                c2jq.A0C(graphicsLayer2);
            } else if (tda.A02 != null) {
                C2JQ c2jq2 = C2JP.A00;
                C2JQ c2jqA04 = AbstractC56240Ryp.A04();
                GraphicsLayer graphicsLayer3 = tda.A02;
                C24750yX.A0F(graphicsLayer3);
                c2jqA04.A0C(graphicsLayer3);
                c2jqA04.A0C(graphicsLayer2);
                tda.A00 = c2jqA04;
                tda.A02 = null;
            } else {
                tda.A02 = graphicsLayer2;
            }
            if (tda.A01 != null) {
                if (!r0.A0D(graphicsLayer2)) {
                    graphicsLayer2.A01++;
                }
            } else if (tda.A03 == graphicsLayer2) {
                tda.A03 = null;
            }
        }
        if (AbstractC58481TIl.A00(ub7).isHardwareAccelerated()) {
            graphicsLayer2.A0E.APT(ub7);
        } else {
            C58667Tae c58667Tae = graphicsLayer2.A0C;
            if (c58667Tae == null) {
                c58667Tae = new C58667Tae();
                graphicsLayer2.A0C = c58667Tae;
            }
            InterfaceC60178UCi interfaceC60178UCi = graphicsLayer2.A0F;
            EnumC56738STv enumC56738STv = graphicsLayer2.A0G;
            long jA00 = AbstractC57430Sn9.A00(graphicsLayer2.A05);
            UBM ubm = c58667Tae.A03;
            C58666Tad c58666Tad2 = (C58666Tad) ubm;
            C58450TGl c58450TGl = c58666Tad2.A02.A02;
            InterfaceC60178UCi interfaceC60178UCi2 = c58450TGl.A02;
            EnumC56738STv enumC56738STv2 = c58450TGl.A03;
            UB7 ub72 = c58450TGl.A01;
            long j4 = c58450TGl.A00;
            GraphicsLayer graphicsLayer4 = c58666Tad2.A00;
            ubm.CyP(interfaceC60178UCi);
            UBM.A00(ub7, ubm, enumC56738STv, jA00);
            c58666Tad2.A00 = graphicsLayer2;
            ub7.CtZ();
            try {
                GraphicsLayer.A00(c58667Tae, graphicsLayer2);
            } finally {
                ub7.CsS();
                ubm.CyP(interfaceC60178UCi2);
                UBM.A00(ub72, ubm, enumC56738STv2, j4);
                c58666Tad2.A00 = graphicsLayer4;
            }
        }
        if (z) {
            ub7.CsS();
        }
        if (z2) {
            ub7.AOX();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA00.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.TbZ] */
    public void A0r(InterfaceC60141UAh interfaceC60141UAh) {
        S7C s7c;
        InterfaceC60141UAh interfaceC60141UAh2 = this.A06;
        if (interfaceC60141UAh != interfaceC60141UAh2) {
            this.A06 = interfaceC60141UAh;
            if (interfaceC60141UAh2 == null || interfaceC60141UAh.getWidth() != interfaceC60141UAh2.getWidth() || interfaceC60141UAh.getHeight() != interfaceC60141UAh2.getHeight()) {
                int width = interfaceC60141UAh.getWidth();
                int height = interfaceC60141UAh.getHeight();
                InterfaceC60142UAi interfaceC60142UAi = this.A09;
                if (interfaceC60142UAi != null) {
                    interfaceC60142UAi.Cs8(AbstractC56225RyY.A0P(width, height));
                } else if (this.A0K.A0Y.A06.A0L && (s7c = this.A08) != null) {
                    s7c.A0l();
                }
                A0U(AbstractC56225RyY.A0Q(width, height));
                if (this.A0B != null) {
                    A0N(this, false);
                }
                C56375S3u c56375S3u = TVb.A00;
                AbstractC58722TbZ abstractC58722TbZ = A0h().A04;
                if (abstractC58722TbZ != null) {
                    for (AbstractC58722TbZ abstractC58722TbZA0C = A0C(this, false); abstractC58722TbZA0C != null && (abstractC58722TbZA0C.A00 & 4) != 0; abstractC58722TbZA0C = abstractC58722TbZA0C.A02) {
                        if ((abstractC58722TbZA0C.A01 & 4) != 0) {
                            C59779TxW c59779TxWA0V = null;
                            AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZA0C;
                            do {
                                if (abstractC56408S5cA0W instanceof UCW) {
                                    ((UCW) abstractC56408S5cA0W).CDs();
                                } else if ((abstractC56408S5cA0W.A01 & 4) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                    AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA0W.A00;
                                    int i = 0;
                                    abstractC56408S5cA0W = abstractC56408S5cA0W;
                                    while (abstractC58722TbZ2 != null) {
                                        if ((abstractC58722TbZ2.A01 & 4) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC56408S5cA0W = abstractC58722TbZ2;
                                            } else {
                                                c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                                c59779TxWA0V.A0E(abstractC58722TbZ2);
                                            }
                                        }
                                        abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                            } while (abstractC56408S5cA0W != 0);
                        }
                        if (abstractC58722TbZA0C == abstractC58722TbZ) {
                            break;
                        }
                    }
                }
                C58734Tbl c58734Tbl = this.A0K;
                UCE uce = c58734Tbl.A0F;
                if (uce != null) {
                    uce.CBU(c58734Tbl);
                }
            }
            C56375S3u c56375S3u2 = this.A0H;
            if ((c56375S3u2 == null || c56375S3u2.A01 == 0) && interfaceC60141UAh.AYY().isEmpty()) {
                return;
            }
            C56375S3u c56375S3u3 = this.A0H;
            Map mapAYY = interfaceC60141UAh.AYY();
            if (c56375S3u3 != null && c56375S3u3.A01 == mapAYY.size()) {
                Object[] objArr = c56375S3u3.A04;
                int[] iArr = c56375S3u3.A02;
                long[] jArr = c56375S3u3.A03;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i2 = 0;
                loop0: while (true) {
                    long j = jArr[i2];
                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                        for (int i3 = 0; i3 < iA06; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i2 << 3) + i3;
                                Object obj = objArr[i4];
                                int i5 = iArr[i4];
                                Number numberA0m = C18N.A0m(obj, mapAYY);
                                if (numberA0m == null || numberA0m.intValue() != i5) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (iA06 != 8) {
                            return;
                        }
                    }
                    if (i2 == length) {
                        return;
                    } else {
                        i2++;
                    }
                }
            }
            this.A0K.A0Y.A06.A0B.A02();
            C56375S3u c56375S3uA02 = this.A0H;
            if (c56375S3uA02 == null) {
                C56375S3u c56375S3u4 = AbstractC57734SuI.A00;
                c56375S3uA02 = C56375S3u.A02();
                this.A0H = c56375S3uA02;
            }
            c56375S3uA02.A07();
            Iterator itA12 = AnonymousClass001.A12(mapAYY);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c56375S3uA02.A08(entryA13.getKey(), AnonymousClass001.A01(entryA13.getValue()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0t(C59767TxJ c59767TxJ, UAV uav, int i, long j, boolean z) {
        boolean z2;
        AbstractC58722TbZ abstractC58722TbZA0A = A0A(uav.AS2());
        if (!A0w(j)) {
            if (i == 1) {
                float fA0f = A0f(j, this.A0A.DFD(this.A0K.A0G.B0b()));
                int iFloatToRawIntBits = Float.floatToRawIntBits(fA0f);
                if ((iFloatToRawIntBits & Integer.MAX_VALUE) < 2139095040) {
                    if (c59767TxJ.A00 != c59767TxJ.size() - 1) {
                        if (AbstractC57406Smk.A00(C59767TxJ.A00(c59767TxJ), AbstractC56224RyX.A0I(iFloatToRawIntBits)) <= 0) {
                            return;
                        }
                    }
                    A0D(abstractC58722TbZA0A, c59767TxJ, uav, fA0f, i, j, false);
                    return;
                }
                return;
            }
            return;
        }
        if (abstractC58722TbZA0A == null) {
            A0s(c59767TxJ, uav, i, j, z);
            return;
        }
        float fA00 = AbstractC36440HSv.A00(j);
        float fA03 = AbstractC56224RyX.A03(j);
        if (fA00 >= 0.0f && fA03 >= 0.0f && fA00 < A0T() && fA03 < A0S()) {
            A0E(abstractC58722TbZA0A, c59767TxJ, uav, i, j, z);
            return;
        }
        float fA0f2 = i == 1 ? A0f(j, this.A0A.DFD(this.A0K.A0G.B0b())) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fA0f2) & Integer.MAX_VALUE) >= 2139095040) {
            z2 = false;
        } else {
            if (c59767TxJ.A00 != c59767TxJ.size() - 1) {
                if (AbstractC57406Smk.A00(C59767TxJ.A00(c59767TxJ), A05(fA0f2, z, false)) > 0) {
                }
            }
            z2 = true;
        }
        A0F(abstractC58722TbZA0A, c59767TxJ, uav, this, fA0f2, i, j, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0u(Function1 function1, boolean z) {
        boolean z2;
        InterfaceC60142UAi interfaceC60142UAi;
        UCE uce;
        ReferenceQueue referenceQueue;
        Object obj;
        String str;
        if (function1 == null || this.A05 == null) {
            C58734Tbl c58734Tbl = this.A0K;
            if (!z && this.A0B == function1 && C24750yX.areEqual(this.A0A, c58734Tbl.A0H)) {
                z2 = false;
                if (this.A0J != c58734Tbl.A0I) {
                }
                this.A0A = c58734Tbl.A0H;
                this.A0J = c58734Tbl.A0I;
                if (AnonymousClass001.A1S(c58734Tbl.A0F)) {
                }
                this.A0B = null;
                interfaceC60142UAi = this.A09;
                if (interfaceC60142UAi != null) {
                }
                this.A09 = null;
                this.A0E = false;
                return;
            }
            z2 = true;
            this.A0A = c58734Tbl.A0H;
            this.A0J = c58734Tbl.A0I;
            if (AnonymousClass001.A1S(c58734Tbl.A0F) || function1 == null) {
                this.A0B = null;
                interfaceC60142UAi = this.A09;
                if (interfaceC60142UAi != null) {
                    C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
                    C58725Tbc.A00(c58725Tbc);
                    if (!AbstractC57396Sma.A00(c58725Tbc.A0J)) {
                        c58734Tbl.A0O();
                    }
                    C58725Tbc c58725Tbc2 = (C58725Tbc) interfaceC60142UAi;
                    c58725Tbc2.A06 = null;
                    c58725Tbc2.A05 = null;
                    c58725Tbc2.A08 = true;
                    C58725Tbc.A01(c58725Tbc2, false);
                    U7e u7e = c58725Tbc2.A0G;
                    if (u7e != null) {
                        GraphicsLayer graphicsLayer = c58725Tbc2.A04;
                        synchronized (((C58653TaQ) u7e).A03) {
                            if (!graphicsLayer.A0K) {
                                graphicsLayer.A0K = true;
                                GraphicsLayer.A02(graphicsLayer);
                            }
                        }
                        AndroidComposeView androidComposeView = c58725Tbc2.A0I;
                        C58349TBb c58349TBb = androidComposeView.A0u;
                        while (true) {
                            referenceQueue = c58349TBb.A01;
                            Reference referencePoll = referenceQueue.poll();
                            if (referencePoll == null) {
                                break;
                            } else {
                                c58349TBb.A00.A0G(referencePoll);
                            }
                        }
                        c58349TBb.A00.A0E(new WeakReference(c58725Tbc2, referenceQueue));
                        androidComposeView.A0z.remove(c58725Tbc2);
                    }
                    c58734Tbl.A0M = true;
                    this.A0L.invoke();
                    if (A0h().A09 && c58734Tbl.A0Y.A06.A0L && (uce = c58734Tbl.A0F) != null) {
                        uce.CBU(c58734Tbl);
                    }
                }
                this.A09 = null;
                this.A0E = false;
                return;
            }
            this.A0B = function1;
            if (this.A09 != null) {
                if (z2 && A0N(this, true)) {
                    c58734Tbl.A0O();
                    ((AndroidComposeView) TIq.A00(c58734Tbl)).A0w.A06(c58734Tbl);
                    return;
                }
                return;
            }
            UCE uceA00 = TIq.A00(c58734Tbl);
            Function2 c22476AmG = this.A0C;
            if (c22476AmG == null) {
                c22476AmG = new C22476AmG(2, this, new C56252Rz4(this, 12));
                this.A0C = c22476AmG;
            }
            Function0 function0 = this.A0L;
            AndroidComposeView androidComposeView2 = (AndroidComposeView) uceA00;
            C58349TBb c58349TBb2 = androidComposeView2.A0u;
            while (true) {
                Reference referencePoll2 = c58349TBb2.A01.poll();
                if (referencePoll2 == null) {
                    break;
                } else {
                    c58349TBb2.A00.A0G(referencePoll2);
                }
            }
            while (true) {
                C59779TxW c59779TxW = c58349TBb2.A00;
                int i = c59779TxW.A00;
                if (i == 0) {
                    obj = null;
                    break;
                } else {
                    obj = ((Reference) c59779TxW.A06(i - 1)).get();
                    if (obj != null) {
                        break;
                    }
                }
            }
            InterfaceC60142UAi c58725Tbc3 = (InterfaceC60142UAi) obj;
            if (c58725Tbc3 != null) {
                C58725Tbc c58725Tbc4 = (C58725Tbc) c58725Tbc3;
                U7e u7e2 = c58725Tbc4.A0G;
                if (u7e2 == null) {
                    throw AnonymousClass001.A0P("currently reuse is only supported when we manage the layer lifecycle");
                }
                if (c58725Tbc4.A04.A0K) {
                    c58725Tbc4.A04 = u7e2.AKT();
                    c58725Tbc4.A08 = false;
                    c58725Tbc4.A06 = c22476AmG;
                    c58725Tbc4.A05 = function0;
                    c58725Tbc4.A0B = false;
                    c58725Tbc4.A0A = false;
                    c58725Tbc4.A09 = true;
                    TST.A02(c58725Tbc4.A0J);
                    float[] fArr = c58725Tbc4.A0C;
                    if (fArr != null) {
                        TST.A02(fArr);
                    }
                    c58725Tbc4.A02 = TGS.A01;
                    c58725Tbc4.A07 = false;
                    c58725Tbc4.A01 = 2147483647L | (2147483647L << 32);
                    c58725Tbc4.A03 = null;
                    c58725Tbc4.A00 = 0;
                } else {
                    str = "layer should have been released before reuse";
                }
            } else {
                U7e u7e3 = androidComposeView2.A0b;
                c58725Tbc3 = new C58725Tbc(u7e3, u7e3.AKT(), androidComposeView2, function0, c22476AmG);
            }
            c58725Tbc3.Cs8(((TUX) this).A03);
            c58725Tbc3.Bkc(this.A01);
            this.A09 = c58725Tbc3;
            A0N(this, true);
            c58734Tbl.A0M = true;
            function0.invoke();
            return;
        }
        str = "layerBlock can't be provided when explicitLayer is provided";
        throw AnonymousClass001.A0L(str);
    }

    public final boolean A0v() {
        if (this.A09 != null && this.A0G <= 0.0f) {
            return true;
        }
        S7C s7c = this.A08;
        if (s7c != null) {
            return s7c.A0v();
        }
        return false;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A0K.A0H.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A0K.A0H.ApI();
    }

    @Override // p000X.InterfaceC60176UCg
    public EnumC56738STv Avp() {
        return this.A0K.A0I;
    }

    @Override // p000X.InterfaceC60153UAx
    public final InterfaceC60153UAx B4U() {
        if (!A0h().A09) {
            AbstractC58463THh.A01("LayoutCoordinate operations are only valid when isAttached is true");
            throw C0RU.createAndThrow();
        }
        C58734Tbl c58734Tbl = this.A0K;
        c58734Tbl.A0Y.A01();
        return c58734Tbl.A0a.A09.A08;
    }

    @Override // p000X.InterfaceC60153UAx
    public final long BEH() {
        return ((TUX) this).A03;
    }

    @Override // p000X.InterfaceC60153UAx
    public boolean BVT() {
        return A0h().A09;
    }

    @Override // p000X.InterfaceC21919Acd
    public boolean BcT() {
        return (this.A09 == null || this.A0F || this.A0K.A0F == null) ? false : true;
    }

    @Override // p000X.InterfaceC60153UAx
    public TNO BeX(InterfaceC60153UAx interfaceC60153UAx, boolean z) {
        S7C s7c;
        C58688Tb0 c58688Tb0;
        String strA0e;
        if (!A0h().A09) {
            strA0e = "LayoutCoordinate operations are only valid when isAttached is true";
        } else {
            if (interfaceC60153UAx.BVT()) {
                if (!(interfaceC60153UAx instanceof C58688Tb0) || (c58688Tb0 = (C58688Tb0) interfaceC60153UAx) == null || (s7c = c58688Tb0.A00.A05) == null) {
                    s7c = (S7C) interfaceC60153UAx;
                }
                s7c.A0K.A0Y.A01();
                S7C s7cA0k = A0k(s7c);
                C57317SlG c57317SlG = this.A02;
                if (c57317SlG == null) {
                    c57317SlG = new C57317SlG();
                    c57317SlG.A01 = 0.0f;
                    c57317SlG.A03 = 0.0f;
                    c57317SlG.A02 = 0.0f;
                    c57317SlG.A00 = 0.0f;
                    this.A02 = c57317SlG;
                }
                c57317SlG.A01 = 0.0f;
                c57317SlG.A03 = 0.0f;
                long jBEH = interfaceC60153UAx.BEH();
                c57317SlG.A02 = AbstractC56224RyX.A0A(jBEH);
                c57317SlG.A00 = AbstractC36437HSs.A07(jBEH);
                while (s7c != s7cA0k) {
                    s7c.A0H(c57317SlG, z, false);
                    if (c57317SlG.A01()) {
                        return TNO.A04;
                    }
                    s7c = s7c.A08;
                    C24750yX.A0F(s7c);
                }
                A0G(c57317SlG, s7cA0k, z);
                return new TNO(c57317SlG.A01, c57317SlG.A03, c57317SlG.A02, c57317SlG.A00);
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("LayoutCoordinates ");
            sbA0k.append(interfaceC60153UAx);
            strA0e = AnonymousClass001.A0e(" is not attached!", sbA0k);
        }
        AbstractC58463THh.A01(strA0e);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60153UAx
    public long Bec(InterfaceC60153UAx interfaceC60153UAx, long j) {
        return A0g(interfaceC60153UAx, j);
    }

    @Override // p000X.InterfaceC60153UAx
    public long Bef(long j) {
        if (!A0h().A09) {
            AbstractC58463THh.A01("LayoutCoordinate operations are only valid when isAttached is true");
            throw C0RU.createAndThrow();
        }
        this.A0K.A0Y.A01();
        S7C s7c = this;
        do {
            j = A08(s7c, j);
            s7c = s7c.A08;
        } while (s7c != null);
        return j;
    }

    @Override // p000X.InterfaceC60153UAx
    public long Beg(long j) {
        if (A0h().A09) {
            return TIq.A00(this.A0K).Beg(Bef(j));
        }
        AbstractC58463THh.A01("LayoutCoordinate operations are only valid when isAttached is true");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60153UAx
    public long Beh(long j) {
        long jBef = Bef(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) TIq.A00(this.A0K);
        AndroidComposeView.A0D(androidComposeView);
        return TST.A00(androidComposeView.A11, jBef);
    }
}
