package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ListAdapter;
import com.facebook.fbui.popover.PopoverViewFlipper;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class I03 extends C42019Jtv {
    public float A00;
    public MenuC37281HmM A01;
    public JTS A02;
    public boolean A03;
    public boolean A04;
    public CharSequence A05;

    /* JADX WARN: Illegal instructions before constructor call */
    public I03(Context context) {
        Integer num;
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040abd, typedValueA0g, true);
        super(context, typedValueA0g.resourceId);
        this.A04 = true;
        PopoverViewFlipper popoverViewFlipper = this.A0I;
        if (popoverViewFlipper != null && popoverViewFlipper.A07 != (num = C0RG.A0Y)) {
            popoverViewFlipper.A07 = num;
        }
        this.A0Z = true;
        if (this.A0Y) {
            A09();
        }
        this.A03 = false;
    }

    @Override // p000X.C42019Jtv
    public void A08() {
        C37336Ho2 c37336Ho2A0K = A0K();
        if (c37336Ho2A0K != null) {
            if (!this.A0Y) {
                A0B(c37336Ho2A0K);
                super.A08();
                return;
            }
            PopoverViewFlipper popoverViewFlipper = this.A0I;
            popoverViewFlipper.addView(c37336Ho2A0K, popoverViewFlipper.getChildCount(), AbstractC36438HSt.A0T());
            Integer num = C0RG.A0Y;
            PopoverViewFlipper popoverViewFlipper2 = this.A0I;
            if (popoverViewFlipper2.A07 != num) {
                popoverViewFlipper2.A07 = num;
            }
            if (popoverViewFlipper2.A00 + 1 < popoverViewFlipper2.getChildCount()) {
                View childAt = popoverViewFlipper2.getChildAt(popoverViewFlipper2.A00);
                View childAt2 = popoverViewFlipper2.getChildAt(popoverViewFlipper2.A00 + 1);
                AbstractC36439HSu.A1A(popoverViewFlipper2);
                PopoverViewFlipper.A01(childAt, childAt2, popoverViewFlipper2);
                popoverViewFlipper2.A00++;
            }
        }
    }

    @Override // p000X.C42019Jtv
    public void A0F(CharSequence charSequence) {
        this.A05 = charSequence;
        super.A0F(charSequence);
    }

    public MenuC37281HmM A0J() {
        if (this.A01 == null) {
            Context context = this.A0F;
            C24750yX.A0G(context, 1);
            MenuC37281HmM menuC37281HmM = new MenuC37281HmM();
            menuC37281HmM.A00 = context;
            menuC37281HmM.A03 = AbstractC36436HSr.A0f(context);
            menuC37281HmM.A04 = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = menuC37281HmM;
            menuC37281HmM.A02(this);
            this.A01.A03(this);
        }
        return this.A01;
    }

    public C37336Ho2 A0K() {
        View viewA0h;
        MenuC37281HmM menuC37281HmM = this.A01;
        if (menuC37281HmM == null || !menuC37281HmM.hasVisibleItems()) {
            return null;
        }
        C37336Ho2 c37336Ho2 = new C37336Ho2(this.A0F);
        if (this.A04) {
            CharSequence charSequence = this.A05;
            ListAdapter adapter = c37336Ho2.getAdapter();
            c37336Ho2.setAdapter((ListAdapter) null);
            if (!TextUtils.isEmpty(charSequence)) {
                FbTextView fbTextView = c37336Ho2.A04;
                if (c37336Ho2.getHeaderViewsCount() == 1) {
                    c37336Ho2.removeHeaderView(fbTextView);
                }
                c37336Ho2.addHeaderView(fbTextView, null, false);
                fbTextView.setText(charSequence);
            } else if (c37336Ho2.getHeaderViewsCount() == 1) {
                c37336Ho2.removeHeaderView(c37336Ho2.A04);
            }
            c37336Ho2.setAdapter(adapter);
        }
        c37336Ho2.setAdapter((ListAdapter) this.A01);
        c37336Ho2.setOnItemClickListener(this.A01);
        boolean z = this.A03;
        if (c37336Ho2.A05 != z) {
            c37336Ho2.A05 = z;
            c37336Ho2.requestLayout();
            c37336Ho2.invalidate();
        }
        boolean z2 = this.A0U;
        if (c37336Ho2.A06 != z2) {
            c37336Ho2.A06 = z2;
            c37336Ho2.requestLayout();
            c37336Ho2.invalidate();
        }
        int i = this.A0B;
        if (c37336Ho2.A02 != i) {
            c37336Ho2.A02 = i;
            c37336Ho2.requestLayout();
            c37336Ho2.invalidate();
        }
        float f = this.A00;
        if (f > 0.0f && c37336Ho2.A00 != f) {
            c37336Ho2.A00 = f;
            c37336Ho2.requestLayout();
            c37336Ho2.invalidate();
        }
        WeakReference weakReference = this.A0P;
        if (weakReference != null && (viewA0h = AbstractC36435HSq.A0h(weakReference)) != null && c37336Ho2.getMinimumWidth() == 0) {
            c37336Ho2.setMinimumWidth(viewA0h.getWidth());
        }
        return c37336Ho2;
    }
}
