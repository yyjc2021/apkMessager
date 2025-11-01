package p000X;

import android.graphics.RectF;
import com.github.mikephil.charting.data.Entry;

/* loaded from: classes11.dex */
public final class TF1 {
    public int A00;
    public int A01;
    public int A02;
    public final /* synthetic */ SQw A03;

    public TF1(SQw sQw) {
        this.A03 = sQw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(InterfaceC60080U6x interfaceC60080U6x, InterfaceC60204UDj interfaceC60204UDj) {
        float fMax = Math.max(0.0f, Math.min(1.0f, this.A03.A04.A00));
        SQe sQe = (SQe) interfaceC60080U6x;
        Integer num = C0RG.A00;
        TNN tnn = sQe.A0C;
        RectF rectF = ((AbstractC56362S3g) sQe).A0F.A04;
        float f = rectF.left;
        float f2 = rectF.bottom;
        SR0 sr0 = sQe.A0B;
        tnn.A05(sr0, f, f2);
        float fMax2 = (float) Math.max(((SQj) ((AbstractC56362S3g) sQe).A08).A01, sr0.A00);
        TNN tnn2 = sQe.A0C;
        RectF rectF2 = ((AbstractC56362S3g) sQe).A0F.A04;
        float f3 = rectF2.right;
        float f4 = rectF2.bottom;
        SR0 sr02 = sQe.A0A;
        tnn2.A05(sr02, f3, f4);
        float fMin = (float) Math.min(((SQj) ((AbstractC56362S3g) sQe).A08).A00, sr02.A00);
        Entry entryAmV = interfaceC60204UDj.AmV(C0RG.A01, fMax2, Float.NaN);
        Entry entryAmV2 = interfaceC60204UDj.AmV(num, fMin, Float.NaN);
        this.A01 = entryAmV == null ? 0 : ((SQl) interfaceC60204UDj).A04.indexOf(entryAmV);
        this.A00 = entryAmV2 != null ? ((SQl) interfaceC60204UDj).A04.indexOf(entryAmV2) : 0;
        this.A02 = (int) ((r1 - this.A01) * fMax);
    }
}
