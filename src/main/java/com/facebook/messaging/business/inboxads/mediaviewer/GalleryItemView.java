package com.facebook.messaging.business.inboxads.mediaviewer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import p000X.C0DX;
import p000X.C111895Mg;
import p000X.C42027Ju7;

/* loaded from: classes8.dex */
public class GalleryItemView extends AppCompatImageView {
    public GestureDetector A00;
    public C111895Mg A01;

    public GalleryItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            return 0;
        }
        return (int) c42027Ju7.A0E.width();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            return 0;
        }
        return (int) (c42027Ju7.A0E.left - c42027Ju7.A0D.left);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            return 0;
        }
        return (int) c42027Ju7.A0D.width();
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            return 0;
        }
        return (int) c42027Ju7.A0E.height();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            return 0;
        }
        return (int) (c42027Ju7.A0E.top - c42027Ju7.A0D.top);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            return 0;
        }
        return (int) c42027Ju7.A0D.height();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        C42027Ju7 c42027Ju7;
        int iA05 = C0DX.A05(-1226871224);
        GestureDetector gestureDetector = this.A00;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        C111895Mg c111895Mg = this.A01;
        if (c111895Mg == null || (c42027Ju7 = c111895Mg.A04) == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = -274522687;
        } else {
            zOnTouchEvent = c42027Ju7.A0B(motionEvent);
            i = -1961111699;
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    public GalleryItemView(Context context) {
        super(context, null);
    }

    public GalleryItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
