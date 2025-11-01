package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import com.facebook.orca.R$dimen.C01882;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.QmJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C54021QmJ {
    public static final int GESTURE_TYPE_DOUBLE_TAP = 10;
    public static final int GESTURE_TYPE_DOUBLE_TAP_EVENT = 11;
    public static final int GESTURE_TYPE_DOWN = 9;
    public static final int GESTURE_TYPE_FLING = 7;
    public static final int GESTURE_TYPE_LONG_PRESS = 6;
    public static final int GESTURE_TYPE_MOVE = 13;
    public static final int GESTURE_TYPE_MULTI_FINGER_TAP = 4;
    public static final int GESTURE_TYPE_ROTATE = 2;
    public static final int GESTURE_TYPE_SCALE = 1;
    public static final int GESTURE_TYPE_SCROLL = 0;
    public static final int GESTURE_TYPE_SHOVE = 3;
    public static final int GESTURE_TYPE_SHOW_PRESS = 8;
    public static final int GESTURE_TYPE_SIDEWAYS_SHOVE = 14;
    public static final int GESTURE_TYPE_SINGLE_TAP_CONFIRMED = 12;
    public static final int GESTURE_TYPE_SINGLE_TAP_UP = 5;
    public final List detectors;
    public final PaL moveGestureDetector;
    public final PaH multiFingerTapGestureDetector;
    public final List mutuallyExclusiveGestures;
    public final PaI rotateGestureDetector;
    public final PaJ shoveGestureDetector;
    public final PaK sidewaysShoveGestureDetector;
    public final PaG standardGestureDetector;
    public final PaM standardScaleGestureDetector;

    public C54021QmJ(Context context) {
        this(context, true);
    }

    private void initDefaultThresholds() {
        for (QQ6 qq6 : this.detectors) {
            boolean z = qq6 instanceof PaH;
            if (z) {
                PaO paO = (PaO) qq6;
                paO.A00 = ((QQ6) paO).A01.getResources().getDimension(C01882._name_removed__res_0x7f19003e);
            }
            if (qq6 instanceof PaM) {
                PaM paM = (PaM) qq6;
                paM.A01 = ((QQ6) paM).A01.getResources().getDimension(C01882._name_removed__res_0x7f19000c);
            }
            if (qq6 instanceof PaJ) {
                PaJ paJ = (PaJ) qq6;
                paJ.A02 = ((QQ6) paJ).A01.getResources().getDimension(C01882._name_removed__res_0x7f19000e);
                paJ.A01 = 20.0f;
            }
            if (qq6 instanceof PaK) {
                PaK paK = (PaK) qq6;
                paK.A02 = ((QQ6) paK).A01.getResources().getDimension(C01882._name_removed__res_0x7f19000e);
                paK.A01 = 20.0f;
            }
            if (z) {
                PaH paH = (PaH) qq6;
                paH.A00 = ((QQ6) paH).A01.getResources().getDimension(C01882._name_removed__res_0x7f19001f);
                paH.A02 = 150L;
            }
            if (qq6 instanceof PaI) {
                ((PaI) qq6).A00 = 15.3f;
            }
        }
    }

    public List getDetectors() {
        return this.detectors;
    }

    public PaL getMoveGestureDetector() {
        return this.moveGestureDetector;
    }

    public PaH getMultiFingerTapGestureDetector() {
        return this.multiFingerTapGestureDetector;
    }

    public List getMutuallyExclusiveGestures() {
        return this.mutuallyExclusiveGestures;
    }

    public PaI getRotateGestureDetector() {
        return this.rotateGestureDetector;
    }

    public PaJ getShoveGestureDetector() {
        return this.shoveGestureDetector;
    }

    public PaK getSidewaysShoveGestureDetector() {
        return this.sidewaysShoveGestureDetector;
    }

    public PaG getStandardGestureDetector() {
        return this.standardGestureDetector;
    }

    public PaM getStandardScaleGestureDetector() {
        return this.standardScaleGestureDetector;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        for (QQ6 qq6 : this.detectors) {
            if (motionEvent != null) {
                MotionEvent motionEvent2 = qq6.A03;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                    qq6.A03 = null;
                }
                MotionEvent motionEvent3 = qq6.A02;
                if (motionEvent3 != null) {
                    qq6.A03 = MotionEvent.obtain(motionEvent3);
                    qq6.A02.recycle();
                    qq6.A02 = null;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                qq6.A02 = motionEventObtain;
                qq6.A00 = motionEventObtain.getEventTime() - qq6.A02.getDownTime();
                if (qq6.A05(motionEvent)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public void removeMoveGestureListener() {
        this.moveGestureDetector.A06 = null;
    }

    public void removeMultiFingerTapGestureListener() {
        this.multiFingerTapGestureDetector.A06 = null;
    }

    public void removeRotateGestureListener() {
        this.rotateGestureDetector.A06 = null;
    }

    public void removeShoveGestureListener() {
        this.shoveGestureDetector.A06 = null;
    }

    public void removeSidewaysShoveGestureListener() {
        this.sidewaysShoveGestureDetector.A06 = null;
    }

    public void removeStandardGestureListener() {
        this.standardGestureDetector.A06 = null;
    }

    public void removeStandardScaleGestureListener() {
        ((QQ6) this.standardScaleGestureDetector).A06 = null;
    }

    public void setMoveGestureListener(InterfaceC55886Rrh interfaceC55886Rrh) {
        this.moveGestureDetector.A06 = interfaceC55886Rrh;
    }

    public void setMultiFingerTapGestureListener(InterfaceC55764Ro8 interfaceC55764Ro8) {
        this.multiFingerTapGestureDetector.A06 = interfaceC55764Ro8;
    }

    public void setMutuallyExclusiveGestures(List list) {
        this.mutuallyExclusiveGestures.clear();
        this.mutuallyExclusiveGestures.addAll(list);
    }

    public void setRotateGestureListener(InterfaceC55887Rri interfaceC55887Rri) {
        this.rotateGestureDetector.A06 = interfaceC55887Rri;
    }

    public void setShoveGestureListener(InterfaceC55888Rrj interfaceC55888Rrj) {
        this.shoveGestureDetector.A06 = interfaceC55888Rrj;
    }

    public void setSidewaysShoveGestureListener(InterfaceC55591Rky interfaceC55591Rky) {
        this.sidewaysShoveGestureDetector.A06 = interfaceC55591Rky;
    }

    public void setStandardGestureListener(InterfaceGestureDetectorOnGestureListenerC56104Rw4 interfaceGestureDetectorOnGestureListenerC56104Rw4) {
        this.standardGestureDetector.A06 = interfaceGestureDetectorOnGestureListenerC56104Rw4;
    }

    public void setStandardScaleGestureListener(InterfaceC55889Rrk interfaceC55889Rrk) {
        ((QQ6) this.standardScaleGestureDetector).A06 = interfaceC55889Rrk;
    }

    public C54021QmJ(Context context, List list, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.mutuallyExclusiveGestures = arrayListA0t;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        this.detectors = arrayListA0t2;
        arrayListA0t.addAll(list);
        PaI paI = new PaI(context, this);
        this.rotateGestureDetector = paI;
        PaM paM = new PaM(context, this);
        ScaleGestureDetectorOnScaleGestureListenerC54151QxD scaleGestureDetectorOnScaleGestureListenerC54151QxD = new ScaleGestureDetectorOnScaleGestureListenerC54151QxD(paM);
        paM.A03 = scaleGestureDetectorOnScaleGestureListenerC54151QxD;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, scaleGestureDetectorOnScaleGestureListenerC54151QxD);
        paM.A04 = scaleGestureDetector;
        try {
            Class<?> cls = scaleGestureDetector.getClass();
            Field declaredField = cls.getDeclaredField("mMinSpan");
            declaredField.setAccessible(true);
            Context context2 = ((QQ6) paM).A01;
            declaredField.set(scaleGestureDetector, Integer.valueOf((int) context2.getResources().getDimension(C01882._name_removed__res_0x7f190108)));
            Field declaredField2 = cls.getDeclaredField("mSpanSlop");
            declaredField2.setAccessible(true);
            declaredField2.set(scaleGestureDetector, Integer.valueOf(ViewConfiguration.get(context2).getScaledTouchSlop()));
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        this.standardScaleGestureDetector = paM;
        PaJ paJ = new PaJ(context, this);
        this.shoveGestureDetector = paJ;
        PaK paK = new PaK(context, this);
        this.sidewaysShoveGestureDetector = paK;
        PaH paH = new PaH(context, this);
        this.multiFingerTapGestureDetector = paH;
        PaL paL = new PaL(context, this);
        paL.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.moveGestureDetector = paL;
        PaG paG = new PaG();
        paG.A07 = true;
        ((QQ6) paG).A01 = context;
        paG.A04 = AbstractC50864Ofz.A0X(context);
        paG.A05 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        RFV rfv = new RFV(paG);
        paG.A01 = rfv;
        paG.A00 = new C0RD(context, rfv);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.standardGestureDetector = paG;
        arrayListA0t2.add(paI);
        arrayListA0t2.add(paM);
        arrayListA0t2.add(paJ);
        arrayListA0t2.add(paK);
        arrayListA0t2.add(paH);
        arrayListA0t2.add(paL);
        arrayListA0t2.add(paG);
        if (z) {
            initDefaultThresholds();
        }
    }

    public final void setMutuallyExclusiveGestures(Set... setArr) {
        setMutuallyExclusiveGestures(Arrays.asList(setArr));
    }

    public C54021QmJ(Context context, boolean z) {
        this(context, AnonymousClass001.A0t(), z);
    }

    public C54021QmJ(Context context, Set... setArr) {
        this(context, Arrays.asList(setArr), true);
    }
}
