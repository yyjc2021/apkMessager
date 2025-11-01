package com.facebook.presence.note.music.snippeteditor;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22363AkO;
import p000X.AbstractC41812Jo5;
import p000X.AbstractC882949k;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C1075453g;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C27541Cwy;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C45441zC;
import p000X.C4Z5;

/* loaded from: classes6.dex */
public final class MusicNotesLyricsEditorComponent$LyricsLayoutManager extends LinearLayoutManager implements C4Z5 {
    public int A00;
    public C27541Cwy A01;
    public C1075453g A02;
    public MigColorScheme A03;
    public List A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;

    private final void A00() {
        float f = ((AbstractC882949k) this).A00 / 2.0f;
        int iA0V = A0V();
        float f2 = Float.MAX_VALUE;
        View view = null;
        for (int i = 0; i < iA0V; i++) {
            View viewA0g = A0g(i);
            if (viewA0g != null) {
                float fA01 = AbstractC165607oQ.A01((viewA0g.getTop() + viewA0g.getBottom()) / 2.0f, f);
                if (fA01 < f2) {
                    view = viewA0g;
                    f2 = fA01;
                }
            }
        }
        if (view != null) {
            int iA04 = AbstractC882949k.A04(view);
            C1075453g c1075453g = this.A02;
            if (iA04 != AnonymousClass001.A01(AbstractC22352AkD.A0m(c1075453g))) {
                int iA01 = AnonymousClass001.A01(AbstractC22352AkD.A0m(c1075453g));
                Integer numValueOf = Integer.valueOf(iA04);
                c1075453g.A01(numValueOf);
                if (iA01 != -1) {
                    ((C45441zC) this.A04.get(iA01)).A00(Integer.valueOf(this.A03.BCT()));
                    View viewA17 = A17(iA01);
                    if (viewA17 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorA0B = AbstractC22363AkO.A0B(viewA17.animate(), 1.0f);
                        viewPropertyAnimatorA0B.setDuration(150L);
                        viewPropertyAnimatorA0B.setInterpolator(new DecelerateInterpolator());
                        viewPropertyAnimatorA0B.start();
                    }
                }
                ((C45441zC) this.A04.get(iA04)).A00(Integer.valueOf(this.A03.AwF()));
                ViewPropertyAnimator viewPropertyAnimatorA0B2 = AbstractC22363AkO.A0B(view.animate(), 1.1f);
                viewPropertyAnimatorA0B2.setDuration(150L);
                viewPropertyAnimatorA0B2.setInterpolator(new DecelerateInterpolator());
                viewPropertyAnimatorA0B2.start();
                AbstractC41812Jo5.A01(view, 3);
                this.A05.invoke(numValueOf);
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public void A18(RecyclerView recyclerView) {
        recyclerView.A1H(this);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C18P.A1I(c43591vq, c43651vw);
        int iA1D = super.A1D(c43591vq, c43651vw, i);
        A00();
        return iA1D;
    }

    @Override // p000X.AbstractC882949k
    public void A1S(int i) {
        AbstractC165617oR.A1Z(this.A06, AnonymousClass001.A1N(i));
        C27541Cwy c27541Cwy = this.A01;
        if (i != 0) {
            c27541Cwy.A00.removeCallbacks(c27541Cwy.A01);
        } else {
            c27541Cwy.A00(C0Es.A00);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        boolean zA0Q = C24750yX.A0Q(0, c43591vq, c43651vw);
        super.A1c(c43591vq, c43651vw);
        if (this.A07 || c43651vw.A00() <= 0) {
            return;
        }
        this.A07 = zA0Q;
        View viewA0g = A0g(0);
        if (viewA0g != null) {
            CuE(this.A00, (((AbstractC882949k) this).A00 / 2) - (viewA0g.getHeight() / 2));
            super.A1c(c43591vq, c43651vw);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1d(C43591vq c43591vq, RecyclerView recyclerView) {
        super.A1d(c43591vq, recyclerView);
        List list = recyclerView.A0R;
        if (list != null) {
            list.remove(this);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        super.A1e(c43651vw);
        A00();
    }

    @Override // p000X.C4Z5
    public void BuK(View view) {
        view.clearAnimation();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        int iA04 = AbstractC882949k.A04(view);
        List list = this.A04;
        if (iA04 < list.size()) {
            ((C45441zC) list.get(iA04)).A00(Integer.valueOf(this.A03.BCT()));
        }
    }

    @Override // p000X.C4Z5
    public void BuL(View view) {
    }
}
