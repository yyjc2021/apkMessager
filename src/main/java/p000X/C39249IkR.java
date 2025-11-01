package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.widget.RoundedCornersFrameLayout;

/* renamed from: X.IkR */
/* loaded from: classes8.dex */
public final class C39249IkR extends RoundedCornersFrameLayout {
    public final /* synthetic */ DialogC37890Hzg A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39249IkR(Context context, DialogC37890Hzg dialogC37890Hzg) {
        super(context);
        this.A00 = dialogC37890Hzg;
    }

    @Override // android.view.View
    public void offsetTopAndBottom(int i) {
        super.offsetTopAndBottom(i);
        DialogC37890Hzg dialogC37890Hzg = this.A00;
        int i2 = DialogC37890Hzg.A08;
        View view = dialogC37890Hzg.A01;
        if (view instanceof InterfaceC44110KrG) {
            C24750yX.A0F(view);
            if (view.isInLayout()) {
                return;
            }
            Object obj = dialogC37890Hzg.A01;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.nativetemplates.fb.action.custombottomsheet2.OffsettableObserver");
            ((View) ((InterfaceC44110KrG) obj)).requestLayout();
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        DialogC37890Hzg dialogC37890Hzg = this.A00;
        int i3 = DialogC37890Hzg.A08;
        int size = View.MeasureSpec.getSize(i2);
        int i4 = size - dialogC37890Hzg.A03;
        if (i4 >= 0) {
            size = i4;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
    }
}
