package p000X;

import android.widget.AbsListView;
import com.facebook.stickers.store.StickerStoreFragment;

/* renamed from: X.Nbu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48843Nbu implements AbsListView.OnScrollListener {

    /* renamed from: $t */
    public final int f2843$t;
    public final Object A00;

    public C48843Nbu(Object obj, int i) {
        this.f2843$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        switch (this.f2843$t) {
            case 1:
                IY6 iy6 = (IY6) this.A00;
                if (iy6.A06 != null && i + i2 == i3 && !iy6.A02.isEmpty()) {
                    J6N j6n = iy6.A03;
                    AnonymousClass066.A00(j6n);
                    if (j6n.A07 == null) {
                        IY6.A02(iy6, iy6.A06);
                        break;
                    }
                }
                break;
            case 2:
                if (i + i2 >= i3 && i3 != 0) {
                    AnonymousClass066.A00(((C45149LTd) this.A00).A01);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        switch (this.f2843$t) {
            case 0:
                NCK nck = ((C32401FFp) this.A00).A01;
                if (nck != null) {
                    C30601EVp c30601EVp = nck.A00;
                    if (i == 0) {
                        if (c30601EVp.A07.A03.isFastScrollEnabled()) {
                            Runnable o8m = c30601EVp.A0M;
                            if (o8m == null) {
                                o8m = new O8M(nck);
                                c30601EVp.A0M = o8m;
                            }
                            c30601EVp.A07.postDelayed(o8m, 1000L);
                            break;
                        }
                    } else {
                        Runnable runnable = c30601EVp.A0M;
                        if (runnable != null) {
                            c30601EVp.A07.removeCallbacks(runnable);
                        }
                        C32401FFp c32401FFp = c30601EVp.A07;
                        c32401FFp.A03.setFastScrollEnabled(true);
                        c32401FFp.A03.setFastScrollAlwaysVisible(false);
                        break;
                    }
                }
                break;
            case 3:
                if (i == 1) {
                    ((StickerStoreFragment) this.A00).A00.clearFocus();
                    break;
                }
                break;
        }
    }
}
