package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.meta.foa.cds.CdsBottomSheetTopSpan;

/* loaded from: classes8.dex */
public final class K3K implements InterfaceC50439OSs {
    public final /* synthetic */ float A00;
    public final /* synthetic */ CdsBottomSheetTopSpan A01;

    public K3K(CdsBottomSheetTopSpan cdsBottomSheetTopSpan, float f) {
        this.A01 = cdsBottomSheetTopSpan;
        this.A00 = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // p000X.InterfaceC50439OSs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B6c(View view, int i) {
        float f;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = this.A01;
        if (!(cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.C0493Dp)) {
            if (cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.ScreenPercent) {
                f = this.A00 - (((CdsBottomSheetTopSpan.ScreenPercent) cdsBottomSheetTopSpan).A00 / 100.0f);
            }
            ViewParent parent = view == null ? view.getParent() : null;
            View view2 = parent instanceof View ? (View) parent : null;
            int paddingBottom = view2 == null ? view2.getPaddingBottom() : 0;
            return Math.min((view != null ? view.getMeasuredHeight() : 0) + paddingBottom, ((int) (f * (i - paddingBottom))) + paddingBottom);
        }
        if (view != null) {
            Context contextA0B = AbstractC93734aB.A0B(view);
            C24750yX.A0G((CdsBottomSheetTopSpan.C0493Dp) cdsBottomSheetTopSpan, 0);
            i -= AbstractC36438HSt.A0A(contextA0B, r3.A00, 1);
        }
        f = this.A00;
        if (view == null) {
        }
        if (parent instanceof View) {
        }
        if (view2 == null) {
        }
        return Math.min((view != null ? view.getMeasuredHeight() : 0) + paddingBottom, ((int) (f * (i - paddingBottom))) + paddingBottom);
    }
}
