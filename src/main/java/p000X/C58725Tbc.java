package p000X;

import android.os.Build;
import android.view.ViewParent;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Tbc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58725Tbc implements InterfaceC60142UAi {
    public int A00;
    public AbstractC57225SjC A03;
    public GraphicsLayer A04;
    public Function0 A05;
    public Function2 A06;
    public boolean A07;
    public boolean A08;
    public boolean A0A;
    public boolean A0B;
    public float[] A0C;
    public boolean A0F;
    public final U7e A0G;
    public final AndroidComposeView A0I;
    public long A01 = (2147483647L << 32) | 2147483647L;
    public final float[] A0J = TST.A03();
    public InterfaceC60178UCi A0D = new C58757Tc9(1.0f, 1.0f);
    public EnumC56738STv A0E = EnumC56738STv.A02;
    public final C58667Tae A0H = new C58667Tae();
    public long A02 = TGS.A01;
    public boolean A09 = true;
    public final Function1 A0K = U3P.A00(this, 38);

    public C58725Tbc(U7e u7e, GraphicsLayer graphicsLayer, AndroidComposeView androidComposeView, Function0 function0, Function2 function2) {
        this.A04 = graphicsLayer;
        this.A0G = u7e;
        this.A0I = androidComposeView;
        this.A06 = function2;
        this.A05 = function0;
    }

    public static final void A00(C58725Tbc c58725Tbc) {
        if (c58725Tbc.A0B) {
            GraphicsLayer graphicsLayer = c58725Tbc.A04;
            long jA00 = graphicsLayer.A02;
            if ((jA00 & 9223372034707292159L) == 9205357640488583168L) {
                jA00 = AbstractC57391SmV.A00(AbstractC57430Sn9.A00(c58725Tbc.A01));
            }
            float fA00 = AbstractC36440HSv.A00(jA00);
            float fA03 = AbstractC56224RyX.A03(jA00);
            float[] fArr = c58725Tbc.A0J;
            InterfaceC60154UBb interfaceC60154UBb = graphicsLayer.A0E;
            float fBBm = interfaceC60154UBb.BBm();
            float fBBn = interfaceC60154UBb.BBn();
            double d = 0.0d * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f = -fSin;
            float f2 = 0.0f * fCos;
            float f3 = f2 - (1.0f * fSin);
            float fA01 = AbstractC56224RyX.A01(0.0f, fSin, 1.0f, fCos);
            float f4 = fSin * fSin;
            float f5 = fSin * fCos;
            float f6 = fCos * fCos;
            float f7 = f2 + (fA01 * fSin);
            float fA012 = AbstractC56224RyX.A01(-0.0f, fSin, fA01, fCos);
            float f8 = f * fCos;
            float f9 = f8 + (fCos * f4);
            float f10 = (f * f) + (fCos * f5);
            float f11 = ((f4 * fSin) + f6) * fBBm;
            float f12 = f5 * fBBm;
            float f13 = (f8 + (fSin * f5)) * fBBm;
            float f14 = f9 * fBBn;
            float f15 = f6 * fBBn;
            float f16 = f10 * fBBn;
            fArr[0] = f11;
            fArr[1] = f12;
            fArr[2] = f13;
            fArr[3] = 0.0f;
            fArr[4] = f14;
            fArr[5] = f15;
            fArr[6] = f16;
            fArr[7] = 0.0f;
            fArr[8] = f5 * 1.0f;
            fArr[9] = f * 1.0f;
            fArr[10] = f6 * 1.0f;
            fArr[11] = 0.0f;
            float f17 = -fA00;
            fArr[12] = AbstractC56224RyX.A02(f17, f11, fA03, f14) + f7 + fA00;
            fArr[13] = AbstractC56224RyX.A02(f17, f12, f15, fA03) + f3 + fA03;
            fArr[14] = AbstractC56224RyX.A02(f17, f13, fA03, f16) + fA012;
            fArr[15] = 1.0f;
            c58725Tbc.A0B = false;
            c58725Tbc.A09 = AbstractC57396Sma.A00(fArr);
        }
    }

    public static final void A01(C58725Tbc c58725Tbc, boolean z) {
        List listA0t;
        if (z != c58725Tbc.A0F) {
            c58725Tbc.A0F = z;
            AndroidComposeView androidComposeView = c58725Tbc.A0I;
            boolean z2 = androidComposeView.A0A;
            if (z) {
                if (z2) {
                    listA0t = androidComposeView.A05;
                    if (listA0t == null) {
                        listA0t = AnonymousClass001.A0t();
                        androidComposeView.A05 = listA0t;
                    }
                } else {
                    listA0t = androidComposeView.A0z;
                }
                listA0t.add(c58725Tbc);
                return;
            }
            if (z2) {
                return;
            }
            androidComposeView.A0z.remove(c58725Tbc);
            List list = androidComposeView.A05;
            if (list != null) {
                list.remove(c58725Tbc);
            }
        }
    }

    public static final float[] A02(C58725Tbc c58725Tbc) {
        float[] fArrA03 = c58725Tbc.A0C;
        if (fArrA03 == null) {
            fArrA03 = TST.A03();
            c58725Tbc.A0C = fArrA03;
        }
        if (c58725Tbc.A0A) {
            c58725Tbc.A0A = false;
            A00(c58725Tbc);
            float[] fArr = c58725Tbc.A0J;
            if (c58725Tbc.A09) {
                return fArr;
            }
            if (!AbstractC209669yN.A01(fArr, fArrA03)) {
                fArrA03[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA03[0])) {
            return null;
        }
        return fArrA03;
    }

    @Override // p000X.InterfaceC60142UAi
    public void Bkc(long j) {
        AndroidComposeView androidComposeView = this.A0I;
        if (androidComposeView.A10) {
            androidComposeView.DLD(-4.0f);
        }
        GraphicsLayer graphicsLayer = this.A04;
        if (graphicsLayer.A06 != j) {
            graphicsLayer.A06 = j;
            graphicsLayer.A0E.D3C(AbstractC56224RyX.A0A(j), AbstractC36437HSs.A07(j), graphicsLayer.A05);
        }
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }

    @Override // p000X.InterfaceC60142UAi
    public void Cs8(long j) {
        if (j != this.A01) {
            AndroidComposeView androidComposeView = this.A0I;
            if (androidComposeView.A10) {
                androidComposeView.DLD(-4.0f);
            }
            this.A01 = j;
            invalidate();
        }
    }

    @Override // p000X.InterfaceC60142UAi
    public void DHu() {
        if (this.A0F) {
            long j = this.A02;
            if (j != TGS.A01) {
                GraphicsLayer graphicsLayer = this.A04;
                if (graphicsLayer.A05 != this.A01) {
                    long jA0T = AbstractC56226RyZ.A0T(AbstractC36439HSu.A01(j) * ((int) (r4 >> 32)), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) * ((int) (r4 & KeyPairVersion.UINT32MAX)));
                    if (graphicsLayer.A02 != jA0T) {
                        graphicsLayer.A02 = jA0T;
                        graphicsLayer.A0E.D2q(jA0T);
                    }
                }
            }
            GraphicsLayer graphicsLayer2 = this.A04;
            InterfaceC60178UCi interfaceC60178UCi = this.A0D;
            EnumC56738STv enumC56738STv = this.A0E;
            long j2 = this.A01;
            Function1 function1 = this.A0K;
            if (graphicsLayer2.A05 != j2) {
                graphicsLayer2.A05 = j2;
                long j3 = graphicsLayer2.A06;
                graphicsLayer2.A0E.D3C(AbstractC56224RyX.A0A(j3), AbstractC36437HSs.A07(j3), j2);
                if (graphicsLayer2.A03 == 9205357640488583168L) {
                    graphicsLayer2.A0L = true;
                    GraphicsLayer.A01(graphicsLayer2);
                }
            }
            graphicsLayer2.A0F = interfaceC60178UCi;
            graphicsLayer2.A0G = enumC56738STv;
            graphicsLayer2.A0I = function1;
            graphicsLayer2.A0E.ClN(graphicsLayer2, interfaceC60178UCi, enumC56738STv, graphicsLayer2.A0H);
            A01(this, false);
        }
    }

    @Override // p000X.InterfaceC60142UAi
    public void DIL(C58654TaR c58654TaR) {
        UBQ ubq;
        long jA0S;
        long jA0H;
        float fA01;
        Function0 function0;
        long jA0T;
        Function0 function02;
        int i = c58654TaR.A06 | this.A00;
        this.A0E = c58654TaR.A0E;
        this.A0D = c58654TaR.A0D;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.A02 = c58654TaR.A0A;
        }
        if ((i & 1) != 0) {
            GraphicsLayer graphicsLayer = this.A04;
            float f = c58654TaR.A02;
            InterfaceC60154UBb interfaceC60154UBb = graphicsLayer.A0E;
            if (interfaceC60154UBb.BBm() != f) {
                interfaceC60154UBb.D4H(f);
            }
        }
        if ((i & 2) != 0) {
            GraphicsLayer graphicsLayer2 = this.A04;
            float f2 = c58654TaR.A03;
            InterfaceC60154UBb interfaceC60154UBb2 = graphicsLayer2.A0E;
            if (interfaceC60154UBb2.BBn() != f2) {
                interfaceC60154UBb2.D4I(f2);
            }
        }
        if ((i & 4) != 0) {
            GraphicsLayer graphicsLayer3 = this.A04;
            float f3 = c58654TaR.A00;
            InterfaceC60154UBb interfaceC60154UBb3 = graphicsLayer3.A0E;
            if (interfaceC60154UBb3.AYi() != f3) {
                interfaceC60154UBb3.Cw7(f3);
            }
        }
        if ((i & 32) != 0) {
            GraphicsLayer graphicsLayer4 = this.A04;
            float f4 = c58654TaR.A04;
            InterfaceC60154UBb interfaceC60154UBb4 = graphicsLayer4.A0E;
            if (interfaceC60154UBb4.BDU() != f4) {
                interfaceC60154UBb4.D4Y(f4);
                graphicsLayer4.A0L = true;
                GraphicsLayer.A01(graphicsLayer4);
            }
            if (c58654TaR.A04 > 0.0f && !this.A07 && (function02 = this.A05) != null) {
                function02.invoke();
            }
        }
        if ((i & 64) != 0) {
            GraphicsLayer graphicsLayer5 = this.A04;
            long j = c58654TaR.A07;
            InterfaceC60154UBb interfaceC60154UBb5 = graphicsLayer5.A0E;
            long jAYm = interfaceC60154UBb5.AYm();
            long j2 = TVs.A01;
            if (j != jAYm) {
                interfaceC60154UBb5.CwA(j);
            }
        }
        if ((i & 128) != 0) {
            GraphicsLayer graphicsLayer6 = this.A04;
            long j3 = c58654TaR.A09;
            InterfaceC60154UBb interfaceC60154UBb6 = graphicsLayer6.A0E;
            long jBF4 = interfaceC60154UBb6.BF4();
            long j4 = TVs.A01;
            if (j3 != jBF4) {
                interfaceC60154UBb6.D4r(j3);
            }
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            GraphicsLayer graphicsLayer7 = this.A04;
            float f5 = c58654TaR.A01;
            InterfaceC60154UBb interfaceC60154UBb7 = graphicsLayer7.A0E;
            if (interfaceC60154UBb7.AdZ() != f5) {
                interfaceC60154UBb7.Cwz(f5);
            }
        }
        if (i2 != 0) {
            long j5 = this.A02;
            boolean zA1O = AnonymousClass001.A1O((j5 > TGS.A01 ? 1 : (j5 == TGS.A01 ? 0 : -1)));
            GraphicsLayer graphicsLayer8 = this.A04;
            if (zA1O) {
                jA0T = 9205357640488583168L;
            } else {
                float fA012 = AbstractC36439HSu.A01(j5);
                long j6 = this.A01;
                jA0T = AbstractC56226RyZ.A0T(fA012 * ((int) (j6 >> 32)), AbstractC56224RyX.A04(j5, KeyPairVersion.UINT32MAX) * ((int) (j6 & KeyPairVersion.UINT32MAX)));
            }
            if (graphicsLayer8.A02 != jA0T) {
                graphicsLayer8.A02 = jA0T;
                graphicsLayer8.A0E.D2q(jA0T);
            }
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            GraphicsLayer graphicsLayer9 = this.A04;
            boolean z = c58654TaR.A0F;
            if (graphicsLayer9.A0J != z) {
                graphicsLayer9.A0J = z;
                graphicsLayer9.A0L = true;
                GraphicsLayer.A01(graphicsLayer9);
            }
        }
        if ((524288 & i) != 0) {
            GraphicsLayer graphicsLayer10 = this.A04;
            int i3 = c58654TaR.A05;
            InterfaceC60154UBb interfaceC60154UBb8 = graphicsLayer10.A0E;
            if (interfaceC60154UBb8.Abj() != i3) {
                interfaceC60154UBb8.Cwg(i3);
            }
        }
        boolean z2 = true;
        if ((i & 7963) != 0) {
            this.A0B = true;
            this.A0A = true;
        }
        if (C24750yX.areEqual(this.A03, c58654TaR.A0B)) {
            z2 = false;
        } else {
            AbstractC57225SjC abstractC57225SjC = c58654TaR.A0B;
            this.A03 = abstractC57225SjC;
            if (abstractC57225SjC != null) {
                GraphicsLayer graphicsLayer11 = this.A04;
                if (abstractC57225SjC instanceof S6R) {
                    TNO tno = ((S6R) abstractC57225SjC).A00;
                    float f6 = tno.A01;
                    float f7 = tno.A03;
                    jA0S = AbstractC56226RyZ.A0S(f6, f7);
                    jA0H = (KeyPairVersion.UINT32MAX & AbstractC56224RyX.A0H(tno.A00 - f7)) | (AbstractC56224RyX.A0H(tno.A02 - f6) << 32);
                    fA01 = 0.0f;
                } else {
                    if (abstractC57225SjC instanceof S6Q) {
                        ubq = ((S6Q) abstractC57225SjC).A00;
                    } else {
                        if (!(abstractC57225SjC instanceof S6S)) {
                            throw C18N.A16();
                        }
                        S6S s6s = (S6S) abstractC57225SjC;
                        ubq = s6s.A01;
                        if (ubq == null) {
                            TN6 tn6 = s6s.A00;
                            float f8 = tn6.A01;
                            float f9 = tn6.A03;
                            jA0S = AbstractC56226RyZ.A0S(f8, f9);
                            jA0H = (KeyPairVersion.UINT32MAX & AbstractC56224RyX.A0H(tn6.A00 - f9)) | (AbstractC56224RyX.A0H(tn6.A02 - f8) << 32);
                            fA01 = AbstractC36439HSu.A01(tn6.A04);
                        }
                    }
                    GraphicsLayer.A03(graphicsLayer11);
                    graphicsLayer11.A0A = ubq;
                    GraphicsLayer.A01(graphicsLayer11);
                    if ((abstractC57225SjC instanceof S6Q) && Build.VERSION.SDK_INT < 33 && (function0 = this.A05) != null) {
                        function0.invoke();
                    }
                }
                if (graphicsLayer11.A04 != jA0S || graphicsLayer11.A03 != jA0H || graphicsLayer11.A00 != fA01 || graphicsLayer11.A0A != null) {
                    GraphicsLayer.A03(graphicsLayer11);
                    graphicsLayer11.A04 = jA0S;
                    graphicsLayer11.A03 = jA0H;
                    graphicsLayer11.A00 = fA01;
                    GraphicsLayer.A01(graphicsLayer11);
                }
                if (abstractC57225SjC instanceof S6Q) {
                    function0.invoke();
                }
            }
        }
        this.A00 = c58654TaR.A06;
        if (i != 0 || z2) {
            AndroidComposeView androidComposeView = this.A0I;
            ViewParent parent = androidComposeView.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(androidComposeView, androidComposeView);
            }
            if (androidComposeView.A10) {
                androidComposeView.DLD(0.0f);
            }
        }
    }

    @Override // p000X.InterfaceC60142UAi
    public void invalidate() {
        if (this.A0F || this.A08) {
            return;
        }
        this.A0I.invalidate();
        A01(this, true);
    }
}
