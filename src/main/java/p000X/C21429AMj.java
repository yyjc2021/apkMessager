package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21429AMj implements InterfaceC22152Agc {
    public final AnonymousClass709 A00 = AnonymousClass709.A0L;

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C139886ge c139886ge;
        AnonymousClass273 anonymousClass273A00;
        C24750yX.A0H(c44101wk, 0, interfaceC21908AcS);
        C113955Wf c113955Wf = (C113955Wf) ((C131016Ek) interfaceC21908AcS).A00;
        if (c113955Wf.B09(C69X.A00) != null) {
            if (((AbstractC187088rA) c113955Wf).A0F) {
                anonymousClass273A00 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A00.A0a(18.0f);
            } else {
                InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
                if (interfaceC22064Af0 != null && (interfaceC22064Af0 instanceof C139886ge) && (c139886ge = (C139886ge) interfaceC22064Af0) != null) {
                    String str = c139886ge.A00.A0G;
                    C24750yX.A0C(str);
                    int i2 = (int) (r0.A02 * 0.6d);
                    float f = i2;
                    int iA05 = AbstractC81593qX.A05(C18N.A0F(c44101wk.A0C), f);
                    C53E c53eA06 = C53C.A06(c44101wk);
                    c53eA06.A2S(C5LL.A02(str, null));
                    C53G c53gA0P = AbstractC165627oS.A0P();
                    ((HTF) c53gA0P).A07 = new C78303kQ(i2, i2, 2048.0f, 0.6666667f);
                    AbstractC165617oR.A18(c53eA06, c53gA0P);
                    c53eA06.A0T();
                    c53eA06.A2O(1.0f);
                    c53eA06.A2T(CallerContext.A0B("MsgrQuicksnapXmaMessageRepliedToRenderer"));
                    C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
                    Path path = new Path();
                    path.moveTo(428.8f, 0.46f);
                    path.cubicTo(261.14f, 4.97f, 138.6f, 20.73f, 91.25f, 43.86f);
                    path.cubicTo(72.16f, 53.19f, 56.36f, 68.21f, 46.07f, 86.78f);
                    path.cubicTo(21.97f, 130.29f, 5.95f, 248.64f, 0.7f, 421.78f);
                    path.cubicTo(-0.61f, 465.2f, 0.02f, 596.23f, 1.73f, 632.78f);
                    path.cubicTo(6.99f, 745.8f, 14.89f, 820.98f, 27.41f, 877.28f);
                    path.cubicTo(39.56f, 931.88f, 56.61f, 958.11f, 91.3f, 975.53f);
                    path.cubicTo(137.19f, 998.59f, 252.85f, 1013.76f, 421.8f, 1018.88f);
                    path.cubicTo(465.21f, 1020.19f, 596.25f, 1019.56f, 632.8f, 1017.86f);
                    path.cubicTo(787.2f, 1010.67f, 886.22f, 996.67f, 926.8f, 976.29f);
                    path.cubicTo(953.18f, 963.05f, 972.33f, 940.81f, 982.71f, 911.36f);
                    path.cubicTo(1001.67f, 857.63f, 1014.35f, 747.7f, 1018.89f, 597.78f);
                    path.cubicTo(1020.2f, 554.37f, 1019.57f, 423.34f, 1017.87f, 386.78f);
                    path.cubicTo(1010.64f, 231.49f, 996.64f, 132.99f, 976.02f, 92.28f);
                    path.cubicTo(965.14f, 70.82f, 948.35f, 54.09f, 926.8f, 43.27f);
                    path.cubicTo(882.93f, 21.25f, 765.77f, 5.93f, 601.8f, 0.78f);
                    path.cubicTo(574.59f, -0.07f, 456.65f, -0.29f, 428.8f, 0.46f);
                    path.close();
                    Matrix matrix = new Matrix();
                    RectF rectF = new RectF();
                    path.computeBounds(rectF, true);
                    matrix.setScale(f / rectF.width(), f / rectF.height(), 0.0f, 0.0f);
                    path.transform(matrix);
                    C29Y c29y = C29X.A02;
                    C29X c29xA01 = C61692qy.A01(AbstractC165647oU.A0P(null, C0RG.A00, 0, Double.doubleToRawLongBits(iA05)), C0RG.A0Y, C2GD.ABSOLUTE, 1);
                    C196669Ol c196669Ol = new C196669Ol();
                    c196669Ol.A00 = path;
                    c196669Ol.A01 = c53cA0E;
                    c196669Ol.A02 = c29xA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
                    anonymousClass273A00.A1J(i2);
                    anonymousClass273A00.A19(i2);
                    anonymousClass273A00.A2P(c196669Ol);
                }
            }
            return anonymousClass273A00.A00;
        }
        return null;
    }
}
