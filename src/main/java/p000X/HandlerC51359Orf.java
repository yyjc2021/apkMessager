package p000X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.Interpolator;
import com.facebook.smartcapture.diagnostic.Color;
import com.facebook.smartcapture.diagnostic.DiagnosticInfo;
import com.facebook.smartcapture.diagnostic.ImageAnnotation;
import com.facebook.smartcapture.diagnostic.PointAnnotation;
import com.facebook.smartcapture.diagnostic.PolygonAnnotation;
import com.facebook.smartcapture.diagnostic.SegmentAnnotation;
import com.facebook.smartcapture.diagnostic.TextAnnotation;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;
import com.facebook.smartcapture.view.SelfieCaptureActivity;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Orf */
/* loaded from: classes10.dex */
public final class HandlerC51359Orf extends Handler {
    public C52871Pur A00;
    public C52871Pur A01;
    public WeakReference A02;
    public boolean A03;

    private final float A00(EnumC39886IwV enumC39886IwV, float f, float f2) {
        float f3;
        float f4;
        float f5;
        if (f == 0.0f && f2 == 0.0f) {
            return 0.0f;
        }
        C52871Pur c52871Pur = this.A00;
        if (c52871Pur != null) {
            f3 = c52871Pur.A00;
            f4 = 15.384616f;
        } else {
            f3 = 0.0f;
            f4 = 12.5f;
        }
        int iOrdinal = enumC39886IwV.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                f5 = (f - f3) * f4;
            } else if (iOrdinal != 2) {
                f5 = (-(f - f3)) * 20.0f;
            }
            return AbstractC50864Ofz.A01(1.0f, f5, 0.0f);
        }
        f2 = -f2;
        f5 = f2 * 14.285714f;
        return AbstractC50864Ofz.A01(1.0f, f5, 0.0f);
    }

    public static final PolygonAnnotation A01(Rect rect, Color color, Color color2, int i) {
        return new PolygonAnnotation(new Point[]{new Point(rect.left, rect.top), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom), new Point(rect.left, rect.bottom)}, color, i, color2);
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x022a A[PHI: r0
      0x022a: PHI (r0v4 float) = (r0v3 float), (r0v62 float) binds: [B:263:0x0223, B:265:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0263  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        R2L r2l;
        EnumC39886IwV enumC39886IwVA04;
        EnumC39886IwV enumC39886IwVA042;
        EnumC39886IwV enumC39886IwV;
        Runnable rnl;
        String str;
        InterfaceC55915RsI interfaceC55915RsIA00;
        Integer num;
        String str2;
        C24750yX.A0G(message, 0);
        if (!this.A03 || (r2l = (R2L) this.A02.get()) == null) {
            return;
        }
        Object obj = message.obj;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.smartcapture.facetracker.DetectedFace");
        C52871Pur c52871Pur = (C52871Pur) obj;
        float f = c52871Pur.A00;
        float f2 = c52871Pur.A01;
        EnumC39886IwV enumC39886IwV2 = EnumC39886IwV.A03;
        float fA00 = A00(enumC39886IwV2, f, f2);
        EnumC39886IwV enumC39886IwV3 = EnumC39886IwV.A05;
        float fA002 = A00(enumC39886IwV3, f, f2);
        EnumC39886IwV enumC39886IwV4 = EnumC39886IwV.A04;
        float fA003 = A00(enumC39886IwV4, f, f2);
        EnumC39886IwV enumC39886IwV5 = EnumC39886IwV.A02;
        float fA004 = A00(enumC39886IwV5, f, f2);
        this.A01 = c52871Pur;
        Rect rect = c52871Pur.A04;
        int i = c52871Pur.A03;
        int i2 = c52871Pur.A02;
        InterfaceC55915RsI interfaceC55915RsIA002 = R2L.A00(r2l);
        if (interfaceC55915RsIA002 != null) {
            InterfaceC55985Rtm interfaceC55985Rtm = r2l.A0G;
            boolean zBXQ = interfaceC55985Rtm.BXQ();
            SelfieCaptureActivity selfieCaptureActivity = (SelfieCaptureActivity) interfaceC55915RsIA002;
            C51407Osf c51407Osf = selfieCaptureActivity.A01;
            C24750yX.A0F(c51407Osf);
            View view = c51407Osf.mView;
            int width = view == null ? 0 : view.getWidth();
            C51407Osf c51407Osf2 = selfieCaptureActivity.A01;
            C24750yX.A0F(c51407Osf2);
            View view2 = c51407Osf2.mView;
            interfaceC55985Rtm.CMF(i, i2, width, view2 == null ? 0 : view2.getHeight());
            interfaceC55985Rtm.C4D(rect);
            boolean zBXQ2 = interfaceC55985Rtm.BXQ();
            if (!zBXQ) {
                R2L.A03(r2l, zBXQ2 ? C0RG.A0Y : C0RG.A0C);
            } else if (!zBXQ2) {
                R2L.A03(r2l, C0RG.A0C);
                Q7X.A00((Context) r2l.A0Q.get(), true);
            }
            InterfaceC55915RsI interfaceC55915RsIA003 = R2L.A00(r2l);
            if (interfaceC55915RsIA003 != null) {
                InterfaceC55985Rtm interfaceC55985Rtm2 = r2l.A0G;
                if (interfaceC55985Rtm2 instanceof C54508R8r) {
                    if (!interfaceC55985Rtm2.BXO()) {
                        if (!interfaceC55985Rtm2.BXP()) {
                            num = interfaceC55985Rtm2.BXN() ? C0RG.A0Y : C0RG.A00;
                        }
                        num = C0RG.A0C;
                    }
                    num = C0RG.A0N;
                } else {
                    Boolean bool = r2l.A0D.A0J;
                    Boolean boolA0K = AnonymousClass001.A0K();
                    if (C24750yX.areEqual(bool, boolA0K) && r2l.A0G.BXP()) {
                        num = C0RG.A0C;
                    } else if (C24750yX.areEqual(bool, boolA0K) && r2l.A0G.BXO()) {
                        num = C0RG.A0N;
                    } else {
                        InterfaceC55985Rtm interfaceC55985Rtm3 = r2l.A0G;
                        if (!interfaceC55985Rtm3.BXN()) {
                            if (interfaceC55985Rtm3.BXQ()) {
                                num = C0RG.A01;
                            }
                        }
                    }
                }
                C24750yX.A0G(num, 0);
                AbstractC39018Ieq abstractC39018Ieq = ((SelfieCaptureActivity) interfaceC55915RsIA003).A05;
                str = "cameraOverlayFragment";
                if (abstractC39018Ieq != null) {
                    if (!SelfieCaptureActivity.A0C(abstractC39018Ieq)) {
                        abstractC39018Ieq.A00(num);
                    }
                    C52801Ptc c52801Ptc = (C52801Ptc) r2l.A0R.get();
                    if (c52801Ptc != null) {
                        c52801Ptc.A09 = num;
                        if (num == C0RG.A0Y && (str2 = c52801Ptc.A0B) != null && !c52801Ptc.A0D) {
                            C53959Qjv.A01(str2);
                            c52801Ptc.A0D = false;
                            c52801Ptc.A0D = true;
                            C51407Osf c51407Osf3 = c52801Ptc.A04;
                            R2O r2o = new R2O(c52801Ptc);
                            JU6 ju6 = new JU6();
                            ju6.A05 = false;
                            ju6.A07 = true;
                            ju6.A06 = false;
                            R7L r7lA00 = c51407Osf3.A00();
                            r7lA00.AAM("LiteCameraController must be initialized before taking photo.");
                            ((L6J) R7L.A02(r7lA00, L6J.A01)).DEc(ju6, r2o, null);
                        }
                    }
                    if (rect == null && (interfaceC55915RsIA00 = R2L.A00(r2l)) != null && r2l.A0D.A0W) {
                        C53473QIx c53473QIx = r2l.A0K;
                        InterfaceC55985Rtm interfaceC55985Rtm4 = r2l.A0G;
                        C24750yX.A0G(interfaceC55985Rtm4, 0);
                        Rect rect2 = c53473QIx.A00;
                        interfaceC55985Rtm4.Anl(rect2);
                        Rect rect3 = c53473QIx.A01;
                        interfaceC55985Rtm4.Anm(rect3);
                        Rect rect4 = c53473QIx.A02;
                        interfaceC55985Rtm4.Ann(rect4);
                        PolygonAnnotation[] polygonAnnotationArr = {A01(rect4, new Color(0.0f, 0.0f, 0.0f, 0.0f), new Color(1.0f, 0.0f, 0.0f, 0.2f), 5), A01(rect2, new Color(0.0f, 0.5f, 0.0f, 0.8f), new Color(0.0f, 0.5f, 0.0f, 0.2f), 3), A01(rect3, new Color(0.0f, 0.0f, 0.5f, 0.8f), new Color(0.0f, 0.0f, 0.5f, 0.2f), 3)};
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Rotation: X:");
                        sbA0k.append(f);
                        sbA0k.append(" Y:");
                        sbA0k.append(f2);
                        new DiagnosticInfo(new ImageAnnotation[0], polygonAnnotationArr, new PointAnnotation[0], new SegmentAnnotation[0], new TextAnnotation[]{new TextAnnotation(sbA0k.toString(), new Point(10, 10), new Color(0.0f, 0.0f, 0.0f, 1.0f), new Color(1.0f, 1.0f, 1.0f, 1.0f), 18)});
                        SelfieCaptureActivity selfieCaptureActivity2 = (SelfieCaptureActivity) interfaceC55915RsIA00;
                        C51407Osf c51407Osf4 = selfieCaptureActivity2.A01;
                        C24750yX.A0F(c51407Osf4);
                        View view3 = c51407Osf4.mView;
                        if (view3 != null) {
                            view3.getHeight();
                        }
                        C51407Osf c51407Osf5 = selfieCaptureActivity2.A01;
                        C24750yX.A0F(c51407Osf5);
                        View view4 = c51407Osf5.mView;
                        if (view4 != null) {
                            view4.getWidth();
                        }
                        C24750yX.A0F(null);
                        throw AnonymousClass001.A0R("setDiagnosticInfo");
                    }
                    enumC39886IwVA04 = r2l.A04();
                    float f3 = fA00;
                    if (enumC39886IwVA04 == enumC39886IwV2) {
                        f3 = 0.0f;
                        float f4 = fA002;
                        if (enumC39886IwVA04 != enumC39886IwV3) {
                            f4 = 0.0f;
                        }
                        float f5 = f3 + f4 + (enumC39886IwVA04 == enumC39886IwV4 ? fA003 : 0.0f) + (enumC39886IwVA04 == enumC39886IwV5 ? fA004 : 0.0f);
                        boolean zA1S = C18O.A1S((f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1)));
                        if (f == 0.0f) {
                            boolean z = f2 == 0.0f;
                            if (AbstractC165607oQ.A01(f, r2l.A00) < 0.02f) {
                                boolean z2 = AbstractC165607oQ.A01(f2, r2l.A01) < 0.02f;
                                boolean z3 = enumC39886IwVA04 == r2l.A0B;
                                if (!z && (!z2 || !z3)) {
                                    r2l.A0B = enumC39886IwVA04;
                                    r2l.A00 = f;
                                    r2l.A01 = f2;
                                    r2l.A0N = C0RG.A0j;
                                    InMemoryLogger.LogEntryBuilder logEntryBuilderAddEntry = r2l.A0E.addEntry("FACE_ALIGNED");
                                    logEntryBuilderAddEntry.put("direction", enumC39886IwVA04.text);
                                    BigDecimal bigDecimalValueOf = BigDecimal.valueOf(f);
                                    RoundingMode roundingMode = RoundingMode.HALF_UP;
                                    BigDecimal scale = bigDecimalValueOf.setScale(2, roundingMode);
                                    C24750yX.A0C(scale);
                                    logEntryBuilderAddEntry.put("x", scale);
                                    BigDecimal scale2 = BigDecimal.valueOf(f2).setScale(2, roundingMode);
                                    C24750yX.A0C(scale2);
                                    logEntryBuilderAddEntry.put("y", scale2);
                                    BigDecimal scale3 = BigDecimal.valueOf(f5).setScale(2, roundingMode);
                                    C24750yX.A0C(scale3);
                                    logEntryBuilderAddEntry.put("progress", scale3);
                                    logEntryBuilderAddEntry.submit();
                                }
                                InterfaceC55985Rtm interfaceC55985Rtm5 = r2l.A0G;
                                if (interfaceC55985Rtm5.BXN()) {
                                    R2L.A01(r2l);
                                }
                                InterfaceC55915RsI interfaceC55915RsIA004 = R2L.A00(r2l);
                                if (interfaceC55915RsIA004 != null) {
                                    C24750yX.A0G(enumC39886IwVA04, 0);
                                    AbstractC39018Ieq abstractC39018Ieq2 = ((SelfieCaptureActivity) interfaceC55915RsIA004).A05;
                                    str = "cameraOverlayFragment";
                                    if (abstractC39018Ieq2 != null) {
                                        if (!SelfieCaptureActivity.A0C(abstractC39018Ieq2)) {
                                            C39024Iew c39024Iew = (C39024Iew) abstractC39018Ieq2;
                                            float[] fArr = c39024Iew.A0L;
                                            fArr[0] = fA00;
                                            fArr[1] = fA002;
                                            fArr[2] = fA003;
                                            fArr[3] = fA004;
                                            float[] fArr2 = c39024Iew.A0M;
                                            boolean zA1W = C18O.A1W(enumC39886IwVA04, enumC39886IwV2);
                                            float f6 = fArr[0];
                                            if (!zA1W) {
                                                f6 /= 1.6f;
                                            }
                                            Interpolator interpolator = C39024Iew.A0N;
                                            fArr2[0] = interpolator.getInterpolation(f6);
                                            boolean zA1W2 = C18O.A1W(enumC39886IwVA04, enumC39886IwV3);
                                            float f7 = fArr[1];
                                            if (!zA1W2) {
                                                f7 /= 1.6f;
                                            }
                                            fArr2[1] = interpolator.getInterpolation(f7);
                                            boolean zA1W3 = C18O.A1W(enumC39886IwVA04, enumC39886IwV4);
                                            float f8 = fArr[2];
                                            if (!zA1W3) {
                                                f8 /= 1.6f;
                                            }
                                            fArr2[2] = interpolator.getInterpolation(f8);
                                            boolean z4 = enumC39886IwVA04 == enumC39886IwV5;
                                            float f9 = fArr[3];
                                            if (!z4) {
                                                f9 /= 1.6f;
                                            }
                                            fArr2[3] = interpolator.getInterpolation(f9);
                                            FaceCaptureProgressView faceCaptureProgressView = c39024Iew.A0A;
                                            if (faceCaptureProgressView == null) {
                                                str = "captureProgressView";
                                            } else {
                                                int iOrdinal = enumC39886IwVA04.ordinal();
                                                char c = 1;
                                                if (iOrdinal == 0) {
                                                    c = 0;
                                                } else if (iOrdinal != 1) {
                                                    c = 3;
                                                    if (iOrdinal == 2) {
                                                        c = 2;
                                                    }
                                                }
                                                C24750yX.A0G(fArr2, 1);
                                                faceCaptureProgressView.A03();
                                                faceCaptureProgressView.A09[c] = 1.0f;
                                                faceCaptureProgressView.A0B[c] = fArr2[c];
                                                float[] fArr3 = faceCaptureProgressView.A0A;
                                                System.arraycopy(fArr2, 0, fArr3, 0, fArr2.length);
                                                fArr3[c] = 0.0f;
                                                faceCaptureProgressView.invalidate();
                                            }
                                        }
                                    }
                                }
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (!zA1S || !interfaceC55985Rtm5.BXN() || r2l.A0M != C0RG.A01) {
                                    r2l.A09 = 0L;
                                    return;
                                }
                                if (r2l.A09 <= 0) {
                                    r2l.A09 = jElapsedRealtime;
                                    return;
                                }
                                r2l.A07();
                                if (jElapsedRealtime - r2l.A09 >= r2l.A08) {
                                    r2l.A09 = 0L;
                                    if (!r2l.A08()) {
                                        Q7X.A00((Context) r2l.A0Q.get(), false);
                                        HandlerC51359Orf handlerC51359Orf = r2l.A0I;
                                        if (handlerC51359Orf != null) {
                                            handlerC51359Orf.A03 = false;
                                        }
                                        if (interfaceC55915RsIA004 == null) {
                                            return;
                                        }
                                        enumC39886IwVA042 = r2l.A04();
                                        if (r2l.A08()) {
                                            enumC39886IwV = null;
                                        } else {
                                            List listUnmodifiableList = Collections.unmodifiableList(r2l.A0A.A03);
                                            C24750yX.A0C(listUnmodifiableList);
                                            enumC39886IwV = (EnumC39886IwV) listUnmodifiableList.get(r2l.A03 + 1);
                                        }
                                        rnl = new RNL(r2l);
                                    } else {
                                        if (!r2l.A0D.A0Y) {
                                            r2l.A06();
                                            return;
                                        }
                                        Q7X.A00((Context) r2l.A0Q.get(), false);
                                        HandlerC51359Orf handlerC51359Orf2 = r2l.A0I;
                                        if (handlerC51359Orf2 != null) {
                                            handlerC51359Orf2.A03 = false;
                                        }
                                        if (interfaceC55915RsIA004 == null) {
                                            return;
                                        }
                                        enumC39886IwVA042 = r2l.A04();
                                        rnl = new RNK(r2l);
                                        enumC39886IwV = null;
                                    }
                                    interfaceC55915RsIA004.CWL(enumC39886IwVA042, enumC39886IwV, rnl);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            } else {
                if (rect == null) {
                }
                enumC39886IwVA04 = r2l.A04();
                float f32 = fA00;
                if (enumC39886IwVA04 == enumC39886IwV2) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
