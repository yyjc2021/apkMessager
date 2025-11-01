package p000X;

import android.content.Context;
import android.view.View;
import com.meta.foa.cds.CdsBottomSheetTopSpan;

/* renamed from: X.Hex, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36888Hex implements InterfaceC50439OSs {
    public final /* synthetic */ float A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ CdsBottomSheetTopSpan A02;

    public C36888Hex(Context context, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, float f) {
        this.A02 = cdsBottomSheetTopSpan;
        this.A00 = f;
        this.A01 = context;
    }

    @Override // p000X.InterfaceC50439OSs
    public final int B6c(View view, int i) {
        float f;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = this.A02;
        if (cdsBottomSheetTopSpan == null) {
            f = this.A00;
        } else if (cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.C0493Dp) {
            Context context = this.A01;
            C24750yX.A0G((CdsBottomSheetTopSpan.C0493Dp) cdsBottomSheetTopSpan, 0);
            i -= AbstractC36438HSt.A0A(context, r3.A00, 1);
            f = this.A00;
        } else {
            if (!(cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.ScreenPercent)) {
                throw C18N.A16();
            }
            f = this.A00 - (((CdsBottomSheetTopSpan.ScreenPercent) cdsBottomSheetTopSpan).A00 / 100.0f);
        }
        return (int) (f * i);
    }
}
