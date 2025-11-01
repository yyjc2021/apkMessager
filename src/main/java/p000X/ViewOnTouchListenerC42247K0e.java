package p000X;

import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.photos.editing.InteractiveMusicStickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.K0e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42247K0e implements View.OnTouchListener {
    public Layer A00;
    public Float A01;
    public Float A02;
    public final /* synthetic */ C42348K4b A03;

    public ViewOnTouchListenerC42247K0e(C42348K4b c42348K4b) {
        this.A03 = c42348K4b;
        Float fA0o = AbstractC22355AkG.A0o();
        this.A01 = fA0o;
        this.A02 = fA0o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0141, code lost:
    
        if (r11 != 0) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0194  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C40911JXo c40911JXo;
        int actionMasked;
        int iA0K;
        int iA0L;
        Layer layerA05;
        C42041JuR c42041JuR;
        EnumC39851Ivw enumC39851Ivw;
        C41630Jkl c41630Jkl;
        boolean z;
        boolean z2;
        int actionIndex;
        int pointerCount;
        int i;
        int pointerCount2;
        boolean zA1S;
        int i2;
        int i3;
        float x;
        float y;
        boolean z3;
        boolean z4;
        C42348K4b c42348K4b;
        ImmutableList immutableListA07;
        int iSignum;
        int i4;
        C42348K4b c42348K4b2 = this.A03;
        boolean zOnTouchEvent = false;
        if (c42348K4b2.A0o && ((c40911JXo = c42348K4b2.A0Q) == null || !AbstractC41100Jc9.A00(c40911JXo.A01.A0s))) {
            C40911JXo c40911JXo2 = c42348K4b2.A0Q;
            if (c40911JXo2 != null && AbstractC061004r.A0I(c40911JXo2.A01.A0s, new EnumC39851Ivw[]{EnumC39851Ivw.A0C, EnumC39851Ivw.A0D})) {
                return false;
            }
            if (motionEvent.getAction() == 0) {
                this.A01 = Float.valueOf(motionEvent.getRawX());
                this.A02 = Float.valueOf(motionEvent.getRawY());
                c42348K4b2.A0m = false;
                c42348K4b2.A0i = false;
                c42348K4b2.A0j = false;
                c42348K4b2.A0h = false;
            }
            if (!c42348K4b2.A0h) {
                float fFloatValue = this.A01.floatValue() - motionEvent.getRawX();
                float fFloatValue2 = this.A02.floatValue() - motionEvent.getRawY();
                double d = (fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2);
                int i5 = c42348K4b2.A06;
                if (d > i5 * i5) {
                    boolean zA1S2 = AbstractC93754aD.A1S((Math.abs(fFloatValue2) > Math.abs(fFloatValue) ? 1 : (Math.abs(fFloatValue2) == Math.abs(fFloatValue) ? 0 : -1)));
                    c42348K4b2.A0i = zA1S2;
                    c42348K4b2.A0j = !zA1S2;
                    c42348K4b2.A0h = true;
                }
            }
            if (motionEvent.getPointerCount() > 1) {
                c42348K4b2.A0m = true;
            }
            C40994JaO c40994JaO = c42348K4b2.A0W;
            if (C0DB.A01(c40994JaO.A01)) {
                C40911JXo c40911JXo3 = c42348K4b2.A0Q;
                Preconditions.checkNotNull(c40911JXo3);
                C39192IiH c39192IiH = c40911JXo3.A01.A0m;
                if (c39192IiH == null || !c39192IiH.A0W()) {
                    C40911JXo c40911JXo4 = c42348K4b2.A0Q;
                    if (c40911JXo4 != null) {
                        if (!C42041JuR.A0M(c40911JXo4.A01)) {
                            return false;
                        }
                        actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0 || (actionMasked == 5 && !c42348K4b2.A0p)) {
                            c42348K4b2.A0g = false;
                            C113475Ty c113475Ty = c42348K4b2.A0b;
                            c113475Ty.A08.A01();
                            if (actionMasked == 5 || motionEvent.getPointerCount() <= 1) {
                                iA0K = AbstractC36435HSq.A0K(motionEvent);
                                iA0L = AbstractC36435HSq.A0L(motionEvent);
                            } else {
                                int pointerCount3 = motionEvent.getPointerCount();
                                float x2 = 0.0f;
                                float y2 = 0.0f;
                                for (int i6 = 0; i6 < pointerCount3; i6++) {
                                    x2 += motionEvent.getX(i6);
                                    y2 += motionEvent.getY(i6);
                                }
                                iA0K = ((int) x2) / pointerCount3;
                                iA0L = ((int) y2) / pointerCount3;
                            }
                            layerA05 = C42348K4b.A05(c42348K4b2, iA0K, iA0L);
                            this.A00 = layerA05;
                            if (layerA05 != null) {
                                if (c42348K4b2.A0a != null) {
                                    c42348K4b2.A0n = C42348K4b.A0F(c42348K4b2, c42348K4b2.A0a, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
                                }
                                c42348K4b2.A09.onTouchEvent(motionEvent);
                                return true;
                            }
                            c113475Ty.A06(layerA05.A00);
                            c113475Ty.A07(this.A00.A00 * 0.95f);
                            c113475Ty.A0A(new C39045IfH(this, 5));
                            c40994JaO.A07(c40994JaO.A02(this.A00));
                            c42348K4b2.A0p = true;
                        }
                        if (!c42348K4b2.A0S()) {
                            c42348K4b2.A0c.A01(motionEvent);
                            C40241J6e c40241J6e = c42348K4b2.A0V;
                            int actionMasked2 = motionEvent.getActionMasked();
                            boolean z5 = actionMasked2 == 1 || actionMasked2 == 3;
                            if (c40241J6e.A0G) {
                                c40241J6e.A0F.A00();
                                c40241J6e.A0G = false;
                            }
                            if (z5) {
                                c40241J6e.A0A = Float.NaN;
                                c40241J6e.A09 = Float.NaN;
                                c40241J6e.A08 = Float.NaN;
                                c40241J6e.A0C = 0;
                                c40241J6e.A0E = 0L;
                            } else {
                                if (actionMasked2 != 0 && actionMasked2 != 6) {
                                    z = false;
                                    if (actionMasked2 == 5) {
                                    }
                                    if (actionMasked2 != 6) {
                                        z2 = true;
                                        actionIndex = motionEvent.getActionIndex();
                                    } else {
                                        z2 = false;
                                        actionIndex = -1;
                                    }
                                    pointerCount = motionEvent.getPointerCount();
                                    int i7 = pointerCount;
                                    if (z2) {
                                        i7 = pointerCount - 1;
                                    }
                                    float x3 = 0.0f;
                                    float y3 = 0.0f;
                                    for (i = 0; i < pointerCount; i++) {
                                        if (actionIndex != i) {
                                            x3 += motionEvent.getX(i);
                                            y3 += motionEvent.getY(i);
                                        }
                                    }
                                    float f = i7;
                                    float f2 = x3 / f;
                                    float f3 = y3 / f;
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    pointerCount2 = motionEvent.getPointerCount();
                                    zA1S = C18O.A1S(((jUptimeMillis - c40241J6e.A0E) > 128L ? 1 : ((jUptimeMillis - c40241J6e.A0E) == 128L ? 0 : -1)));
                                    float f4 = 0.0f;
                                    int i8 = 0;
                                    for (i2 = 0; i2 < pointerCount2; i2++) {
                                        boolean zIsNaN = Float.isNaN(c40241J6e.A08);
                                        int historySize = motionEvent.getHistorySize();
                                        int i9 = historySize + 1;
                                        int i10 = 0;
                                        while (i10 < i9) {
                                            float historicalTouchMajor = i10 < historySize ? motionEvent.getHistoricalTouchMajor(i2, i10) : motionEvent.getTouchMajor(i2);
                                            float f5 = c40241J6e.A0D;
                                            if (historicalTouchMajor < f5) {
                                                historicalTouchMajor = f5;
                                            }
                                            f4 += historicalTouchMajor;
                                            float f6 = c40241J6e.A0A;
                                            if (Float.isNaN(f6) || historicalTouchMajor > f6) {
                                                c40241J6e.A0A = historicalTouchMajor;
                                            }
                                            float f7 = c40241J6e.A09;
                                            if (Float.isNaN(f7) || historicalTouchMajor < f7) {
                                                c40241J6e.A09 = historicalTouchMajor;
                                            }
                                            if (!zIsNaN && ((iSignum = (int) Math.signum(historicalTouchMajor - c40241J6e.A08)) != (i4 = c40241J6e.A0C) || (iSignum == 0 && i4 == 0))) {
                                                c40241J6e.A0C = iSignum;
                                                c40241J6e.A0E = i10 < historySize ? motionEvent.getHistoricalEventTime(i10) : motionEvent.getEventTime();
                                                zA1S = false;
                                            }
                                            i10++;
                                        }
                                        i8 += i9;
                                    }
                                    float f8 = f4 / i8;
                                    if (zA1S) {
                                        float f9 = c40241J6e.A0A;
                                        float f10 = c40241J6e.A09;
                                        float f11 = ((f9 + f10) + f8) / 3.0f;
                                        c40241J6e.A0A = (f9 + f11) / 2.0f;
                                        c40241J6e.A09 = (f10 + f11) / 2.0f;
                                        c40241J6e.A08 = f11;
                                        c40241J6e.A0C = 0;
                                        c40241J6e.A0E = motionEvent.getEventTime();
                                    }
                                    float fA01 = 0.0f;
                                    float fA012 = 0.0f;
                                    for (i3 = 0; i3 < pointerCount; i3++) {
                                        if (actionIndex != i3) {
                                            float f12 = c40241J6e.A08 / 2.0f;
                                            fA01 += AbstractC165607oQ.A01(motionEvent.getX(i3), f2) + f12;
                                            fA012 += AbstractC165607oQ.A01(motionEvent.getY(i3), f3) + f12;
                                        }
                                    }
                                    float f13 = fA01 / f;
                                    float f14 = fA012 / f;
                                    if (pointerCount <= 1) {
                                        x = motionEvent.getX(1) - motionEvent.getX(0);
                                        y = motionEvent.getY(1) - motionEvent.getY(0);
                                    } else {
                                        x = 0.0f;
                                        y = 0.0f;
                                    }
                                    float f15 = f13 * 2.0f;
                                    float f16 = f14 * 2.0f;
                                    float fSqrt = (float) Math.sqrt((f15 * f15) + (f16 * f16));
                                    z3 = c40241J6e.A0G;
                                    z4 = z3;
                                    c40241J6e.A02 = f2;
                                    c40241J6e.A03 = f3;
                                    if (z3) {
                                        if (fSqrt < c40241J6e.A0B || z) {
                                            c40241J6e.A0F.A00();
                                            c40241J6e.A0G = false;
                                            z4 = false;
                                        }
                                        int i11 = c40241J6e.A0B;
                                        if (!z4 && fSqrt >= i11 && (z3 || Math.abs(AbstractC36439HSu.A00(c40241J6e.A05, c40241J6e.A04, y, x)) > 3.0f)) {
                                            c40241J6e.A00 = x;
                                            c40241J6e.A06 = x;
                                            c40241J6e.A01 = y;
                                            c40241J6e.A07 = y;
                                            C41658JlH c41658JlH = c40241J6e.A0F;
                                            int i12 = (int) c40241J6e.A02;
                                            int i13 = (int) c40241J6e.A03;
                                            c42348K4b = c41658JlH.A00;
                                            immutableListA07 = C42348K4b.A07(c42348K4b, i12, i13);
                                            z4 = true;
                                            if (immutableListA07 == null && !immutableListA07.isEmpty()) {
                                                if (!c42348K4b.A0v) {
                                                    C4GG it = immutableListA07.iterator();
                                                    while (it.hasNext()) {
                                                        Layer layerA0w = AbstractC36435HSq.A0w(it);
                                                        if (C42348K4b.A03(c42348K4b, layerA0w, i12, i13) != null) {
                                                            C42348K4b.A09(C42348K4b.A03(c42348K4b, layerA0w, i12, i13), c42348K4b, layerA0w);
                                                        }
                                                    }
                                                }
                                                c42348K4b.A0u = true;
                                            } else if (c42348K4b.A0a != null || !c42348K4b.A0n) {
                                                z4 = false;
                                            }
                                            c40241J6e.A0G = z4;
                                        }
                                        if (actionMasked2 == 2) {
                                            c40241J6e.A00 = x;
                                            c40241J6e.A01 = y;
                                            if (z4) {
                                                C42348K4b c42348K4b3 = c40241J6e.A0F.A00;
                                                if (c42348K4b3.A0p) {
                                                    ImmutableList immutableList = c42348K4b3.A0W.A01;
                                                    if (immutableList != null && !immutableList.isEmpty()) {
                                                        C4GG it2 = immutableList.iterator();
                                                        while (it2.hasNext()) {
                                                            Layer layerA0w2 = AbstractC36435HSq.A0w(it2);
                                                            Preconditions.checkNotNull(c42348K4b3.A0f.get(layerA0w2));
                                                            layerA0w2.A08(-AbstractC36439HSu.A00(c40241J6e.A07, c40241J6e.A06, c40241J6e.A01, c40241J6e.A00));
                                                        }
                                                    }
                                                } else {
                                                    AbstractC42001JtZ abstractC42001JtZ = c42348K4b3.A0a;
                                                    if (abstractC42001JtZ != null && c42348K4b3.A0n) {
                                                        float f17 = -AbstractC36439HSu.A00(c40241J6e.A07, c40241J6e.A06, y, x);
                                                        abstractC42001JtZ.A06.A08(f17);
                                                        C38792Ia7 c38792Ia7 = c42348K4b3.A0U;
                                                        if (c38792Ia7 != null) {
                                                            c38792Ia7.A06.A08(f17);
                                                        }
                                                    }
                                                }
                                            }
                                            c40241J6e.A06 = c40241J6e.A00;
                                            c40241J6e.A07 = c40241J6e.A01;
                                        }
                                    }
                                    if (z) {
                                        c40241J6e.A00 = x;
                                        c40241J6e.A06 = x;
                                        c40241J6e.A04 = x;
                                        c40241J6e.A01 = y;
                                        c40241J6e.A07 = y;
                                        c40241J6e.A05 = y;
                                    }
                                    int i112 = c40241J6e.A0B;
                                    if (!z4) {
                                        c40241J6e.A00 = x;
                                        c40241J6e.A06 = x;
                                        c40241J6e.A01 = y;
                                        c40241J6e.A07 = y;
                                        C41658JlH c41658JlH2 = c40241J6e.A0F;
                                        int i122 = (int) c40241J6e.A02;
                                        int i132 = (int) c40241J6e.A03;
                                        c42348K4b = c41658JlH2.A00;
                                        immutableListA07 = C42348K4b.A07(c42348K4b, i122, i132);
                                        z4 = true;
                                        if (immutableListA07 == null) {
                                        }
                                        if (c42348K4b.A0a != null) {
                                        }
                                        z4 = false;
                                        c40241J6e.A0G = z4;
                                    }
                                    if (actionMasked2 == 2) {
                                    }
                                }
                                z = true;
                                if (actionMasked2 != 6) {
                                }
                                pointerCount = motionEvent.getPointerCount();
                                int i72 = pointerCount;
                                if (z2) {
                                }
                                float x32 = 0.0f;
                                float y32 = 0.0f;
                                while (i < pointerCount) {
                                }
                                float f18 = i72;
                                float f22 = x32 / f18;
                                float f32 = y32 / f18;
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                pointerCount2 = motionEvent.getPointerCount();
                                zA1S = C18O.A1S(((jUptimeMillis2 - c40241J6e.A0E) > 128L ? 1 : ((jUptimeMillis2 - c40241J6e.A0E) == 128L ? 0 : -1)));
                                float f42 = 0.0f;
                                int i82 = 0;
                                while (i2 < pointerCount2) {
                                }
                                float f82 = f42 / i82;
                                if (zA1S) {
                                }
                                float fA013 = 0.0f;
                                float fA0122 = 0.0f;
                                while (i3 < pointerCount) {
                                }
                                float f132 = fA013 / f18;
                                float f142 = fA0122 / f18;
                                if (pointerCount <= 1) {
                                }
                                float f152 = f132 * 2.0f;
                                float f162 = f142 * 2.0f;
                                float fSqrt2 = (float) Math.sqrt((f152 * f152) + (f162 * f162));
                                z3 = c40241J6e.A0G;
                                z4 = z3;
                                c40241J6e.A02 = f22;
                                c40241J6e.A03 = f32;
                                if (z3) {
                                }
                                if (z) {
                                }
                                int i1122 = c40241J6e.A0B;
                                if (!z4) {
                                }
                                if (actionMasked2 == 2) {
                                }
                            }
                        }
                        boolean z6 = c42348K4b2.A0p;
                        GestureDetector gestureDetector = c42348K4b2.A09;
                        if (z6) {
                            gestureDetector.onTouchEvent(motionEvent);
                            if (actionMasked == 1 && !c42348K4b2.A0S()) {
                                c42348K4b2.A0p = false;
                                c42348K4b2.A0s = false;
                                C40911JXo c40911JXo5 = c42348K4b2.A0Q;
                                if (c40911JXo5 != null && (enumC39851Ivw = (c42041JuR = c40911JXo5.A01).A0s) != EnumC39851Ivw.A0M && enumC39851Ivw != EnumC39851Ivw.A02 && enumC39851Ivw != EnumC39851Ivw.A0L) {
                                    C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
                                }
                                if (this.A00 != null) {
                                    C113475Ty c113475Ty2 = c42348K4b2.A0b;
                                    c113475Ty2.A06(r0.A00);
                                    c113475Ty2.A07(this.A00.A00 * 1.0526316f);
                                }
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                C4GG it3 = c42348K4b2.A0d.iterator();
                                while (it3.hasNext()) {
                                    AbstractC42001JtZ abstractC42001JtZ2 = (AbstractC42001JtZ) it3.next();
                                    if (abstractC42001JtZ2 != null && abstractC42001JtZ2.A01) {
                                        arrayListA0t.add(abstractC42001JtZ2.A06);
                                    }
                                }
                                if (!arrayListA0t.isEmpty()) {
                                    c42348K4b2.A0B.performHapticFeedback(1);
                                }
                                Iterator it4 = arrayListA0t.iterator();
                                while (it4.hasNext()) {
                                    Layer layerA0w3 = AbstractC36435HSq.A0w(it4);
                                    c40994JaO.A06(layerA0w3);
                                    C40911JXo c40911JXo6 = c42348K4b2.A0Q;
                                    if (c40911JXo6 != null && (layerA0w3 instanceof InteractiveMusicStickerLayer)) {
                                        c40911JXo6.A01.A0d();
                                    }
                                }
                            }
                            return true;
                        }
                        zOnTouchEvent = gestureDetector.onTouchEvent(motionEvent);
                        if (!zOnTouchEvent && ((actionMasked == 1 || actionMasked == 3) && (c41630Jkl = c42348K4b2.A0S) != null && c42348K4b2.A0i)) {
                            c41630Jkl.A07 = true;
                            c41630Jkl.A01 = Math.round(r1) - c41630Jkl.A00;
                            C41630Jkl.A00(c41630Jkl);
                            C113475Ty c113475Ty3 = c41630Jkl.A06;
                            c113475Ty3.A06(0.0d);
                            c113475Ty3.A07(c41630Jkl.A01);
                            return zOnTouchEvent;
                        }
                    }
                } else {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0) {
                    }
                    c42348K4b2.A0g = false;
                    C113475Ty c113475Ty4 = c42348K4b2.A0b;
                    c113475Ty4.A08.A01();
                    if (actionMasked == 5) {
                    }
                    iA0K = AbstractC36435HSq.A0K(motionEvent);
                    iA0L = AbstractC36435HSq.A0L(motionEvent);
                    layerA05 = C42348K4b.A05(c42348K4b2, iA0K, iA0L);
                    this.A00 = layerA05;
                    if (layerA05 != null) {
                    }
                }
            }
        }
        return zOnTouchEvent;
    }
}
