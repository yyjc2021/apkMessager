package com.facebook.messaging.media.viewer.photo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.common.callercontext.CallerContext;
import p000X.AbstractC165627oS;
import p000X.AbstractC33491c8;
import p000X.AnonymousClass547;
import p000X.C0DX;
import p000X.C1075753k;
import p000X.C111895Mg;
import p000X.C24750yX;
import p000X.C37218Hka;
import p000X.C42027Ju7;
import p000X.C42662KGg;
import p000X.JMT;

/* loaded from: classes8.dex */
public final class ZoomablePhotoMessageVitoView extends AppCompatImageView {
    public GestureDetector.SimpleOnGestureListener A00;
    public C111895Mg A01;
    public C42662KGg A02;
    public final JMT A03;
    public final GestureDetector A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomablePhotoMessageVitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C37218Hka.A00(this);
        JMT jmt = new JMT(this);
        this.A03 = jmt;
        this.A01.A03 = jmt;
    }

    public final void A00(CallerContext callerContext, C1075753k c1075753k, AnonymousClass547 anonymousClass547) {
        AbstractC33491c8.A01(this, c1075753k, anonymousClass547, callerContext);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return (int) this.A01.A04.A0E.width();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        C42027Ju7 c42027Ju7 = this.A01.A04;
        return (int) (c42027Ju7.A0E.left - c42027Ju7.A0D.left);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return (int) this.A01.A04.A0D.width();
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return (int) this.A01.A04.A0E.height();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        C42027Ju7 c42027Ju7 = this.A01.A04;
        return (int) (c42027Ju7.A0E.top - c42027Ju7.A0D.top);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        return (int) this.A01.A04.A0D.height();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, 1584010276);
        this.A04.onTouchEvent(motionEvent);
        if (this.A01.A04.A0B(motionEvent)) {
            C0DX.A0B(-1038171106, iA09);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(106595482, iA09);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomablePhotoMessageVitoView(Context context) {
        super(context, null);
        C24750yX.A0G(context, 1);
        this.A04 = C37218Hka.A00(this);
        JMT jmt = new JMT(this);
        this.A03 = jmt;
        this.A01.A03 = jmt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomablePhotoMessageVitoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = C37218Hka.A00(this);
        JMT jmt = new JMT(this);
        this.A03 = jmt;
        this.A01.A03 = jmt;
    }
}
