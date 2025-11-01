package p000X;

import android.graphics.Paint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PU extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A03;

    public C9PU() {
        super("StyledLine");
    }

    public static C195049Ib A05(C41681s6 c41681s6) {
        C9PU c9pu = new C9PU();
        C195049Ib c195049Ib = new C195049Ib(c9pu, c41681s6, 0, 0);
        c195049Ib.A03 = new String[]{"thickness"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c195049Ib.A02 = bitSetA1D;
        c195049Ib.A00 = c9pu;
        c195049Ib.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195049Ib;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int iIntValue;
        boolean z;
        C4KA c4kaA01;
        int iIntValue2;
        Paint.Cap cap;
        int i = this.A00;
        Integer num = this.A03;
        Integer num2 = this.A01;
        Integer num3 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        if (num != null) {
            iIntValue = num.intValue();
            if (iIntValue == 1) {
                z = true;
                c4kaA01 = C26D.A01(c41681s6, null, 0);
            }
            c4kaA01.A0L();
            c4kaA01.A2Q(C28u.FLEX_START);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            int iIntValue3 = num3 == null ? num3.intValue() : -16777216;
            iIntValue2 = num2 == null ? num2.intValue() : -1;
            C99P c99p = new C99P();
            c99p.A00 = iIntValue;
            Paint paint = new Paint();
            paint.setColor(iIntValue3);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(i);
            if (iIntValue2 == 0) {
                if (iIntValue2 == 1) {
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    paint.setAntiAlias(true);
                } else if (iIntValue2 == 2) {
                    cap = Paint.Cap.SQUARE;
                }
                c99p.A01 = paint;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49312FhA05.A2S(c99p);
                c49312FhA05.A0L();
                c49312FhA05.A1J(z ? i : 0);
                c49312FhA05.A19(z ? 0 : i);
                c49312FhA05.A0K();
                c4kaA01.A2O(c49312FhA05);
                C1GB c1gbA2N = c4kaA01.A2N();
                C24750yX.A0C(c1gbA2N);
                return c1gbA2N;
            }
            cap = Paint.Cap.BUTT;
            paint.setStrokeCap(cap);
            c99p.A01 = paint;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c49312FhA05.A2S(c99p);
            c49312FhA05.A0L();
            c49312FhA05.A1J(z ? i : 0);
            c49312FhA05.A19(z ? 0 : i);
            c49312FhA05.A0K();
            c4kaA01.A2O(c49312FhA05);
            C1GB c1gbA2N2 = c4kaA01.A2N();
            C24750yX.A0C(c1gbA2N2);
            return c1gbA2N2;
        }
        iIntValue = 0;
        z = false;
        c4kaA01 = AbstractC474926y.A01(c41681s6, null);
        c4kaA01.A0L();
        c4kaA01.A2Q(C28u.FLEX_START);
        C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
        if (num3 == null) {
        }
        if (num2 == null) {
        }
        C99P c99p2 = new C99P();
        c99p2.A00 = iIntValue;
        Paint paint2 = new Paint();
        paint2.setColor(iIntValue3);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(i);
        if (iIntValue2 == 0) {
        }
        paint2.setStrokeCap(cap);
        c99p2.A01 = paint2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c49312FhA052.A2S(c99p2);
        c49312FhA052.A0L();
        c49312FhA052.A1J(z ? i : 0);
        c49312FhA052.A19(z ? 0 : i);
        c49312FhA052.A0K();
        c4kaA01.A2O(c49312FhA052);
        C1GB c1gbA2N22 = c4kaA01.A2N();
        C24750yX.A0C(c1gbA2N22);
        return c1gbA2N22;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, null, Float.valueOf(0.0f), this.A03, Integer.valueOf(this.A00)};
    }
}
