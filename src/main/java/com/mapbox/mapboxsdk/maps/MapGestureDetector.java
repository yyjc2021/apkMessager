package com.mapbox.mapboxsdk.maps;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.os.Handler;
import android.view.MotionEvent;
import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0ID;
import p000X.C54021QmJ;
import p000X.InterfaceC55764Ro8;
import p000X.InterfaceC55886Rrh;
import p000X.InterfaceC55887Rri;
import p000X.InterfaceC55888Rrj;
import p000X.InterfaceC55889Rrk;
import p000X.InterfaceGestureDetectorOnGestureListenerC56104Rw4;
import p000X.PaH;
import p000X.PaI;
import p000X.PaJ;
import p000X.PaL;
import p000X.PaM;
import p000X.PaN;
import p000X.PaO;

/* loaded from: classes10.dex */
public final class MapGestureDetector {
    public final AnnotationManager annotationManager;
    public final CameraChangeDispatcher cameraChangeDispatcher;
    public PointF constantFocalPoint;
    public boolean doubleTapRegistered;
    public C54021QmJ gesturesManager;
    public final Projection projection;
    public Animator rotateAnimator;
    public Animator scaleAnimator;
    public final Transform transform;
    public final UiSettings uiSettings;
    public final CopyOnWriteArrayList onMapClickListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onMapDoubleClickListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onMapLongClickListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onFlingListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onMoveListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onRotateListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onScaleListenerList = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onShoveListenerList = AbstractC50863Ofy.A16();
    public final List scheduledAnimators = AnonymousClass001.A0t();
    public Handler animationsTimeoutHandler = new Handler();
    public final Runnable cancelAnimatorsRunnable = new Runnable() { // from class: com.mapbox.mapboxsdk.maps.MapGestureDetector.1
        @Override // java.lang.Runnable
        public void run() {
            MapGestureDetector.this.cancelAnimators();
        }
    };

    public final class TapGestureListener implements InterfaceC55764Ro8 {
        public TapGestureListener() {
        }

