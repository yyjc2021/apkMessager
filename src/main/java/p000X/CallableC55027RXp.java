package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import com.airbnb.lottie.LottieAnimationView;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.RXp */
/* loaded from: classes10.dex */
public final class CallableC55027RXp implements Callable {

    /* renamed from: $t */
    public final int f3214$t;
    public final int A00;
    public final Object A01;

    public CallableC55027RXp(int i, int i2, Object obj) {
        this.f3214$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x00ef, code lost:
    
        p000X.C24750yX.A0O("videoDecoder");
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x010e, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0111, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0328  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws NumberFormatException {
        int iA06;
        C54040Qmo c54040Qmo;
        int iMin;
        int i;
        String str;
        switch (this.f3214$t) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A01;
                int i2 = this.A00;
                boolean z = lottieAnimationView.A03;
                Context context = lottieAnimationView.getContext();
                if (z) {
                    return AbstractC54061QnR.A00(context, AbstractC10760Rg.A0h("rawRes", (AbstractC165617oR.A0A(context).uiMode & 48) == 32 ? AbstractC93724aA.A00(286) : "_day_", i2), i2);
                }
                return AbstractC54061QnR.A00(context, null, i2);
            case 1:
                return C30242EEp.A01((C30242EEp) this.A01, this.A00);
            case 2:
                R8H r8h = (R8H) this.A01;
                int i3 = this.A00;
                AbstractC54007Qlg.A00(30, 0, null);
                C0R8 c0r8 = C0R8.$redex_init_class;
                Camera cameraOpen = Camera.open(i3);
                if (AbstractC09080Ik.A03()) {
                    AbstractC09080Ik.A02(cameraOpen);
                }
                AbstractC54007Qlg.A00(31, 0, null);
                QP5 qp5 = r8h.A0b;
                if (qp5 != null) {
                    r8h.A0K.A03();
                    if (!qp5.A00.isEmpty()) {
                        C53958Qju.A00(new RN7(qp5));
                    }
                }
                return cameraOpen;
            case 3:
                R8H r8h2 = (R8H) this.A01;
                int i4 = this.A00;
                AbstractC54007Qlg.A00(6, 0, null);
                R8H.A0F(r8h2, i4);
                return null;
            case 4:
                R8H r8h3 = (R8H) this.A01;
                int i5 = this.A00;
                R8H.A0H(r8h3, "Can not update preview display rotation");
                r8h3.A01 = i5;
                C06D.A02(r8h3.A0a);
                if (r8h3.A0c == null) {
                    r8h3.A0a.setDisplayOrientation(R8H.A01(r8h3, r8h3.A01));
                } else {
                    r8h3.A0a.setDisplayOrientation(R8H.A01(r8h3, r8h3.A0c.DLo() ? 0 : r8h3.A01));
                    r8h3.A0c.Bsv(R8H.A00(r8h3.A01));
                }
                AbstractC53883Qhv abstractC53883QhvBDS = r8h3.BDS();
                C53992Qki c53992Qki = (C53992Qki) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0r, abstractC53883QhvBDS);
                R8H.A0G(r8h3, c53992Qki.A02, c53992Qki.A01);
                return new C53689QWx(r8h3.Ae1(), null, abstractC53883QhvBDS, r8h3.A00, false);
            case 5:
                R8H r8h4 = (R8H) this.A01;
                int i6 = this.A00;
                if (r8h4.isConnected() && r8h4.A0f) {
                    r8h4.A0D.A00(i6);
                } else {
                    i6 = 0;
                }
                return Integer.valueOf(i6);
            case 6:
                R8H r8h5 = (R8H) this.A01;
                R8H.A0F(r8h5, this.A00);
                r8h5.A0Q.set(true);
                return new C53689QWx(r8h5.Ae1(), null, r8h5.BDS(), r8h5.A00, false);
            case 7:
                R8G r8g = (R8G) this.A01;
                R8G.A06(r8g, r8g.A0T.A07(this.A00));
                r8g.A0t = true;
                return C53689QWx.A00(r8g);
            case 8:
                R8G r8g2 = (R8G) this.A01;
                int i7 = this.A00;
                AbstractC54007Qlg.A00(6, 0, null);
                R8G.A06(r8g2, r8g2.A0T.A07(i7));
                return null;
            case 9:
                R8G r8g3 = (R8G) this.A01;
                int i8 = this.A00;
                if (r8g3.isConnected()) {
                    C52849PuT c52849PuT = r8g3.A0V.A06;
                    c52849PuT.A01("Can only check if the prepared on the Optic thread");
                    if (!c52849PuT.A01 || (c54040Qmo = r8g3.A0A) == null) {
                        iA06 = 0;
                    } else {
                        QYE qye = c54040Qmo.A08;
                        C51801P3g c51801P3g = c54040Qmo.A06;
                        C51802P3h c51802P3h = c54040Qmo.A07;
                        Rect rect = c54040Qmo.A05;
                        Rect rect2 = c54040Qmo.A04;
                        List list = c54040Qmo.A0A;
                        if (c51801P3g != null && c51802P3h != null && qye != null && list != null && ((!c54040Qmo.A0B || c54040Qmo.A09 != null) && rect2 != null && rect != null && (iMin = Math.min(Math.max(i8, c54040Qmo.A03), c54040Qmo.A02)) != c54040Qmo.A06())) {
                            float f = iMin;
                            float fA00 = C54040Qmo.A00(f, c54040Qmo.A03, c54040Qmo.A02, -1.0f, 1.0f);
                            float fA05 = c54040Qmo.A05();
                            float f2 = c54040Qmo.A01;
                            if (fA00 < f2 && fA05 >= f2) {
                                i = 1;
                            } else if (fA00 >= f2) {
                                i = 2;
                                if (fA05 >= f2) {
                                    i = 0;
                                }
                            }
                            float fA002 = C54040Qmo.A00(f, c54040Qmo.A03, c54040Qmo.A02, -1.0f, 1.0f);
                            AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A12, Integer.valueOf(iMin));
                            AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A0u, Float.valueOf(fA002));
                            if (!c54040Qmo.A0B) {
                                C54040Qmo.A02(rect, rect2, AbstractC50864Ofz.A02(list, iMin) / 100.0f);
                            }
                            Handler handler = c54040Qmo.A0E;
                            handler.sendMessage(handler.obtainMessage(1, iMin, 1, Integer.valueOf(i)));
                            R8G.A01(r8g3);
                        }
                        iA06 = r8g3.A0A.A06();
                    }
                }
                return Integer.valueOf(iA06);
            case 10:
                R8G r8g4 = (R8G) this.A01;
                R8G.A06(r8g4, r8g4.A0T.A07(this.A00));
                r8g4.A0q = true;
                r8g4.A0t = true;
                return C53689QWx.A00(r8g4);
            default:
                C54590RBz c54590RBz = (C54590RBz) this.A01;
                AbstractC13400bm.A00(c54590RBz.A0K ? -4 : this.A00, -1847364981);
                C55245RdH c55245RdH = c54590RBz.A0F;
                if (c55245RdH.isEnabled) {
                    c55245RdH.lock();
                }
                while (true) {
                    boolean z2 = false;
                    while (!z2) {
                        try {
                            if (!c54590RBz.A0S && !Thread.currentThread().isInterrupted() && (!c54590RBz.A0F.isEnabled || !c54590RBz.A0T)) {
                                InterfaceC56003Ru7 interfaceC56003Ru7 = c54590RBz.A0R;
                                if (interfaceC56003Ru7 != null) {
                                    RB6 rb6ANm = interfaceC56003Ru7.ANm(c54590RBz.A00);
                                    if (rb6ANm != null) {
                                        InterfaceC56003Ru7 interfaceC56003Ru72 = c54590RBz.A0R;
                                        if (interfaceC56003Ru72 != null) {
                                            if (interfaceC56003Ru72.D8v()) {
                                                rb6ANm.Cwk(0, 0L, 4);
                                            } else {
                                                ByteBuffer byteBuffer = rb6ANm.getByteBuffer();
                                                if (byteBuffer == null) {
                                                    C54590RBz.A09("extractVideoFrame: byteBuffer cannot be null", new Object[0]);
                                                    throw AnonymousClass001.A0P("byteBuffer cannot be null");
                                                }
                                                AbstractC53794QbQ.A01("VideoDemuxDecodeWrapper.readsampledata");
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                InterfaceC56022RuS interfaceC56022RuS = c54590RBz.A0Q;
                                                str = "videoDemuxer";
                                                if (interfaceC56022RuS != null) {
                                                    int iCl2 = interfaceC56022RuS.Cl2(byteBuffer);
                                                    InterfaceC56022RuS interfaceC56022RuS2 = c54590RBz.A0Q;
                                                    if (interfaceC56022RuS2 != null) {
                                                        long jBBb = interfaceC56022RuS2.BBb() - Math.max(c54590RBz.A0P, 0L);
                                                        AbstractC53794QbQ.A00();
                                                        if (iCl2 > 0) {
                                                            c54590RBz.A05 += AbstractC50863Ofy.A0K(jCurrentTimeMillis);
                                                            c54590RBz.A01++;
                                                            InterfaceC56022RuS interfaceC56022RuS3 = c54590RBz.A0Q;
                                                            if (interfaceC56022RuS3 != null) {
                                                                rb6ANm.Cwk(iCl2, jBBb, interfaceC56022RuS3.BBZ());
                                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                sbA0k.append("VideoDemuxDecodeWrapper.queueInputBuffer ts: ");
                                                                sbA0k.append(jBBb);
                                                                sbA0k.append(" size: ");
                                                                AbstractC53794QbQ.A01(AbstractC93734aB.A1A(sbA0k, iCl2));
                                                                InterfaceC56003Ru7 interfaceC56003Ru73 = c54590RBz.A0R;
                                                                if (interfaceC56003Ru73 == null) {
                                                                    break;
                                                                } else {
                                                                    interfaceC56003Ru73.CkV(rb6ANm);
                                                                    AbstractC53794QbQ.A00();
                                                                    InterfaceC56022RuS interfaceC56022RuS4 = c54590RBz.A0Q;
                                                                    if (interfaceC56022RuS4 != null) {
                                                                        interfaceC56022RuS4.A80();
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            rb6ANm.Cwk(0, 0L, 4);
                                                        }
                                                    }
                                                }
                                            }
                                            InterfaceC56003Ru7 interfaceC56003Ru74 = c54590RBz.A0R;
                                            if (interfaceC56003Ru74 == null) {
                                                break;
                                            } else {
                                                interfaceC56003Ru74.CkV(rb6ANm);
                                                z2 = true;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    str = "videoDecoder";
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                C15W.A00(c55245RdH, th);
                                throw th2;
                            }
                        }
                    }
                    break;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
