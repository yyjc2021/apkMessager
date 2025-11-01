package com.facebook.threadview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import p000X.AbstractC272018e;
import p000X.AbstractC89334Eq;
import p000X.AnonymousClass001;
import p000X.C06G;
import p000X.C0DX;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.InterfaceC876045x;

/* loaded from: classes3.dex */
public class ThreadViewMessagesRecyclerView extends BetterRecyclerView {
    public boolean A00;
    public final C06G A01;

    public ThreadViewMessagesRecyclerView(Context context) {
        super(context);
        this.A01 = new C06G();
        A1S(new InterfaceC876045x() { // from class: X.6Yo
            public C135866Yo() {
            }

            @Override // p000X.InterfaceC876045x
            public boolean BoX() {
                this.A00.A1T();
                return false;
            }
        });
        A1J(new AbstractC89334Eq() { // from class: X.6Yp
            public C6Yp() {
            }

            @Override // p000X.AbstractC89334Eq
            public void A07(RecyclerView recyclerView, int i, int i2) {
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                threadViewMessagesRecyclerView.A00 = false;
                C06G c06g = threadViewMessagesRecyclerView.A01;
                int iA02 = c06g.A02(-1);
                if (iA02 >= 0) {
                    c06g.A03(iA02);
                    throw AnonymousClass001.A0R("seenHeads");
                }
            }
        });
    }

    public void A1T() {
        C06G c06g = this.A01;
        int iA02 = c06g.A02(-1);
        if (iA02 >= 0) {
            c06g.A03(iA02);
            throw AnonymousClass001.A0R("seenHeads");
        }
    }

    @Override // com.facebook.widget.recyclerview.BetterRecyclerView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C06G c06g = this.A01;
        int iA02 = c06g.A02(-1);
        if (iA02 >= 0) {
            c06g.A03(iA02);
            C24750yX.A0G(canvas, 0);
            throw AnonymousClass001.A0R("fbUserSession");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-2018736636);
        super.onAttachedToWindow();
        C06G c06g = this.A01;
        int iA02 = c06g.A02(-1);
        if (iA02 < 0) {
            C0DX.A0C(-437053228, iA06);
        } else {
            c06g.A03(iA02);
            C24750yX.A0G(C1BN.A08(AbstractC272018e.A07(getContext(), 65552)), 0);
            throw AnonymousClass001.A0R("seenHeads");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1759459063);
        super.onDetachedFromWindow();
        C06G c06g = this.A01;
        int iA02 = c06g.A02(-1);
        if (iA02 < 0) {
            C0DX.A0C(-2069896358, iA06);
        } else {
            c06g.A03(iA02);
            C24750yX.A0G(C1BN.A08(AbstractC272018e.A07(getContext(), 65552)), 0);
            throw AnonymousClass001.A0R("seenHeads");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C06G c06g;
        int iA02;
        int iA05 = C0DX.A05(-842998612);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A00 = true;
        } else if (actionMasked == 1 && this.A00 && (iA02 = (c06g = this.A01).A02(-1)) >= 0) {
            c06g.A03(iA02);
            throw AnonymousClass001.A0R("onSeenHeadsClickListener");
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-255103561, iA05);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        C06G c06g = this.A01;
        int iA02 = c06g.A02(-1);
        if (iA02 < 0) {
            return false;
        }
        c06g.A03(iA02);
        C24750yX.A0G(drawable, 0);
        throw AnonymousClass001.A0R("seenHeads");
    }

    public ThreadViewMessagesRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = new C06G();
        A1S(new InterfaceC876045x() { // from class: X.6Yo
            public C135866Yo() {
            }

            @Override // p000X.InterfaceC876045x
            public boolean BoX() {
                this.A00.A1T();
                return false;
            }
        });
        A1J(new AbstractC89334Eq() { // from class: X.6Yp
            public C6Yp() {
            }

            @Override // p000X.AbstractC89334Eq
            public void A07(RecyclerView recyclerView, int i2, int i22) {
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                threadViewMessagesRecyclerView.A00 = false;
                C06G c06g = threadViewMessagesRecyclerView.A01;
                int iA02 = c06g.A02(-1);
                if (iA02 >= 0) {
                    c06g.A03(iA02);
                    throw AnonymousClass001.A0R("seenHeads");
                }
            }
        });
    }

    public ThreadViewMessagesRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = new C06G();
        A1S(new InterfaceC876045x() { // from class: X.6Yo
            public C135866Yo() {
            }

            @Override // p000X.InterfaceC876045x
            public boolean BoX() {
                this.A00.A1T();
                return false;
            }
        });
        A1J(new AbstractC89334Eq() { // from class: X.6Yp
            public C6Yp() {
            }

            @Override // p000X.AbstractC89334Eq
            public void A07(RecyclerView recyclerView, int i2, int i22) {
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                threadViewMessagesRecyclerView.A00 = false;
                C06G c06g = threadViewMessagesRecyclerView.A01;
                int iA02 = c06g.A02(-1);
                if (iA02 >= 0) {
                    c06g.A03(iA02);
                    throw AnonymousClass001.A0R("seenHeads");
                }
            }
        });
    }
}
