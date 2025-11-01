package com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC882949k;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C44C;
import p000X.C46R;
import p000X.C51033Oir;
import p000X.C51286OpT;

/* loaded from: classes10.dex */
public final class UgcEnhancedCreationPersonalityPillsLayoutManager extends AbstractC882949k {
    public Context A00;
    public SparseArray A01;
    public C51286OpT A02;

    @Override // p000X.AbstractC882949k
    public void A10(C43591vq c43591vq, C43651vw c43651vw, int i, int i2) {
        this.A07.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // p000X.AbstractC882949k
    public C46R A1M() {
        return new C46R(-2, -2);
    }

    @Override // p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        C51033Oir c51033Oir;
        C24750yX.A0G(c43591vq, 0);
        if (A0W() != 0) {
            A0w(c43591vq);
            float f = C18O.A08(this.A00).widthPixels * 0.9f;
            C51286OpT c51286OpT = this.A02;
            int i = c51286OpT.A01;
            int iA0W = A0W();
            int i2 = 0;
            for (int i3 = 0; i3 < iA0W; i3++) {
                try {
                    View viewA00 = C43591vq.A00(c43591vq, i3);
                    if (viewA00 != null) {
                        viewA00.measure(0, 0);
                        int measuredWidth = viewA00.getMeasuredWidth();
                        int measuredHeight = viewA00.getMeasuredHeight();
                        int i4 = c51286OpT.A00;
                        int i5 = i2 + i4;
                        int i6 = i5 + measuredWidth;
                        if (i5 >= f || i6 > f) {
                            i += i + measuredHeight;
                            i5 = i4;
                        }
                        int i7 = measuredWidth + i5;
                        this.A01.put(i3, new C51033Oir(i5, i, i7, measuredHeight + i));
                        i2 = i7;
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            int iA0W2 = A0W();
            for (int i8 = 0; i8 < iA0W2; i8++) {
                View viewA002 = C43591vq.A00(c43591vq, i8);
                C24750yX.A0C(viewA002);
                A0n(viewA002);
                if (A0W() != 0) {
                    SparseArray sparseArray = this.A01;
                    if (i8 < sparseArray.size() && (c51033Oir = (C51033Oir) sparseArray.get(i8)) != null) {
                        A0r(viewA002, 0, 0);
                        AbstractC882949k.A06(viewA002, c51033Oir.A01, c51033Oir.A03, c51033Oir.A02, c51033Oir.A00);
                    }
                }
            }
            List list = c43591vq.A06;
            C24750yX.A0C(list);
            Iterator it = AbstractC12100Xa.A0m(list).iterator();
            while (it.hasNext()) {
                c43591vq.A09(((C44C) it.next()).A0I);
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public boolean A1n() {
        return false;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1o() {
        return false;
    }
}
