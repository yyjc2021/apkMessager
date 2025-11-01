package com.facebook.messaging.quicksnap.consumption.p060ui.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C37216HkY;
import p000X.InterfaceC44526Ky8;

/* loaded from: classes8.dex */
public final class MsgrQuicksnapSwipeDetectorOverlay extends FbFrameLayout {
    public InterfaceC44526Ky8 A00;
    public boolean A01;
    public boolean A02;
    public final int A03;
    public final GestureDetector A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrQuicksnapSwipeDetectorOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A03 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        this.A04 = new GestureDetector(context, new C37216HkY(this, 7));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        this.A04.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A02 = true;
        } else if ((actionMasked == 1 || actionMasked == 3) && this.A01) {
            this.A01 = false;
        }
        return this.A01;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1364941631);
        C24750yX.A0G(motionEvent, 0);
        if (this.A01) {
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 1 || actionMasked == 3) && this.A01) {
                this.A01 = false;
            }
        } else if (this.A02) {
            InterfaceC44526Ky8 interfaceC44526Ky8 = this.A00;
            if (interfaceC44526Ky8 != null) {
                interfaceC44526Ky8.CZC();
            }
            C0DX.A0B(1249882799, iA05);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-1476940554, iA05);
        return zOnTouchEvent;
    }

    public /* synthetic */ MsgrQuicksnapSwipeDetectorOverlay(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
