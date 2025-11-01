package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;

/* renamed from: X.Owe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51634Owe extends AbstractC51621OwR {
    public static Bitmap A04;
    public static PorterDuffColorFilter A05;
    public static C53923Qiy A06;
    public static final ArrayList A07 = AnonymousClass001.A0u(5);
    public int A00;
    public Paint A01;
    public C51622OwS A02;
    public EnumSet A03;

    public static void A00(int[] iArr) {
        ArrayList arrayList = A07;
        int size = arrayList.size();
        if (size == 0) {
            iArr[0] = 0;
            iArr[1] = 0;
            return;
        }
        double dMax = Math.max(1.6d - (size * 0.1d), 1.1d);
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((AbstractC51615OwL) arrayList.get(i2)).A0B;
        }
        int i3 = ((int) (i * dMax)) + 1;
        iArr[0] = i3;
        iArr[1] = Math.max((i3 - i) - 1, 1);
    }

    @Override // p000X.AbstractC51615OwL, p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        long jNanoTime = System.nanoTime();
        super.A08(canvas);
        AbstractC50864Ofz.A1N(C53996QlE.A0L, jNanoTime);
    }

    @Override // p000X.AbstractC51621OwR, p000X.AbstractC51615OwL
    public C53997QlF A09(int i, int i2, int i3) throws IOException {
        C53997QlF c53997QlFA09 = super.A09(i, i2, i3);
        if (c53997QlFA09 != null) {
            c53997QlFA09.A02 = i;
            c53997QlFA09.A03 = i2;
            c53997QlFA09.A04 = i3;
        }
        return c53997QlFA09;
    }

    @Override // p000X.AbstractC51615OwL
    public void A0A() {
        super.A0A();
        ((AbstractC51615OwL) this).A0B = 0;
        ArrayList arrayList = A07;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            C53923Qiy c53923Qiy = ((AbstractC51615OwL) this).A04;
            if (c53923Qiy.A03 != -1) {
                c53923Qiy.A03 = -1;
            }
        }
        int[] iArr = ((AbstractC51615OwL) this).A05;
        A00(iArr);
        C53923Qiy c53923Qiy2 = ((AbstractC51615OwL) this).A04;
        c53923Qiy2.A01 = iArr[0];
        c53923Qiy2.A02 = iArr[1];
        c53923Qiy2.A02();
    }
}
