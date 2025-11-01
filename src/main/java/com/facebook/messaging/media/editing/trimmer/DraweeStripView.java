package com.facebook.messaging.media.editing.trimmer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.LinkedList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36435HSq;
import p000X.C0DX;
import p000X.C1075053c;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C40909JXm;
import p000X.C53U;
import p000X.C53V;
import p000X.C5LL;
import p000X.C64U;
import p000X.C64W;
import p000X.C7n7;
import p000X.HTF;
import p000X.J5Z;
import p000X.K4M;
import p000X.K4R;

/* loaded from: classes8.dex */
public class DraweeStripView extends View {
    public int A00;
    public int A01;
    public Rect A02;
    public Rect A03;
    public SparseArray A04;
    public C40909JXm A05;
    public C53V A06;
    public C53V A07;
    public J5Z A08;
    public LinkedList A09;

    public DraweeStripView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        this.A05 = new C40909JXm();
        this.A09 = C18N.A11();
        this.A04 = AbstractC36435HSq.A0f();
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(2132344911);
        this.A06 = C53U.A01(dimensionPixelSize, 0.0f, 0.0f, dimensionPixelSize);
        this.A07 = C53U.A01(0.0f, dimensionPixelSize, dimensionPixelSize, 0.0f);
        int i = 0;
        do {
            C64U c64u = new C64U(context.getResources(), (C7n7) C1075053c.A01().AK9(null), null, AbstractC165607oQ.A0E(), C5LL.A02, CallerContext.A06(K4R.class));
            ((Drawable) c64u.A05).setCallback(this);
            this.A09.add(c64u);
            C40909JXm c40909JXm = this.A05;
            c40909JXm.A01.add(c64u);
            if (c40909JXm.A00) {
                C64W.A00(c64u);
            }
            i++;
        } while (i < 20);
        this.A02 = AbstractC36435HSq.A0Y();
        this.A03 = AbstractC36435HSq.A0Y();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1241961785);
        super.onAttachedToWindow();
        this.A05.A00();
        C0DX.A0C(-1906018627, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1074870735);
        super.onDetachedFromWindow();
        this.A05.A01();
        C0DX.A0C(-1504868457, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = null;
        int i = 0;
        while (i < this.A00) {
            SparseArray sparseArray = this.A04;
            Drawable drawable2 = (Drawable) ((C64U) sparseArray.valueAt(i)).A05;
            this.A03.set(((K4M) this.A08.A04.get(sparseArray.keyAt(i))).A01);
            if (drawable != null) {
                Rect rect = this.A03;
                drawable.setBounds(rect.left, rect.top, rect.right, rect.bottom);
                drawable.draw(canvas);
            }
            Preconditions.checkNotNull(drawable2);
            Rect rect2 = this.A03;
            drawable2.setBounds(rect2.left, rect2.top, rect2.right, rect2.bottom);
            drawable2.setAlpha(255);
            drawable2.draw(canvas);
            i++;
            drawable = drawable2;
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.A05.A00();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.A05.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void setScrollX(int i) {
        C64U c64u;
        super.setScrollX(i);
        getDrawingRect(this.A02);
        int i2 = this.A00;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            this.A03.set(((K4M) this.A08.A04.get(this.A04.keyAt(i2))).A01);
            if (!Rect.intersects(this.A02, this.A03)) {
                C64U c64u2 = (C64U) this.A04.valueAt(i2);
                c64u2.A00(C5LL.A02);
                this.A04.removeAt(i2);
                this.A09.add(c64u2);
            }
        }
        int i3 = 0;
        while (i3 < this.A01) {
            if (this.A04.get(i3) == null) {
                this.A03.set(((K4M) this.A08.A04.get(i3)).A01);
                if (Rect.intersects(this.A02, this.A03) && (c64u = (C64U) this.A09.poll()) != null) {
                    c64u.A00(((K4M) this.A08.A04.get(i3)).A03);
                    this.A04.put(i3, c64u);
                    ((HTF) c64u.A01).A05 = i3 == 0 ? this.A06 : i3 == this.A01 + (-1) ? this.A07 : null;
                    C64W.A00(c64u);
                }
            }
            i3++;
        }
        this.A00 = this.A04.size();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        C40909JXm c40909JXm = this.A05;
        C24750yX.A0G(drawable, 0);
        ArrayList arrayList = c40909JXm.A01;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C7n7 c7n7 = ((C64U) arrayList.get(i)).A05;
            C24750yX.A0K(c7n7, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
            if (c7n7 == drawable) {
                return true;
            }
        }
        return false;
    }

    public DraweeStripView(Context context) {
        super(context);
        A00(context);
    }

    public DraweeStripView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
