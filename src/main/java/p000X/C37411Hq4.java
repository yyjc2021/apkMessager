package p000X;

import android.view.View;

/* renamed from: X.Hq4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37411Hq4 extends C0VI {

    /* renamed from: $t */
    public final int f2215$t;
    public int A00;
    public boolean A01;
    public final Object A02;

    public C37411Hq4(K27 k27, int i) {
        this.f2215$t = 1;
        this.A02 = k27;
        this.A00 = i;
        this.A01 = false;
    }

    @Override // p000X.C0VI, p000X.C0VH
    public void onAnimationCancel(View view) {
        if (1 - this.f2215$t == 0) {
            this.A01 = true;
        }
    }

    @Override // p000X.C0VI, p000X.C0VH
    public void onAnimationEnd(View view) {
        if (this.f2215$t != 0) {
            if (this.A01) {
                return;
            }
            ((K27) this.A02).A09.setVisibility(this.A00);
            return;
        }
        int i = this.A00 + 1;
        this.A00 = i;
        JY8 jy8 = (JY8) this.A02;
        if (i == jy8.A04.size()) {
            C0VH c0vh = jy8.A02;
            if (c0vh != null) {
                c0vh.onAnimationEnd(null);
            }
            this.A00 = 0;
            this.A01 = false;
            jy8.A03 = false;
        }
    }

    @Override // p000X.C0VI, p000X.C0VH
    public void onAnimationStart(View view) {
        if (this.f2215$t != 0) {
            ((K27) this.A02).A09.setVisibility(0);
            return;
        }
        if (this.A01) {
            return;
        }
        this.A01 = true;
        C0VH c0vh = ((JY8) this.A02).A02;
        if (c0vh != null) {
            c0vh.onAnimationStart(null);
        }
    }

    public C37411Hq4(JY8 jy8) {
        this.f2215$t = 0;
        this.A02 = jy8;
        this.A01 = false;
        this.A00 = 0;
    }
}
