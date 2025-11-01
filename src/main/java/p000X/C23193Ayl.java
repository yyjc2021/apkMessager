package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.emoji.MessengerEmojiColorPickerView;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Ayl */
/* loaded from: classes6.dex */
public final class C23193Ayl extends C4CK {

    /* renamed from: $t */
    public final int f1046$t;
    public final Object A00;

    public C23193Ayl(Object obj, int i) {
        this.f1046$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) throws Resources.NotFoundException {
        C4K7 c4k7;
        int dimensionPixelSize;
        switch (this.f1046$t) {
            case 0:
                super.A06(rect, view, c43651vw, recyclerView);
                int iA04 = RecyclerView.A04(view);
                int dimensionPixelSize2 = recyclerView.getResources().getDimensionPixelSize(2132344832);
                if (iA04 != 0) {
                    dimensionPixelSize2 = 0;
                }
                rect.set(0, dimensionPixelSize2, 0, 0);
                return;
            case 1:
                int iA042 = RecyclerView.A04(view);
                Resources resources = ((View) this.A00).getResources();
                dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(2132344837);
                rect.right = dimensionPixelSize3;
                rect.left = dimensionPixelSize3;
                if (iA042 == 0) {
                    rect.left = dimensionPixelSize;
                }
                if (iA042 != c43651vw.A00() - 1) {
                    return;
                }
                break;
            case 2:
                rect.top = ((MessengerEmojiColorPickerView) this.A00).A00;
                return;
            case 3:
                C24750yX.A0G(rect, 0);
                C18P.A1I(view, recyclerView);
                BSb bSb = (BSb) ((C23953BSq) this.A00).A01;
                if (bSb.A04.isEmpty() && !bSb.A09 && (c4k7 = recyclerView.A0H) != null) {
                    if (RecyclerView.A04(view) == c4k7.getItemCount() - 1) {
                        C10280Oz c10280Oz = new C10280Oz(recyclerView);
                        int measuredHeight = 0;
                        while (c10280Oz.hasNext()) {
                            measuredHeight += ((View) c10280Oz.next()).getMeasuredHeight();
                        }
                        int measuredHeight2 = recyclerView.getMeasuredHeight() - measuredHeight;
                        rect.left = 0;
                        rect.right = 0;
                        int iMax = Math.max(measuredHeight2 / 2, 0);
                        rect.top = iMax;
                        rect.bottom = iMax;
                        return;
                    }
                }
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                return;
            default:
                AbstractC93764aE.A13(rect, view, recyclerView);
                if (RecyclerView.A04(view) != -1) {
                    C49D c49d = (C49D) this.A00;
                    long jA0H = AbstractC165627oS.A0H();
                    rect.left = AbstractC22356AkH.A02(c49d, jA0H);
                    dimensionPixelSize = AbstractC22356AkH.A02(c49d, jA0H);
                    break;
                } else {
                    return;
                }
        }
        rect.right = dimensionPixelSize;
    }
}
