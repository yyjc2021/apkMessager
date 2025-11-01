package p000X;

import android.content.Context;
import android.view.View;
import android.widget.ListPopupWindow;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.LJk */
/* loaded from: classes9.dex */
public final class C45005LJk extends ListPopupWindow {
    public Context A00;
    public OTE A01;
    public ArrayList A02;
    public boolean A03;
    public LJO A04;

    public void A00(int i) {
        int iA05;
        int dimensionPixelSize;
        setModal(true);
        Context context = this.A00;
        setBackgroundDrawable(context.getResources().getDrawable(i));
        setInputMethodMode(2);
        ArrayList arrayList = this.A02;
        OTE ote = this.A01;
        boolean z = this.A03;
        LJO ljo = new LJO();
        ljo.A02 = arrayList;
        ljo.A00 = context;
        ljo.A01 = ote;
        ljo.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = ljo;
        setAdapter(ljo);
        LJO ljo2 = this.A04;
        if (!this.A03) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = ljo2.getCount();
            int measuredWidth = 0;
            for (int i2 = 0; i2 < count; i2++) {
                View view = ljo2.getView(i2, null, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                if (view.getMeasuredWidth() > measuredWidth) {
                    measuredWidth = view.getMeasuredWidth();
                }
            }
            Context context2 = this.A00;
            int iA0A = AbstractC36436HSr.A0A(context2.getResources()) * 2;
            int i3 = C18O.A08(context2).widthPixels - iA0A;
            iA05 = measuredWidth + iA0A;
            dimensionPixelSize = context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190023);
            if (iA05 > i3) {
                dimensionPixelSize = i3;
            } else if (iA05 >= dimensionPixelSize) {
            }
            setContentWidth(dimensionPixelSize);
        }
        Context context3 = this.A00;
        Pattern pattern = AbstractC48728NNx.A01;
        iA05 = (int) ((240.0f * AbstractC36438HSt.A05(context3)) + 0.5f);
        dimensionPixelSize = iA05;
        setContentWidth(dimensionPixelSize);
    }
}
