package com.facebook.widget.recyclerview;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import p000X.AbstractC42311tU;
import p000X.AbstractC44221ww;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C46R;
import p000X.C4D2;
import p000X.C6Yu;

@Deprecated(message = "")
/* loaded from: classes2.dex */
public class BetterLinearLayoutManager extends AutoMeasureLinearLayoutManager implements C4D2 {
    public C6Yu A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public final Rect A06;
    public final List A07;

    public BetterLinearLayoutManager(Context context) {
        super(context);
        ((AutoMeasureLinearLayoutManager) this).A00 = true;
        this.A06 = new Rect();
        this.A07 = AnonymousClass001.A0t();
    }

    private void A00() {
        this.A04 = null;
        this.A05 = null;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
    }

    @Override // p000X.AbstractC882949k
    public int A0X() {
        return AbstractC42311tU.A01() ? super.A0X() : this.A06.bottom;
    }

    @Override // p000X.AbstractC882949k
    public int A0Y() {
        return AbstractC42311tU.A01() ? super.A0Y() : this.A06.left;
    }

    @Override // p000X.AbstractC882949k
    public int A0Z() {
        return AbstractC42311tU.A01() ? super.A0Z() : this.A06.right;
    }

    @Override // p000X.AbstractC882949k
    public int A0a() {
        return AbstractC42311tU.A01() ? super.A0a() : this.A06.top;
    }

    @Override // p000X.AbstractC882949k
    public void A0o(View view) {
        C02M.A05("BetterLinearLayoutManager.measureChildWithMargins", 240356205);
        try {
            super.A0o(view);
            C02M.A00(1927969641);
        } catch (Throwable th) {
            C02M.A00(1426560024);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A0q(View view, int i) {
        C24750yX.A0G(view, 0);
        C02M.A05("BetterLinearLayoutManager.addView", 259265234);
        try {
            super.A0q(view, i);
            C02M.A00(202452286);
        } catch (Throwable th) {
            C02M.A00(-662339497);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A0u(View view, C43591vq c43591vq) {
        C24750yX.A0I(view, c43591vq);
        C02M.A05("BetterLinearLayoutManager.removeAndRecycleView", -693411756);
        try {
            super.A0u(view, c43591vq);
            C02M.A00(-914094184);
        } catch (Throwable th) {
            C02M.A00(735302963);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A0z(C43591vq c43591vq, int i) {
        C24750yX.A0G(c43591vq, 1);
        C02M.A05("BetterLinearLayoutManager.removeAndRecycleViewAt", -978182258);
        try {
            super.A0z(c43591vq, i);
            C02M.A00(1015420813);
        } catch (Throwable th) {
            C02M.A00(-225784203);
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C18P.A1I(c43591vq, c43651vw);
        C02M.A05("BetterLinearLayoutManager.scrollVerticallyBy", 1986522334);
        try {
            try {
                A00();
                int iA1D = super.A1D(c43591vq, c43651vw, i);
                C02M.A00(-151016156);
                return iA1D;
            } catch (IndexOutOfBoundsException e) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Adapter count: ");
                sbA0k.append(A0W());
                sbA0k.append(" Scroll amount: ");
                sbA0k.append(i);
                sbA0k.append(' ');
                throw C18N.A0r(AnonymousClass001.A0b(c43651vw, sbA0k), e);
            }
        } catch (Throwable th) {
            C02M.A00(-365984667);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public C46R A1M() {
        return new C46R(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1T(int i) {
        A00();
        super.A1T(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        C24750yX.A0G(c43591vq, 0);
        C24750yX.A0G(c43651vw, 1);
        A00();
        super.A1c(c43591vq, c43651vw);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        if (i != -1) {
            A00();
            super.A1f(c43651vw, recyclerView, i);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1q() {
        Integer numValueOf = this.A01;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(super.A1q());
            this.A01 = numValueOf;
            if (numValueOf == null) {
                return super.A1q();
            }
        }
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1r() {
        Integer numValueOf = this.A03;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(super.A1r());
            this.A03 = numValueOf;
            if (numValueOf == null) {
                return super.A1r();
            }
        }
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1s() {
        Integer numValueOf = this.A04;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(super.A1s());
            this.A04 = numValueOf;
            if (numValueOf == null) {
                return super.A1s();
            }
        }
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int A1t() {
        Integer numValueOf = this.A05;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(super.A1t());
            this.A05 = numValueOf;
            if (numValueOf == null) {
                return super.A1t();
            }
        }
        return numValueOf.intValue();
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
        Integer numValueOf = this.A02;
        if (numValueOf == null) {
            C6Yu c6Yu = this.A00;
            if (c6Yu == null) {
                c6Yu = new C6Yu(this);
                this.A00 = c6Yu;
            }
            numValueOf = Integer.valueOf(c6Yu.A00());
            this.A02 = numValueOf;
            if (numValueOf == null) {
                C6Yu c6Yu2 = this.A00;
                if (c6Yu2 == null) {
                    c6Yu2 = new C6Yu(this);
                    this.A00 = c6Yu2;
                }
                return c6Yu2.A00();
            }
        }
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void CuE(int i, int i2) {
        A00();
        super.CuE(i, i2);
    }

    public BetterLinearLayoutManager(Context context, int i) {
        super(context, i, false);
        ((AutoMeasureLinearLayoutManager) this).A00 = true;
        this.A06 = new Rect();
        this.A07 = new ArrayList();
    }
}