        @Override // p000X.InterfaceC55764Ro8
        public boolean onMultiFingerTap(PaH paH, int i) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (!mapGestureDetector.uiSettings.zoomGesturesEnabled || i != 2) {
                return false;
            }
            mapGestureDetector.transform.cancelTransitions();
            MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(1);
            MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
            PointF pointF = mapGestureDetector2.constantFocalPoint;
            if (pointF == null) {
                pointF = ((PaO) paH).A01;
            }
            mapGestureDetector2.zoomOutAnimated(pointF, false);
            return true;
        }
    }

    public MapGestureDetector(Context context, Transform transform, Projection projection, UiSettings uiSettings, AnnotationManager annotationManager, CameraChangeDispatcher cameraChangeDispatcher) {
        this.annotationManager = annotationManager;
        this.transform = transform;
        this.projection = projection;
        this.uiSettings = uiSettings;
        this.cameraChangeDispatcher = cameraChangeDispatcher;
        if (context != null) {
            initializeGesturesManager(new C54021QmJ(context, true), true);
            initializeGestureListeners(context, true);
        }
    }

    private void cancelAnimator(Animator animator) {
        if (animator == null || !animator.isStarted()) {
            return;
        }
        animator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTransitionsIfRequired() {
        if (noGesturesInProgress()) {
            this.transform.cancelTransitions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator createScaleAnimator(double d, double d2, final PointF pointF, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((float) d, (float) (d + d2));
        valueAnimatorOfFloat.setDuration(j);
        AbstractC36437HSs.A1A(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mapbox.mapboxsdk.maps.MapGestureDetector.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                MapGestureDetector.this.transform.setZoom(AbstractC36438HSt.A04(valueAnimator), pointF);
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.mapboxsdk.maps.MapGestureDetector.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                MapGestureDetector.this.transform.cancelTransitions();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MapGestureDetector.this.dispatchCameraIdle();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                MapGestureDetector.this.transform.cancelTransitions();
                MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(3);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchCameraIdle() {
        if (noGesturesInProgress()) {
            this.transform.invalidateCameraPosition();
            this.cameraChangeDispatcher.onCameraIdle();
        }
    }

    private void doubleTapFinished() {
        if (this.doubleTapRegistered) {
            this.gesturesManager.moveGestureDetector.A07 = true;
            this.doubleTapRegistered = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doubleTapStarted() {
        PaL paL = this.gesturesManager.moveGestureDetector;
        paL.A07 = false;
        paL.A0A();
        this.doubleTapRegistered = true;
    }

    private void initializeGestureListeners(Context context, boolean z) {
        if (z) {
            StandardGestureListener standardGestureListener = new StandardGestureListener(context.getResources().getDimension(C01882._name_removed__res_0x7f19000c));
            MoveGestureListener moveGestureListener = new MoveGestureListener();
            ScaleGestureListener scaleGestureListener = new ScaleGestureListener(context.getResources().getDimension(2132344944));
            RotateGestureListener rotateGestureListener = new RotateGestureListener(context.getResources().getDimension(2132344937), context.getResources().getDimension(2132345097), context.getResources().getDimension(C01882._name_removed__res_0x7f19000c));
            ShoveGestureListener shoveGestureListener = new ShoveGestureListener();
            TapGestureListener tapGestureListener = new TapGestureListener();
            C54021QmJ c54021QmJ = this.gesturesManager;
            c54021QmJ.setStandardGestureListener(standardGestureListener);
            c54021QmJ.setMoveGestureListener(moveGestureListener);
            c54021QmJ.setStandardScaleGestureListener(scaleGestureListener);
            c54021QmJ.setRotateGestureListener(rotateGestureListener);
            c54021QmJ.setShoveGestureListener(shoveGestureListener);
            c54021QmJ.setMultiFingerTapGestureListener(tapGestureListener);
        }
    }

    private void initializeGesturesManager(C54021QmJ c54021QmJ, boolean z) {
        if (z) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Integer numA11 = AbstractC165607oQ.A11();
            hashSetA0x.add(numA11);
            Integer numA0m = AbstractC36436HSr.A0m();
            hashSetA0x.add(numA0m);
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            hashSetA0x2.add(numA11);
            AnonymousClass001.A1J(hashSetA0x2, 2);
            HashSet hashSetA0x3 = AnonymousClass001.A0x();
            hashSetA0x3.add(numA0m);
            AnonymousClass001.A1J(hashSetA0x3, 6);
            c54021QmJ.setMutuallyExclusiveGestures(hashSetA0x, hashSetA0x2, hashSetA0x3);
        }
        this.gesturesManager = c54021QmJ;
    }

    private boolean isZoomValid(double d) {
        return d >= 0.0d && d <= 25.5d;
    }

    private boolean noGesturesInProgress() {
        UiSettings uiSettings = this.uiSettings;
        if (uiSettings.scrollGesturesEnabled && ((PaN) this.gesturesManager.moveGestureDetector).A03) {
            return false;
        }
        if (uiSettings.zoomGesturesEnabled && ((PaN) this.gesturesManager.standardScaleGestureDetector).A03) {
            return false;
        }
        if (uiSettings.rotateGesturesEnabled && ((PaN) this.gesturesManager.rotateGestureDetector).A03) {
            return false;
        }
        return (uiSettings.tiltGesturesEnabled && ((PaN) this.gesturesManager.shoveGestureDetector).A03) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleAnimator(Animator animator) {
        this.scheduledAnimators.add(animator);
        this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
        this.animationsTimeoutHandler.postDelayed(this.cancelAnimatorsRunnable, 150L);
    }

    private void zoomAnimated(boolean z, PointF pointF, boolean z2) {
        cancelAnimator(this.scaleAnimator);
        Animator animatorCreateScaleAnimator = createScaleAnimator(this.transform.nativeMap.getZoom(), z ? 1.0d : -1.0d, pointF, 300L);
        this.scaleAnimator = animatorCreateScaleAnimator;
        if (z2) {
            C0ID.A00(animatorCreateScaleAnimator);
        } else {
            scheduleAnimator(animatorCreateScaleAnimator);
        }
    }

    public void addOnFlingListener(MapboxMap.OnFlingListener onFlingListener) {
        this.onFlingListenerList.add(onFlingListener);
    }

    public void addOnMapClickListener(MapboxMap.OnMapClickListener onMapClickListener) {
        this.onMapClickListenerList.add(onMapClickListener);
    }

    public void addOnMapDoubleClickListener(MapboxMap.OnMapDoubleClickListener onMapDoubleClickListener) {
        this.onMapDoubleClickListenerList.add(onMapDoubleClickListener);
    }

    public void addOnMapLongClickListener(MapboxMap.OnMapLongClickListener onMapLongClickListener) {
        this.onMapLongClickListenerList.add(onMapLongClickListener);
    }

    public void addOnMoveListener(MapboxMap.OnMoveListener onMoveListener) {
        this.onMoveListenerList.add(onMoveListener);
    }

    public void addOnRotateListener(MapboxMap.OnRotateListener onRotateListener) {
        this.onRotateListenerList.add(onRotateListener);
    }

    public void addOnScaleListener(MapboxMap.OnScaleListener onScaleListener) {
        this.onScaleListenerList.add(onScaleListener);
    }

    public void addShoveListener(MapboxMap.OnShoveListener onShoveListener) {
        this.onShoveListenerList.add(onShoveListener);
    }

    public void cancelAnimators() {
        this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
        this.scheduledAnimators.clear();
        cancelAnimator(this.scaleAnimator);
        cancelAnimator(this.rotateAnimator);
        dispatchCameraIdle();
    }

    public C54021QmJ getGesturesManager() {
        return this.gesturesManager;
    }

    public void notifyOnFlingListeners() {
        Iterator it = this.onFlingListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnFlingListener) it.next()).onFling();
        }
    }

    public void notifyOnMapClickListeners(PointF pointF) {
        Iterator it = this.onMapClickListenerList.iterator();
        while (it.hasNext() && !((MapboxMap.OnMapClickListener) it.next()).onMapClick(this.projection.nativeMapView.latLngForPixel(pointF))) {
        }
    }

    public void notifyOnMapDoubleClickListeners(PointF pointF) {
        Iterator it = this.onMapDoubleClickListenerList.iterator();
        while (it.hasNext() && !((MapboxMap.OnMapDoubleClickListener) it.next()).onMapDoubleClick(this.projection.nativeMapView.latLngForPixel(pointF))) {
        }
    }

    public void notifyOnMapLongClickListeners(PointF pointF) {
        Iterator it = this.onMapLongClickListenerList.iterator();
        while (it.hasNext() && !((MapboxMap.OnMapLongClickListener) it.next()).onMapLongClick(this.projection.nativeMapView.latLngForPixel(pointF))) {
        }
    }

    public void notifyOnMoveBeginListeners(PaL paL) {
        Iterator it = this.onMoveListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnMoveListener) it.next()).onMoveBegin(paL);
        }
    }

    public void notifyOnMoveEndListeners(PaL paL) {
        Iterator it = this.onMoveListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnMoveListener) it.next()).onMoveEnd(paL);
        }
    }

    public void notifyOnMoveListeners(PaL paL) {
        Iterator it = this.onMoveListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnMoveListener) it.next()).onMove(paL);
        }
    }

    public void notifyOnRotateBeginListeners(PaI paI) {
        Iterator it = this.onRotateListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnRotateListener) it.next()).onRotateBegin(paI);
        }
    }

    public void notifyOnRotateEndListeners(PaI paI) {
        Iterator it = this.onRotateListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnRotateListener) it.next()).onRotateEnd(paI);
        }
    }

    public void notifyOnRotateListeners(PaI paI) {
        Iterator it = this.onRotateListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnRotateListener) it.next()).onRotate(paI);
        }
    }

    public void notifyOnScaleBeginListeners(PaM paM) {
        Iterator it = this.onScaleListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnScaleListener) it.next()).onScaleBegin(paM);
        }
    }

    public void notifyOnScaleEndListeners(PaM paM) {
        Iterator it = this.onScaleListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnScaleListener) it.next()).onScaleEnd(paM);
        }
    }

    public void notifyOnScaleListeners(PaM paM) {
        Iterator it = this.onScaleListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnScaleListener) it.next()).onScale(paM);
        }
    }

    public void notifyOnShoveBeginListeners(PaJ paJ) {
        Iterator it = this.onShoveListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnShoveListener) it.next()).onShoveBegin(paJ);
        }
    }

    public void notifyOnShoveEndListeners(PaJ paJ) {
        Iterator it = this.onShoveListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnShoveListener) it.next()).onShoveEnd(paJ);
        }
    }

    public void notifyOnShoveListeners(PaJ paJ) {
        Iterator it = this.onShoveListenerList.iterator();
        while (it.hasNext()) {
            ((MapboxMap.OnShoveListener) it.next()).onShove(paJ);
        }
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 2 || motionEvent.getActionMasked() != 8 || !this.uiSettings.zoomGesturesEnabled) {
            return false;
        }
        this.transform.cancelTransitions();
        this.transform.zoomBy(motionEvent.getAxisValue(9), AbstractC36438HSt.A0P(motionEvent));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r1 != 5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || !(motionEvent.getButtonState() == 0 || motionEvent.getButtonState() == 1)) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            cancelAnimators();
            this.transform.setGestureInProgress(true);
        }
        boolean zOnTouchEvent = this.gesturesManager.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.scheduledAnimators.clear();
                this.transform.setGestureInProgress(false);
            }
            doubleTapFinished();
            return zOnTouchEvent;
        }
        doubleTapFinished();
        this.transform.setGestureInProgress(false);
        if (!this.scheduledAnimators.isEmpty()) {
            this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
            Iterator it = this.scheduledAnimators.iterator();
            while (it.hasNext()) {
                C0ID.A00((Animator) it.next());
            }
            this.scheduledAnimators.clear();
            return zOnTouchEvent;
        }
        return zOnTouchEvent;
    }

    public void removeOnFlingListener(MapboxMap.OnFlingListener onFlingListener) {
        this.onFlingListenerList.remove(onFlingListener);
    }

    public void removeOnMapClickListener(MapboxMap.OnMapClickListener onMapClickListener) {
        this.onMapClickListenerList.remove(onMapClickListener);
    }

    public void removeOnMapDoubleClickListener(MapboxMap.OnMapDoubleClickListener onMapDoubleClickListener) {
        this.onMapDoubleClickListenerList.remove(onMapDoubleClickListener);
    }

    public void removeOnMapLongClickListener(MapboxMap.OnMapLongClickListener onMapLongClickListener) {
        this.onMapLongClickListenerList.remove(onMapLongClickListener);
    }

    public void removeOnMoveListener(MapboxMap.OnMoveListener onMoveListener) {
        this.onMoveListenerList.remove(onMoveListener);
    }

    public void removeOnRotateListener(MapboxMap.OnRotateListener onRotateListener) {
        this.onRotateListenerList.remove(onRotateListener);
    }

    public void removeOnScaleListener(MapboxMap.OnScaleListener onScaleListener) {
        this.onScaleListenerList.remove(onScaleListener);
    }

    public void removeShoveListener(MapboxMap.OnShoveListener onShoveListener) {
        this.onShoveListenerList.remove(onShoveListener);
    }

    public void setFocalPoint(PointF pointF) {
        PointF pointF2;
        if (pointF == null && (pointF2 = this.uiSettings.userProvidedFocalPoint) != null) {
            pointF = pointF2;
        }
        this.constantFocalPoint = pointF;
    }

    public void setGesturesManager(Context context, C54021QmJ c54021QmJ, boolean z, boolean z2) {
        initializeGesturesManager(c54021QmJ, z2);
        initializeGestureListeners(context, z);
    }

    public void zoomInAnimated(PointF pointF, boolean z) {
        zoomAnimated(true, pointF, z);
    }

    public void zoomOutAnimated(PointF pointF, boolean z) {
        zoomAnimated(false, pointF, z);
    }

    public final class RotateGestureListener implements InterfaceC55887Rri {
        public final float defaultSpanSinceStartThreshold;
        public final float minimumAngularVelocity;
        public final float minimumScaleSpanWhenRotating;

        public RotateGestureListener(float f, float f2, float f3) {
            this.minimumScaleSpanWhenRotating = f;
            this.minimumAngularVelocity = f2;
            this.defaultSpanSinceStartThreshold = f3;
        }

        private Animator createRotateAnimator(float f, long j, final PointF pointF) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
            valueAnimatorOfFloat.setDuration(j);
            AbstractC36437HSs.A1A(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mapbox.mapboxsdk.maps.MapGestureDetector.RotateGestureListener.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Transform transform = MapGestureDetector.this.transform;
                    double bearing = transform.nativeMap.getBearing() + AbstractC36438HSt.A04(valueAnimator);
                    PointF pointF2 = pointF;
                    transform.setBearing(bearing, pointF2.x, pointF2.y, 0L);
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.mapboxsdk.maps.MapGestureDetector.RotateGestureListener.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    MapGestureDetector.this.transform.cancelTransitions();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    MapGestureDetector.this.dispatchCameraIdle();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    MapGestureDetector.this.transform.cancelTransitions();
                    MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(3);
                }
            });
            return valueAnimatorOfFloat;
        }

        private PointF getRotateFocalPoint(PaI paI) {
            PointF pointF = MapGestureDetector.this.constantFocalPoint;
            return pointF == null ? ((PaO) paI).A01 : pointF;
        }

        @Override // p000X.InterfaceC55887Rri
        public boolean onRotate(PaI paI, float f, float f2) {
            MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(1);
            double bearing = MapGestureDetector.this.transform.nativeMap.getBearing() + f;
            PointF rotateFocalPoint = getRotateFocalPoint(paI);
            MapGestureDetector.this.transform.setBearing(bearing, rotateFocalPoint.x, rotateFocalPoint.y);
            MapGestureDetector.this.notifyOnRotateListeners(paI);
            return true;
        }

        @Override // p000X.InterfaceC55887Rri
        public boolean onRotateBegin(PaI paI) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (!mapGestureDetector.uiSettings.rotateGesturesEnabled) {
                return false;
            }
            mapGestureDetector.cancelTransitionsIfRequired();
            MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
            if (mapGestureDetector2.uiSettings.increaseScaleThresholdWhenRotating) {
                PaM paM = mapGestureDetector2.gesturesManager.standardScaleGestureDetector;
                paM.A01 = this.minimumScaleSpanWhenRotating;
                paM.A0A();
            }
            MapGestureDetector.this.notifyOnRotateBeginListeners(paI);
            return true;
        }

        @Override // p000X.InterfaceC55887Rri
        public void onRotateEnd(PaI paI, float f, float f2, float f3) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (mapGestureDetector.uiSettings.increaseScaleThresholdWhenRotating) {
                mapGestureDetector.gesturesManager.standardScaleGestureDetector.A01 = this.defaultSpanSinceStartThreshold;
            }
            mapGestureDetector.notifyOnRotateEndListeners(paI);
            MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
            if (!mapGestureDetector2.uiSettings.rotateVelocityAnimationEnabled || Math.abs(f3) < this.minimumAngularVelocity) {
                mapGestureDetector2.dispatchCameraIdle();
                return;
            }
            boolean zA1S = AbstractC93754aD.A1S((f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1)));
            float fA01 = AbstractC50864Ofz.A01(20.0f, (float) Math.pow(f3, 2.0d), 1.5f);
            long jLog = (long) (Math.log(1.0f + fA01) * 500.0d);
            if (zA1S) {
                fA01 = -fA01;
            }
            mapGestureDetector2.rotateAnimator = createRotateAnimator(fA01, jLog, getRotateFocalPoint(paI));
            MapGestureDetector mapGestureDetector3 = MapGestureDetector.this;
            mapGestureDetector3.scheduleAnimator(mapGestureDetector3.rotateAnimator);
        }

        public RotateGestureListener() {
        }
    }

    public final class ScaleGestureListener implements InterfaceC55889Rrk {
        public final float minimumVelocity;
        public boolean quickZoom;

        public ScaleGestureListener(float f) {
            this.minimumVelocity = f;
        }

        private double calculateScale(double d, boolean z) {
            double dLog = (float) Math.log((d / 1000.0d) + 1.0d);
            return z ? -dLog : dLog;
        }

        private double getNewZoom(float f, boolean z) {
            double dLog = (Math.log(f) / Math.log(1.5707963267948966d)) * 0.6499999761581421d * MapGestureDetector.this.uiSettings.zoomRate;
            if (z) {
                boolean zA1S = AbstractC93754aD.A1S((dLog > 0.0d ? 1 : (dLog == 0.0d ? 0 : -1)));
                dLog = Math.max(0.0d, Math.min(0.15000000596046448d, Math.abs(dLog)));
                if (zA1S) {
                    return -dLog;
                }
            }
            return dLog;
        }

        private PointF getScaleFocalPoint(PaM paM) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            PointF pointF = mapGestureDetector.constantFocalPoint;
            return pointF == null ? this.quickZoom ? new PointF(mapGestureDetector.uiSettings.getWidth() / 2.0f, MapGestureDetector.this.uiSettings.getHeight() / 2.0f) : ((PaO) paM).A01 : pointF;
        }

        @Override // p000X.InterfaceC55889Rrk
        public boolean onScale(PaM paM) {
            MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(1);
            MapGestureDetector.this.transform.zoomBy(getNewZoom(paM.A04.getScaleFactor(), this.quickZoom), getScaleFocalPoint(paM));
            MapGestureDetector.this.notifyOnScaleListeners(paM);
            return true;
        }

        @Override // p000X.InterfaceC55889Rrk
        public boolean onScaleBegin(PaM paM) {
            boolean zA1P = AnonymousClass001.A1P(((PaO) paM).A04.size(), 1);
            this.quickZoom = zA1P;
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            UiSettings uiSettings = mapGestureDetector.uiSettings;
            if (uiSettings.zoomGesturesEnabled) {
                if (zA1P) {
                    if (uiSettings.quickZoomGesturesEnabled) {
                        PaL paL = mapGestureDetector.gesturesManager.moveGestureDetector;
                        paL.A07 = false;
                        paL.A0A();
                    }
                }
                MapGestureDetector.this.cancelTransitionsIfRequired();
                MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
                if (mapGestureDetector2.uiSettings.increaseRotateThresholdWhenScaling) {
                    mapGestureDetector2.gesturesManager.rotateGestureDetector.A00 = 40.3f;
                }
                mapGestureDetector2.notifyOnScaleBeginListeners(paM);
                return true;
            }
            return false;
        }

        @Override // p000X.InterfaceC55889Rrk
        public void onScaleEnd(PaM paM, float f, float f2) {
            if (this.quickZoom) {
                MapGestureDetector.this.gesturesManager.moveGestureDetector.A07 = true;
            }
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (mapGestureDetector.uiSettings.increaseRotateThresholdWhenScaling) {
                mapGestureDetector.gesturesManager.rotateGestureDetector.A00 = 15.3f;
            }
            mapGestureDetector.notifyOnScaleEndListeners(paM);
            float fAbs = Math.abs(f) + Math.abs(f2);
            MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
            if (!mapGestureDetector2.uiSettings.scaleVelocityAnimationEnabled || fAbs < this.minimumVelocity) {
                mapGestureDetector2.dispatchCameraIdle();
                return;
            }
            double dCalculateScale = calculateScale(fAbs, paM.A05);
            double zoom = mapGestureDetector2.transform.nativeMap.getZoom();
            PointF scaleFocalPoint = getScaleFocalPoint(paM);
            long jAbs = (long) ((Math.abs(dCalculateScale) * 1000.0d) / 4.0d);
            MapGestureDetector mapGestureDetector3 = MapGestureDetector.this;
            mapGestureDetector3.scaleAnimator = mapGestureDetector3.createScaleAnimator(zoom, dCalculateScale, scaleFocalPoint, jAbs);
            MapGestureDetector mapGestureDetector4 = MapGestureDetector.this;
            mapGestureDetector4.scheduleAnimator(mapGestureDetector4.scaleAnimator);
        }

        public ScaleGestureListener() {
        }
    }

    public final class StandardGestureListener implements InterfaceGestureDetectorOnGestureListenerC56104Rw4 {
        public PointF doubleTapFocalPoint;
        public final float doubleTapMovementThreshold;

        public StandardGestureListener(float f) {
            this.doubleTapMovementThreshold = f;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.doubleTapFocalPoint = AbstractC36438HSt.A0P(motionEvent);
                MapGestureDetector.this.doubleTapStarted();
            }
            if (motionEvent.getActionMasked() != 1) {
                return false;
            }
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (mapGestureDetector.uiSettings.doubleTapGesturesEnabled && !mapGestureDetector.onMapDoubleClickListenerList.isEmpty()) {
                MapGestureDetector.this.notifyOnMapDoubleClickListeners(this.doubleTapFocalPoint);
            }
            float fA01 = AbstractC165607oQ.A01(motionEvent.getX(), this.doubleTapFocalPoint.x);
            float y = motionEvent.getY();
            PointF pointF = this.doubleTapFocalPoint;
            float fA012 = AbstractC165607oQ.A01(y, pointF.y);
            float f = this.doubleTapMovementThreshold;
            if (fA01 <= f && fA012 <= f) {
                MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
                UiSettings uiSettings = mapGestureDetector2.uiSettings;
                if (uiSettings.zoomGesturesEnabled && uiSettings.doubleTapGesturesEnabled) {
                    PointF pointF2 = mapGestureDetector2.constantFocalPoint;
                    if (pointF2 != null) {
                        this.doubleTapFocalPoint = pointF2;
                        pointF = pointF2;
                    }
                    mapGestureDetector2.zoomInAnimated(pointF, false);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: onDoubleTapEvent$StandardGestureDetector$SimpleStandardOnGestureListener */
        public boolean m439x65b91300(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            boolean z = false;
            if (mapGestureDetector.uiSettings.scrollGesturesEnabled) {
                mapGestureDetector.notifyOnFlingListeners();
                MapGestureDetector mapGestureDetector2 = MapGestureDetector.this;
                UiSettings uiSettings = mapGestureDetector2.uiSettings;
                if (uiSettings.flingVelocityAnimationEnabled) {
                    float f3 = uiSettings.pixelRatio;
                    double dHypot = Math.hypot(f / f3, f2 / f3);
                    if (dHypot >= 1000.0d) {
                        mapGestureDetector2.transform.cancelTransitions();
                        z = true;
                        MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(1);
                        double pitch = MapGestureDetector.this.transform.nativeMap.getPitch();
                        double d = (pitch != 0.0d ? pitch / 10.0d : 0.0d) + 1.5d;
                        double d2 = f3;
                        MapGestureDetector.this.transform.moveBy((f / d) / d2, (f2 / d) / d2, (long) (((dHypot / 7.0d) / d) + 150.0d));
                    }
                }
            }
            return z;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            MapGestureDetector.this.notifyOnMapLongClickListeners(AbstractC36438HSt.A0P(motionEvent));
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
            if (MapGestureDetector.this.annotationManager.onTap(pointFA0P)) {
                return true;
            }
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (mapGestureDetector.uiSettings.deselectMarkersOnTap) {
                mapGestureDetector.annotationManager.deselectMarkers();
            }
            MapGestureDetector.this.notifyOnMapClickListeners(pointFA0P);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            MapGestureDetector.this.transform.cancelTransitions();
            return true;
        }

        public StandardGestureListener() {
        }
    }

    public final class MoveGestureListener implements InterfaceC55886Rrh {
        public MoveGestureListener() {
        }

        @Override // p000X.InterfaceC55886Rrh
        public boolean onMove(PaL paL, float f, float f2) {
            if (f != 0.0f || f2 != 0.0f) {
                MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(1);
                MapGestureDetector.this.transform.moveBy(-f, -f2, 0L);
                MapGestureDetector.this.notifyOnMoveListeners(paL);
            }
            return true;
        }

        @Override // p000X.InterfaceC55886Rrh
        public boolean onMoveBegin(PaL paL) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (!mapGestureDetector.uiSettings.scrollGesturesEnabled) {
                return false;
            }
            mapGestureDetector.cancelTransitionsIfRequired();
            MapGestureDetector.this.notifyOnMoveBeginListeners(paL);
            return true;
        }

        @Override // p000X.InterfaceC55886Rrh
        public void onMoveEnd(PaL paL, float f, float f2) {
            MapGestureDetector.this.dispatchCameraIdle();
            MapGestureDetector.this.notifyOnMoveEndListeners(paL);
        }

        public MoveGestureListener() {
        }
    }

    public final class ShoveGestureListener implements InterfaceC55888Rrj {
        public ShoveGestureListener() {
        }

        @Override // p000X.InterfaceC55888Rrj
        public boolean onShove(PaJ paJ, float f, float f2) {
            MapGestureDetector.this.cameraChangeDispatcher.onCameraMoveStarted(1);
            MapGestureDetector.this.transform.setTilt(Double.valueOf(Math.max(0.0d, Math.min(60.0d, MapGestureDetector.this.transform.nativeMap.getPitch() - (f * 0.1f)))));
            MapGestureDetector.this.notifyOnShoveListeners(paJ);
            return true;
        }

        @Override // p000X.InterfaceC55888Rrj
        public boolean onShoveBegin(PaJ paJ) {
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            if (!mapGestureDetector.uiSettings.tiltGesturesEnabled) {
                return false;
            }
            mapGestureDetector.cancelTransitionsIfRequired();
            PaL paL = MapGestureDetector.this.gesturesManager.moveGestureDetector;
            paL.A07 = false;
            paL.A0A();
            MapGestureDetector.this.notifyOnShoveBeginListeners(paJ);
            return true;
        }

        @Override // p000X.InterfaceC55888Rrj
        public void onShoveEnd(PaJ paJ, float f, float f2) {
            MapGestureDetector.this.dispatchCameraIdle();
            MapGestureDetector mapGestureDetector = MapGestureDetector.this;
            mapGestureDetector.gesturesManager.moveGestureDetector.A07 = true;
            mapGestureDetector.notifyOnShoveEndListeners(paJ);
        }

        public ShoveGestureListener() {
        }
    }
}
