package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Aua, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22963Aua extends C4CK {
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final EnumC25910CJi A04;

    public C22963Aua(EnumC25910CJi enumC25910CJi, float f, float f2, float f3, int i) {
        this.A01 = f;
        this.A02 = f2;
        this.A00 = f3;
        this.A03 = i;
        this.A04 = enumC25910CJi;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC36820Hdo abstractC36820Hdo;
        boolean zA0V = C24750yX.A0V(rect, view);
        C24750yX.A0G(recyclerView, 2);
        C4K7 c4k7 = recyclerView.A0H;
        if (!(c4k7 instanceof AbstractC36820Hdo) || (abstractC36820Hdo = (AbstractC36820Hdo) c4k7) == null) {
            return;
        }
        int iA04 = RecyclerView.A04(view);
        int size = abstractC36820Hdo.A03.size();
        if (iA04 == -1 || iA04 >= size) {
            return;
        }
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int layoutDirection = abstractC882949k.A07.getLayoutDirection();
        int iA00 = 0;
        boolean zA1P = AnonymousClass001.A1P(layoutDirection, zA0V ? 1 : 0);
        HTZ htz = ((C36825Hdu) abstractC36820Hdo.A03.get(iA04)).A01;
        C24750yX.A0K(htz, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htzB0l = htz.B0l(132);
        EnumC25910CJi enumC25910CJiA00 = AbstractC22844Asc.A00(this.A04, htzB0l != null ? htzB0l.getString(42) : null);
        int i = this.A03;
        int width = i == zA0V ? recyclerView.getWidth() : recyclerView.getHeight();
        C36667HbG c36667HbGA02 = ((C36825Hdu) abstractC36820Hdo.A03.get(iA04)).A00.A02();
        if (c36667HbGA02 != null) {
            C2IB c2ib = c36667HbGA02.A01;
            int iA01 = width - (i == zA0V ? c2ib.A01() : c2ib.A00());
            int iOrdinal = enumC25910CJiA00.ordinal();
            if (iOrdinal == zA0V) {
                iA00 = C09670Ly.A00(iA01 / 2.0d);
            } else if (iOrdinal == 2) {
                iA00 = iA01;
            }
            if (i != zA0V) {
                rect.top = iA00;
            } else if (zA1P) {
                rect.right = iA00;
            } else {
                rect.left = iA00;
            }
        }
        if (iA04 == 0) {
            int i2 = (int) this.A01;
            if (i == zA0V) {
                rect.top = i2;
            } else if (zA1P) {
                rect.right = i2;
            } else {
                rect.left = i2;
            }
        }
        if (iA04 < size - 1) {
            int i3 = (int) this.A02;
            if (i == zA0V) {
                rect.bottom = i3;
            } else if (zA1P) {
                rect.left = i3;
            } else {
                rect.right = i3;
            }
        }
        if (iA04 == size - (zA0V ? 1 : 0)) {
            int i4 = (int) this.A00;
            if (i == zA0V) {
                rect.bottom = i4;
            } else if (zA1P) {
                rect.left = i4;
            } else {
                rect.right = i4;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22963Aua) {
                C22963Aua c22963Aua = (C22963Aua) obj;
                if (Float.compare(this.A01, c22963Aua.A01) != 0 || Float.compare(this.A02, c22963Aua.A02) != 0 || Float.compare(this.A00, c22963Aua.A00) != 0 || this.A03 != c22963Aua.A03 || this.A04 != c22963Aua.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, (C18N.A01(C18N.A01(Float.floatToIntBits(this.A01) * 31, this.A02), this.A00) + this.A03) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ItemDecoration(spacingBefore=");
        sbA0k.append(this.A01);
        sbA0k.append(", spacingBetween=");
        sbA0k.append(this.A02);
        sbA0k.append(", spacingAfter=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(29));
        sbA0k.append(this.A03);
        sbA0k.append(", alignItems=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
