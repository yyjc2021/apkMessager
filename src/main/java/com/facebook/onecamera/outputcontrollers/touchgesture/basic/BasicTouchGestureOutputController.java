package com.facebook.onecamera.outputcontrollers.touchgesture.basic;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.google.common.base.Preconditions;
import p000X.AnonymousClass001;
import p000X.C54043Qmt;
import p000X.GestureDetectorOnGestureListenerC54148QxA;
import p000X.InterfaceC56017RuN;
import p000X.InterfaceC56033Ruf;
import p000X.InterfaceC56103Rvt;
import p000X.InterfaceC56133RwY;
import p000X.InterfaceC56166Rx5;
import p000X.P2Y;
import p000X.P3B;
import p000X.P3F;
import p000X.P3M;
import p000X.ScaleGestureDetectorOnScaleGestureListenerC54150QxC;
import p000X.ViewOnTouchListenerC54171Qxd;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class BasicTouchGestureOutputController extends P3M implements InterfaceC56166Rx5 {
    public boolean A00;
    public volatile ViewOnTouchListenerC54171Qxd A01;

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        P3F p3f = InterfaceC56133RwY.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P3M) this).A00;
        Preconditions.checkNotNull(interfaceC56103Rvt);
        C54043Qmt c54043Qmt = ((P2Y) ((InterfaceC56133RwY) interfaceC56103Rvt.AfJ(p3f))).A02;
        boolean z = this.A00;
        ViewOnTouchListenerC54171Qxd viewOnTouchListenerC54171Qxd = new ViewOnTouchListenerC54171Qxd();
        viewOnTouchListenerC54171Qxd.A02 = c54043Qmt;
        InterfaceC56017RuN interfaceC56017RuN = c54043Qmt.A0P;
        Context context = interfaceC56017RuN.getContext();
        GestureDetectorOnGestureListenerC54148QxA gestureDetectorOnGestureListenerC54148QxA = new GestureDetectorOnGestureListenerC54148QxA();
        gestureDetectorOnGestureListenerC54148QxA.A00 = c54043Qmt;
        gestureDetectorOnGestureListenerC54148QxA.A01 = true;
        gestureDetectorOnGestureListenerC54148QxA.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewOnTouchListenerC54171Qxd.A03 = gestureDetectorOnGestureListenerC54148QxA;
        Handler handlerA09 = AnonymousClass001.A09();
        viewOnTouchListenerC54171Qxd.A00 = new GestureDetector(context, gestureDetectorOnGestureListenerC54148QxA, handlerA09);
        InterfaceC56033Ruf interfaceC56033Ruf = c54043Qmt.A0O;
        ScaleGestureDetectorOnScaleGestureListenerC54150QxC scaleGestureDetectorOnScaleGestureListenerC54150QxC = new ScaleGestureDetectorOnScaleGestureListenerC54150QxC();
        scaleGestureDetectorOnScaleGestureListenerC54150QxC.A00 = null;
        scaleGestureDetectorOnScaleGestureListenerC54150QxC.A01 = interfaceC56033Ruf;
        scaleGestureDetectorOnScaleGestureListenerC54150QxC.A02 = interfaceC56017RuN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewOnTouchListenerC54171Qxd.A04 = scaleGestureDetectorOnScaleGestureListenerC54150QxC;
        scaleGestureDetectorOnScaleGestureListenerC54150QxC.A03 = true;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, scaleGestureDetectorOnScaleGestureListenerC54150QxC, handlerA09);
        viewOnTouchListenerC54171Qxd.A01 = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        View viewBNo = interfaceC56017RuN.BNo();
        if (z && viewBNo != null) {
            viewBNo.setOnTouchListener(viewOnTouchListenerC54171Qxd);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = viewOnTouchListenerC54171Qxd;
    }

    @Override // p000X.InterfaceC56169Rx8
    public P3B Auv() {
        return InterfaceC56166Rx5.A00;
    }
}
