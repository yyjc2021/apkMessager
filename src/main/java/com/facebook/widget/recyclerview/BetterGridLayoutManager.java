package com.facebook.widget.recyclerview;

import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.Deprecated;
import p000X.AbstractC44221ww;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C4D2;
import p000X.C6Yu;

@Deprecated(message = "")
/* loaded from: classes2.dex */
public class BetterGridLayoutManager extends GridLayoutManager implements C4D2 {
    public C6Yu A00;

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C18P.A1I(c43591vq, c43651vw);
        try {
            return super.A1D(c43591vq, c43651vw, i);
        } catch (IndexOutOfBoundsException e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Adapter count: ");
            sbA0k.append(A0W());
            sbA0k.append(" Scroll amount: ");
            sbA0k.append(i);
            sbA0k.append(' ');
            throw C18N.A0r(AnonymousClass001.A0b(c43651vw, sbA0k), e);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1q() {
        int iA1q = super.A1q();
        return Integer.valueOf(iA1q) == null ? super.A1q() : iA1q;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1r() {
        int iA1r = super.A1r();
        return Integer.valueOf(iA1r) == null ? super.A1r() : iA1r;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1s() {
        int iA1s = super.A1s();
        return Integer.valueOf(iA1s) == null ? super.A1s() : iA1s;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1t() {
        int iA1t = super.A1t();
        return Integer.valueOf(iA1t) == null ? super.A1t() : iA1t;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A1y(int i) {
        super.A1y(i);
        C6Yu c6Yu = this.A00;
        if (c6Yu == null) {
            c6Yu = new C6Yu(this);
            this.A00 = c6Yu;
        }
        c6Yu.A00 = AbstractC44221ww.A00(c6Yu.A01, i);
    }

    @Override // p000X.C4D2
    public int AUK() {
        C6Yu c6Yu = this.A00;
        if (c6Yu == null) {
            c6Yu = new C6Yu(this);
            this.A00 = c6Yu;
        }
        int iA00 = c6Yu.A00();
        if (Integer.valueOf(iA00) != null) {
            return iA00;
        }
        C6Yu c6Yu2 = this.A00;
        if (c6Yu2 == null) {
            c6Yu2 = new C6Yu(this);
            this.A00 = c6Yu2;
        }
        return c6Yu2.A00();
    }
}
