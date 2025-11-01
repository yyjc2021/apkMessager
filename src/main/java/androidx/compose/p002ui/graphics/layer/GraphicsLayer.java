package androidx.compose.p002ui.graphics.layer;

import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC36439HSu;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56240Ryp;
import p000X.AbstractC57225SjC;
import p000X.AbstractC57390SmU;
import p000X.AbstractC57401Smf;
import p000X.AbstractC57430Sn9;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2JP;
import p000X.C2JQ;
import p000X.C58657TaU;
import p000X.C58667Tae;
import p000X.C58673Tak;
import p000X.C58674Tal;
import p000X.EnumC56738STv;
import p000X.InterfaceC60154UBb;
import p000X.InterfaceC60177UCh;
import p000X.InterfaceC60178UCi;
import p000X.S6Q;
import p000X.S6R;
import p000X.S6S;
import p000X.TDA;
import p000X.TNO;
import p000X.U67;
import p000X.U9C;
import p000X.UBQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class GraphicsLayer {
    public static final U67 A0O;
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public Outline A07;
    public RectF A08;
    public U9C A09;
    public UBQ A0A;
    public UBQ A0B;
    public C58667Tae A0C;
    public TDA A0D;
    public InterfaceC60154UBb A0E;
    public InterfaceC60178UCi A0F;
    public EnumC56738STv A0G;
    public Function1 A0H;
    public Function1 A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public AbstractC57225SjC A0N;

    static {
        A0O = C24750yX.A04(Build.FINGERPRINT).equals("robolectric") ? C58673Tak.A00 : C58674Tal.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC60177UCh interfaceC60177UCh, GraphicsLayer graphicsLayer) {
        TDA tda = graphicsLayer.A0D;
        tda.A03 = tda.A02;
        C2JQ c2jq = tda.A00;
        if (c2jq != null && c2jq.A01 != 0) {
            C2JQ c2jqA04 = tda.A01;
            if (c2jqA04 == null) {
                C2JQ c2jq2 = C2JP.A00;
                c2jqA04 = AbstractC56240Ryp.A04();
                tda.A01 = c2jqA04;
            }
            c2jqA04.A08(c2jq);
            c2jq.A06();
        }
        tda.A04 = true;
        graphicsLayer.A0I.invoke(interfaceC60177UCh);
        tda.A04 = false;
        GraphicsLayer graphicsLayer2 = tda.A03;
        if (graphicsLayer2 != null) {
            graphicsLayer2.A01--;
            A02(graphicsLayer2);
        }
        C2JQ c2jq3 = tda.A01;
        if (c2jq3 == null || c2jq3.A01 == 0) {
            return;
        }
        Object[] objArr = c2jq3.A03;
        long[] jArr = c2jq3.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i2 = 0; i2 < iA06; i2++) {
                        if ((255 & j) < 128) {
                            r1.A01--;
                            A02((GraphicsLayer) AbstractC56224RyX.A0g(objArr, i, i2));
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        c2jq3.A06();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(GraphicsLayer graphicsLayer) {
        Outline outline;
        if (graphicsLayer.A0L) {
            boolean z = graphicsLayer.A0J;
            Outline outline2 = null;
            if (!z) {
                InterfaceC60154UBb interfaceC60154UBb = graphicsLayer.A0E;
                if (interfaceC60154UBb.BDU() <= 0.0f) {
                    interfaceC60154UBb.CxM(false);
                    interfaceC60154UBb.D2L(null, 0L);
                } else {
                    UBQ ubq = graphicsLayer.A0A;
                    if (ubq != null) {
                        RectF rectF = graphicsLayer.A08;
                        if (rectF == null) {
                            rectF = new RectF();
                            graphicsLayer.A08 = rectF;
                        }
                        if (!(ubq instanceof C58657TaU)) {
                            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Path");
                        }
                        C58657TaU c58657TaU = (C58657TaU) ubq;
                        c58657TaU.A00.computeBounds(rectF, false);
                        int i = Build.VERSION.SDK_INT;
                        if (i > 28 || c58657TaU.A00.isConvex()) {
                            outline = graphicsLayer.A07;
                            if (outline == null) {
                                outline = new Outline();
                                graphicsLayer.A07 = outline;
                            }
                            if (i >= 30) {
                                AbstractC57401Smf.A00(outline, ubq);
                            } else {
                                outline.setConvexPath(c58657TaU.A00);
                            }
                            graphicsLayer.A0M = !outline.canClip();
                        } else {
                            Outline outline3 = graphicsLayer.A07;
                            if (outline3 != null) {
                                outline3.setEmpty();
                            }
                            graphicsLayer.A0M = true;
                            outline = null;
                        }
                        graphicsLayer.A0A = ubq;
                        if (outline != null) {
                            outline.setAlpha(graphicsLayer.A0E.AYi());
                            outline2 = outline;
                        }
                        InterfaceC60154UBb interfaceC60154UBb2 = graphicsLayer.A0E;
                        interfaceC60154UBb2.D2L(outline2, (KeyPairVersion.UINT32MAX & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                        if (graphicsLayer.A0M && graphicsLayer.A0J) {
                            interfaceC60154UBb2.CxM(false);
                            interfaceC60154UBb2.AOb();
                        } else {
                            interfaceC60154UBb2.CxM(graphicsLayer.A0J);
                        }
                    } else {
                        InterfaceC60154UBb interfaceC60154UBb3 = graphicsLayer.A0E;
                        interfaceC60154UBb3.CxM(z);
                        Outline outline4 = graphicsLayer.A07;
                        if (outline4 == null) {
                            outline4 = new Outline();
                            graphicsLayer.A07 = outline4;
                        }
                        long jA00 = AbstractC57430Sn9.A00(graphicsLayer.A05);
                        long j = graphicsLayer.A04;
                        long j2 = graphicsLayer.A03;
                        if (j2 != 9205357640488583168L) {
                            jA00 = j2;
                        }
                        float fA01 = AbstractC36439HSu.A01(j);
                        int iRound = Math.round(fA01);
                        float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
                        int iRound2 = Math.round(fA04);
                        float fA012 = AbstractC36439HSu.A01(jA00);
                        int iRound3 = Math.round(fA01 + fA012);
                        float fA042 = AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, jA00);
                        outline4.setRoundRect(iRound, iRound2, iRound3, Math.round(fA04 + fA042), graphicsLayer.A00);
                        outline4.setAlpha(graphicsLayer.A0E.AYi());
                        interfaceC60154UBb3.D2L(outline4, AbstractC56225RyY.A0Q(Math.round(fA012), Math.round(fA042)));
                    }
                }
            }
        }
        graphicsLayer.A0L = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(GraphicsLayer graphicsLayer) {
        if (graphicsLayer.A0K && graphicsLayer.A01 == 0) {
            TDA tda = graphicsLayer.A0D;
            GraphicsLayer graphicsLayer2 = tda.A02;
            if (graphicsLayer2 != null) {
                graphicsLayer2.A01--;
                A02(graphicsLayer2);
                tda.A02 = null;
            }
            C2JQ c2jq = tda.A00;
            if (c2jq != null) {
                Object[] objArr = c2jq.A03;
                long[] jArr = c2jq.A02;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                            for (int i2 = 0; i2 < iA06; i2++) {
                                if ((255 & j) < 128) {
                                    r1.A01--;
                                    A02((GraphicsLayer) AbstractC56224RyX.A0g(objArr, i, i2));
                                }
                                j >>= 8;
                            }
                            if (iA06 != 8) {
                                break;
                            } else if (i == length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                c2jq.A06();
            }
            graphicsLayer.A0E.AOb();
        }
    }

    public static final void A03(GraphicsLayer graphicsLayer) {
        graphicsLayer.A0N = null;
        graphicsLayer.A0A = null;
        graphicsLayer.A03 = 9205357640488583168L;
        graphicsLayer.A04 = 0L;
        graphicsLayer.A00 = 0.0f;
        graphicsLayer.A0L = true;
        graphicsLayer.A0M = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC57225SjC A04() {
        AbstractC57225SjC s6s;
        S6R s6r;
        AbstractC57225SjC abstractC57225SjC = this.A0N;
        UBQ ubq = this.A0A;
        AbstractC57225SjC abstractC57225SjC2 = abstractC57225SjC;
        if (abstractC57225SjC == null) {
            if (ubq != null) {
                S6Q s6q = new S6Q();
                s6q.A00 = ubq;
                s6r = s6q;
            } else {
                long jA00 = AbstractC57430Sn9.A00(this.A05);
                long j = this.A04;
                long j2 = this.A03;
                if (j2 != 9205357640488583168L) {
                    jA00 = j2;
                }
                float fA01 = AbstractC36439HSu.A01(j);
                float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
                float fA012 = fA01 + AbstractC36439HSu.A01(jA00);
                float fA042 = fA04 + AbstractC56224RyX.A04(jA00, KeyPairVersion.UINT32MAX);
                float f = this.A00;
                if (f > 0.0f) {
                    long jA0H = AbstractC56224RyX.A0H(f);
                    s6s = new S6S(AbstractC57390SmU.A00(fA01, fA04, fA012, fA042, (jA0H << 32) | (KeyPairVersion.UINT32MAX & jA0H)));
                    this.A0N = s6s;
                    abstractC57225SjC2 = s6s;
                } else {
                    TNO tno = new TNO(fA01, fA04, fA012, fA042);
                    S6R s6r2 = new S6R();
                    s6r2.A00 = tno;
                    s6r = s6r2;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            s6s = s6r;
            this.A0N = s6s;
            abstractC57225SjC2 = s6s;
        }
        return abstractC57225SjC2;
    }
}
