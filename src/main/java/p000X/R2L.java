package p000X;

import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.animation.Interpolator;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.standalonetracking.FaceVO;
import com.facebook.cameracore.mediapipeline.standalonetracking.TrackingResult;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.flow.SelfieCaptureConfig;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SmartCaptureLogger;
import com.facebook.smartcapture.view.SelfieCaptureActivity;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R2L implements InterfaceC55901Rs3, InterfaceC55626Rlo {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public ChallengeProvider A0A;
    public EnumC39886IwV A0B;
    public O03 A0C;
    public SelfieCaptureConfig A0D;
    public InMemoryLogger A0E;
    public SelfieCaptureLogger A0F;
    public InterfaceC55985Rtm A0G;
    public QQD A0H;
    public HandlerC51359Orf A0I;
    public C53481QJg A0J;
    public C53473QIx A0K;
    public C52597Pq4 A0L;
    public Integer A0M;
    public Integer A0N;
    public WeakReference A0O;
    public WeakReference A0P;
    public WeakReference A0Q;
    public WeakReference A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;

    public static InterfaceC55915RsI A00(R2L r2l) {
        return (InterfaceC55915RsI) r2l.A0P.get();
    }

    public static final void A01(R2L r2l) {
        int i = r2l.A06;
        int i2 = r2l.A03;
        if (i != i2) {
            r2l.A06 = i2;
            InMemoryLogger.LogEntryBuilder logEntryBuilderAddEntry = r2l.A0E.addEntry("CHALLENGE_STEP_CHANGE");
            logEntryBuilderAddEntry.put("index", r2l.A03);
            logEntryBuilderAddEntry.put("step", r2l.A04().text);
            logEntryBuilderAddEntry.submit();
        }
    }

    public static final void A02(R2L r2l) {
        if (r2l.A0U) {
            r2l.A0U = false;
            C52801Ptc c52801Ptc = (C52801Ptc) r2l.A0R.get();
            if (c52801Ptc != null) {
                if (c52801Ptc.A0C != null) {
                    c52801Ptc.A04.A00().A05();
                    return;
                }
                String str = c52801Ptc.A0B;
                ImmutableList immutableList = c52801Ptc.A08;
                SelfieEvidence selfieEvidence = new SelfieEvidence();
                selfieEvidence.A06 = str;
                selfieEvidence.A00 = immutableList;
                selfieEvidence.A02 = null;
                selfieEvidence.A01 = null;
                selfieEvidence.A03 = null;
                selfieEvidence.A07 = null;
                selfieEvidence.A05 = null;
                selfieEvidence.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52801Ptc.A05 = selfieEvidence;
                QPL qpl = c52801Ptc.A07;
                if (qpl != null) {
                    qpl.A00(selfieEvidence);
                }
            }
        }
    }

    public static final void A03(R2L r2l, Integer num) {
        String str;
        if (num != r2l.A0N) {
            r2l.A0N = num;
            InMemoryLogger inMemoryLogger = r2l.A0E;
            switch (num.intValue()) {
                case 0:
                    str = "INITIAL";
                    break;
                case 1:
                    str = "CHALLENGE_STARTED";
                    break;
                case 2:
                    str = "LOOKING_FOR_FACE";
                    break;
                case 3:
                    str = "INSTRUCTIONS_SHOWN";
                    break;
                case 4:
                    str = "FACE_DETECTED";
                    break;
                case 5:
                    str = "FACE_ALIGNED";
                    break;
                case 6:
                    str = "CHALLENGE_STEP_CHANGE";
                    break;
                default:
                    str = "CHALLENGE_FINISHED";
                    break;
            }
            inMemoryLogger.addEntry(str).submit();
        }
    }

    public final EnumC39886IwV A04() {
        List listUnmodifiableList = Collections.unmodifiableList(this.A0A.A03);
        C24750yX.A0C(listUnmodifiableList);
        return (EnumC39886IwV) listUnmodifiableList.get(this.A03);
    }

    public final void A05() {
        if (this.A0M == C0RG.A01) {
            this.A0M = C0RG.A0N;
            C53481QJg c53481QJg = this.A0J;
            if (c53481QJg != null) {
                c53481QJg.A01.removeCallbacksAndMessages(null);
            }
            C52597Pq4 c52597Pq4 = this.A0L;
            if (c52597Pq4 != null) {
                c52597Pq4.A01.cancel();
            }
            A02(this);
        }
    }

    public final void A06() {
        A03(this, C0RG.A15);
        this.A0M = C0RG.A0Y;
        C53481QJg c53481QJg = this.A0J;
        if (c53481QJg != null) {
            c53481QJg.A01.removeCallbacksAndMessages(null);
        }
        C52597Pq4 c52597Pq4 = this.A0L;
        if (c52597Pq4 != null) {
            c52597Pq4.A01.cancel();
        }
        A02(this);
    }

    public final void A07() {
        String str;
        HandlerC51359Orf handlerC51359Orf;
        if (this.A0U) {
            return;
        }
        this.A0U = true;
        if (this.A0D.A0Y && (handlerC51359Orf = this.A0I) != null) {
            handlerC51359Orf.A00 = handlerC51359Orf.A01;
        }
        C52801Ptc c52801Ptc = (C52801Ptc) this.A0R.get();
        if (c52801Ptc != null && (str = c52801Ptc.A0C) != null && !c52801Ptc.A0E) {
            C53959Qjv.A01(str);
            c52801Ptc.A0E = false;
            c52801Ptc.A0E = true;
            C51407Osf c51407Osf = c52801Ptc.A04;
            R2S r2s = new R2S(c52801Ptc);
            C24750yX.A0G(str, 0);
            R7L r7lA00 = c51407Osf.A00();
            File fileA0G = AnonymousClass001.A0G(str);
            r7lA00.AAM("LiteCameraController must be initialized before taking video.");
            ((InterfaceC56147Rwm) R7L.A02(r7lA00, InterfaceC56147Rwm.A00)).DCt(r2s, fileA0G);
        }
        this.A0Q.get();
    }

    public final boolean A08() {
        return this.A03 >= AbstractC50863Ofy.A0F(Collections.unmodifiableList(this.A0A.A03)) - 1;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        C24750yX.A0G(exc, 0);
        this.A0F.logError("Selfie presenter: camera error", exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008c  */
    @Override // p000X.InterfaceC55901Rs3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bsp() {
        C53481QJg c53481QJg;
        C52597Pq4 c52597Pq4;
        String str;
        Handler handler;
        InterfaceC55915RsI interfaceC55915RsIA00 = A00(this);
        if (interfaceC55915RsIA00 == null) {
            c53481QJg = this.A0J;
            if (c53481QJg != null) {
            }
            c52597Pq4 = this.A0L;
            if (c52597Pq4 != null) {
            }
            A03(this, C0RG.A01);
            return;
        }
        AbstractC39018Ieq abstractC39018Ieq = ((SelfieCaptureActivity) interfaceC55915RsIA00).A05;
        str = "cameraOverlayFragment";
        if (abstractC39018Ieq != null) {
            if (!SelfieCaptureActivity.A0C(abstractC39018Ieq)) {
                C39024Iew c39024Iew = (C39024Iew) abstractC39018Ieq;
                c39024Iew.A0I.postDelayed(new RunnableC42966KSs(c39024Iew), 500L);
            }
            c53481QJg = this.A0J;
            if (c53481QJg != null) {
                InterfaceC55915RsI interfaceC55915RsI = c53481QJg.A03;
                interfaceC55915RsI.B25().A00();
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                AbstractC39018Ieq abstractC39018Ieq2 = ((SelfieCaptureActivity) interfaceC55915RsI).A05;
                str = "cameraOverlayFragment";
                if (abstractC39018Ieq2 != null) {
                    if (!SelfieCaptureActivity.A0C(abstractC39018Ieq2)) {
                        abstractC39018Ieq2.A00(num);
                    }
                    interfaceC55915RsI.CFf(C0RG.A0N);
                    C39024Iew c39024Iew2 = c53481QJg.A03.B25().A00;
                    Interpolator interpolator = C39024Iew.A0N;
                    C37236Hl2 c37236Hl2 = c39024Iew2.A0B;
                    if (c37236Hl2 != null) {
                        c37236Hl2.A06 = 0;
                        c37236Hl2.invalidate();
                    }
                    int i = 0;
                    while (true) {
                        handler = c53481QJg.A01;
                        if (i >= 5) {
                            break;
                        }
                        handler.postDelayed(new RRG(c53481QJg, i), i * 1000);
                        i++;
                    }
                    handler.postDelayed(new RNI(c53481QJg), 4000L);
                    handler.postDelayed(new RNJ(c53481QJg), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                }
            }
            c52597Pq4 = this.A0L;
            if (c52597Pq4 != null) {
                CountDownTimerC37144HjO countDownTimerC37144HjO = c52597Pq4.A01;
                countDownTimerC37144HjO.cancel();
                c52597Pq4.A00 = SystemClock.elapsedRealtime();
                countDownTimerC37144HjO.start();
            }
            A03(this, C0RG.A01);
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0250  */
    @Override // p000X.InterfaceC55626Rlo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPreviewFrame(C52720PsD c52720PsD) {
        C52871Pur c52871Pur;
        Rect rect;
        PriorityQueue priorityQueue;
        String str;
        C21139A9v c21139A9v;
        C24750yX.A0G(c52720PsD, 0);
        Integer num = this.A0M;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            C52720PsD c52720PsDA00 = Q7U.A00(c52720PsD);
            this.A05 = c52720PsDA00.A03;
            this.A04 = c52720PsDA00.A00;
            QQD qqd = this.A0H;
            HandlerC51359Orf handlerC51359Orf = this.A0I;
            if (qqd == null || handlerC51359Orf == null || this.A0M != num2 || this.A0J != null) {
                return;
            }
            int i = this.A02;
            int i2 = this.A07;
            boolean z = this.A0T;
            C53472QIw c53472QIw = qqd.A09;
            if (c53472QIw == null) {
                QQD.A00(qqd);
                c53472QIw = qqd.A09;
            }
            if (c53472QIw != null) {
                try {
                    SmartCaptureLogger smartCaptureLogger = qqd.A05;
                    smartCaptureLogger.qplMarkerStart(33888866);
                    smartCaptureLogger.qplMarkerAnnotate(33888866, "event", "track");
                    smartCaptureLogger.qplMarkerAnnotate(33888866, "tracker", qqd.A06);
                    byte[] bArr = c52720PsDA00.A0A;
                    if (bArr == null) {
                        c21139A9v = null;
                    } else {
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        QXQ qxq = new QXQ();
                        qxq.A01 = -1;
                        qxq.A0A = null;
                        qxq.A0C = null;
                        int i3 = c52720PsDA00.A01;
                        int i4 = c52720PsDA00.A03;
                        int i5 = c52720PsDA00.A00;
                        float[] fArr = c52720PsDA00.A0B;
                        Pair pair = c52720PsDA00.A05;
                        Float f = c52720PsDA00.A06;
                        float fFloatValue = f != null ? f.floatValue() : 0.0f;
                        Long l = c52720PsDA00.A08;
                        long jLongValue = l != null ? l.longValue() : 0L;
                        Long l2 = c52720PsDA00.A07;
                        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                        qxq.A0A = bArr;
                        qxq.A03 = i3;
                        qxq.A07 = jElapsedRealtimeNanos;
                        qxq.A09 = false;
                        qxq.A04 = i4;
                        qxq.A02 = i5;
                        qxq.A0B = fArr;
                        qxq.A08 = pair;
                        qxq.A00 = fFloatValue;
                        qxq.A06 = jLongValue;
                        qxq.A05 = jLongValue2;
                        c21139A9v = new C21139A9v(R3Y.A00, qxq);
                    }
                    c52871Pur = null;
                    if (c21139A9v != null) {
                        C52587Ppu c52587Ppu = c53472QIw.A00;
                        EffectServiceHost effectServiceHostA00 = c52587Ppu.A01;
                        if (effectServiceHostA00 == null) {
                            effectServiceHostA00 = c52587Ppu.A02.A00(c52587Ppu.A00);
                            c52587Ppu.A01 = effectServiceHostA00;
                        }
                        effectServiceHostA00.setCameraSensorRotation(i);
                        TrackingResult trackingResultUpdateAndTrackFrame = c52587Ppu.A03.updateAndTrackFrame(c21139A9v, i2, z);
                        C24750yX.A0C(trackingResultUpdateAndTrackFrame);
                        FaceVO[] faceVOArr = trackingResultUpdateAndTrackFrame.mFaceData;
                        if (faceVOArr.length > 0) {
                            FaceVO faceVO = faceVOArr[0];
                            float[] fArr2 = faceVO.mRawHeadMatrix;
                            C24750yX.A0C(fArr2);
                            double dAtan2 = Math.atan2(fArr2[9], fArr2[10]);
                            float f2 = fArr2[0];
                            float f3 = fArr2[4];
                            double d = (-Math.atan2(-fArr2[8], Math.sqrt((f2 * f2) + (f3 * f3)))) + 0.10000000149011612d;
                            double d2 = (((-dAtan2) + 3.141592653589793d) + 3.141592653589793d) % 6.283185307179586d;
                            if (d2 < 0.0d) {
                                d2 += 6.283185307179586d;
                            }
                            float fMax = (float) (Math.max(Math.min(d2 - 3.141592653589793d, 1.5707963267948966d), -1.5707963267948966d) / (-3.141592653589793d));
                            float fMax2 = (float) (Math.max(Math.min(-d, 1.5707963267948966d), -1.5707963267948966d) / (-3.141592653589793d));
                            Rect rect2 = faceVO.mBoundingBox;
                            int i6 = c52720PsDA00.A03;
                            int i7 = c52720PsDA00.A00;
                            c52871Pur = new C52871Pur();
                            c52871Pur.A00 = fMax;
                            c52871Pur.A01 = fMax2;
                            c52871Pur.A04 = rect2;
                            c52871Pur.A03 = i6;
                            c52871Pur.A02 = i7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    smartCaptureLogger.qplMarkerEnd(33888866, true);
                    if (c52871Pur == null) {
                        c52871Pur = null;
                    } else if (c52871Pur.A04 == null) {
                        long j = qqd.A00;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (j == 0) {
                            qqd.A00 = jElapsedRealtime;
                        } else if (jElapsedRealtime - j > 1000) {
                            qqd.A00 = 0L;
                            QQD.A00(qqd);
                        }
                        c52871Pur = null;
                    } else {
                        qqd.A00 = 0L;
                    }
                } catch (Exception e) {
                    SmartCaptureLogger smartCaptureLogger2 = qqd.A05;
                    smartCaptureLogger2.qplMarkerEnd(33888866, false);
                    smartCaptureLogger2.logError("Failed to track face", e);
                    QQD.A00(qqd);
                    c52871Pur = null;
                }
            }
            boolean z2 = this.A0S;
            if (c52871Pur == null) {
                if (z2) {
                    return;
                }
                C52871Pur c52871Pur2 = new C52871Pur();
                c52871Pur2.A00 = 0.0f;
                c52871Pur2.A01 = 0.0f;
                c52871Pur2.A04 = null;
                c52871Pur2.A03 = 0;
                c52871Pur2.A02 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C18N.A1C(handlerC51359Orf, c52871Pur2, 0);
                if (this.A0D.A0W) {
                    this.A0P.get();
                    return;
                }
                return;
            }
            if (z2) {
                return;
            }
            C52801Ptc c52801Ptc = (C52801Ptc) this.A0R.get();
            if (c52801Ptc != null && c52801Ptc.A09 == C0RG.A0Y && (rect = c52871Pur.A04) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis >= c52801Ptc.A01 + 500) {
                    float fAbs = Math.abs(c52871Pur.A00) + Math.abs(c52871Pur.A01);
                    C52457Pnh c52457Pnh = c52801Ptc.A06;
                    List list = c52457Pnh.A00;
                    if (list.isEmpty()) {
                        priorityQueue = c52457Pnh.A01;
                        C52456Png c52456Png = (C52456Png) priorityQueue.peek();
                        if (c52456Png == null || c52456Png.A00 <= fAbs) {
                            str = null;
                            Rect rectA0Y = AbstractC36435HSq.A0Y();
                            rectA0Y.set(rect);
                            if (str != null) {
                                c52801Ptc.A01 = jCurrentTimeMillis;
                                C53032Yd.A03(new RY0(rectA0Y, c52720PsDA00, c52801Ptc, str, 0), C53032Yd.A0C);
                            }
                        } else {
                            priorityQueue.remove(c52456Png);
                            str = c52456Png.A01;
                        }
                    } else {
                        str = (String) list.remove(AnonymousClass001.A05(list));
                        priorityQueue = c52457Pnh.A01;
                    }
                    C24750yX.A0G(str, 2);
                    C52456Png c52456Png2 = new C52456Png();
                    c52456Png2.A00 = fAbs;
                    c52456Png2.A01 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    priorityQueue.add(c52456Png2);
                    Rect rectA0Y2 = AbstractC36435HSq.A0Y();
                    rectA0Y2.set(rect);
                    if (str != null) {
                    }
                }
            }
            C18N.A1C(handlerC51359Orf, c52871Pur, 0);
        }
    }
}
