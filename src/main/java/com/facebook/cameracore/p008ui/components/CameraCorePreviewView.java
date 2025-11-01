package com.facebook.cameracore.p008ui.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewParent;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18N;
import p000X.SurfaceHolderC54155QxI;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class CameraCorePreviewView extends SurfaceView {
    public float A00;
    public SurfaceHolderC54155QxI A01;
    public final List A02;

    public CameraCorePreviewView(Context context) {
        this(context, null);
    }

    @Override // android.view.SurfaceView
    public SurfaceHolder getHolder() {
        SurfaceHolderC54155QxI surfaceHolderC54155QxI = this.A01;
        if (surfaceHolderC54155QxI != null) {
            return surfaceHolderC54155QxI;
        }
        SurfaceHolder holder = super.getHolder();
        SurfaceHolderC54155QxI surfaceHolderC54155QxI2 = new SurfaceHolderC54155QxI();
        surfaceHolderC54155QxI2.A01 = new ReentrantLock();
        surfaceHolderC54155QxI2.A00 = holder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = surfaceHolderC54155QxI2;
        return surfaceHolderC54155QxI2;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = View.getDefaultSize(0, i);
        int defaultSize2 = View.getDefaultSize(0, i2);
        float f = this.A00;
        if (f != -1.0f) {
            defaultSize2 = AbstractC50863Ofy.A03(defaultSize, f);
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-808862376);
        ViewParent parent = getParent();
        boolean z = true;
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.A02.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((View.OnTouchListener) it.next()).onTouch(this, motionEvent)) {
                z2 = true;
            }
        }
        if (!z2 && !super.onTouchEvent(motionEvent)) {
            z = false;
        }
        C0DX.A0B(-1432615316, iA05);
        return z;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        Preconditions.checkArgument(AnonymousClass001.A1S(onTouchListener), "Use removeOnTouchListener to remove a listener");
        this.A02.add(onTouchListener);
    }

    public CameraCorePreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = -1.0f;
        this.A02 = C18N.A11();
    }

    public CameraCorePreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
