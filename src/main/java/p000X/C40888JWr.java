package p000X;

import android.R;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

/* renamed from: X.JWr */
/* loaded from: classes8.dex */
public final class C40888JWr {
    public AbstractC872343z A00;
    public final /* synthetic */ ViewPager2 A03;
    public final /* synthetic */ ViewPager2 A04;
    public final InterfaceC11810Vv A02 = new K2Z(this, 0);
    public final InterfaceC11810Vv A01 = new K2Z(this, 1);

    public C40888JWr(ViewPager2 viewPager2) {
        this.A04 = viewPager2;
        this.A03 = viewPager2;
    }

    public void A00() {
        int itemCount;
        ViewPager2 viewPager2 = this.A04;
        int i = R.id.accessibilityActionPageLeft;
        C0AH.A09(viewPager2, R.id.accessibilityActionPageLeft);
        C0AH.A09(viewPager2, R.id.accessibilityActionPageRight);
        C0AH.A09(viewPager2, R.id.accessibilityActionPageUp);
        C0AH.A09(viewPager2, R.id.accessibilityActionPageDown);
        C4K7 c4k7 = viewPager2.A04.A0H;
        if (c4k7 == null || (itemCount = c4k7.getItemCount()) == 0 || !viewPager2.A0B) {
            return;
        }
        LinearLayoutManager linearLayoutManager = viewPager2.A02;
        if (AbstractC93754aD.A1R(linearLayoutManager.A01)) {
            if (viewPager2.A00 < itemCount - 1) {
                C0AH.A0E(viewPager2, new C0QJ(R.id.accessibilityActionPageDown, (CharSequence) null), this.A02, null);
            }
            if (viewPager2.A00 > 0) {
                C0AH.A0E(viewPager2, new C0QJ(R.id.accessibilityActionPageUp, (CharSequence) null), this.A01, null);
                return;
            }
            return;
        }
        int layoutDirection = ((AbstractC882949k) linearLayoutManager).A07.getLayoutDirection();
        int i2 = R.id.accessibilityActionPageRight;
        if (layoutDirection == 1) {
            i2 = R.id.accessibilityActionPageLeft;
            i = R.id.accessibilityActionPageRight;
        }
        if (viewPager2.A00 < itemCount - 1) {
            C0AH.A0E(viewPager2, new C0QJ(i2, (CharSequence) null), this.A02, null);
        }
        if (viewPager2.A00 > 0) {
            C0AH.A0E(viewPager2, new C0QJ(i, (CharSequence) null), this.A01, null);
        }
    }
}
