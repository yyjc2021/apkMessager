package p000X;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import kotlin.jvm.functions.Function2;

/* renamed from: X.6GC, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C6GC extends C0L1 implements Function2 {
    public static final C6GC A00 = new C6GC();

    public C6GC() {
        super(2, C6G9.class, "setClippingColor", "setClippingColor(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C6G9 c6g9 = (C6G9) obj;
        int iIntValue = ((Number) obj2).intValue();
        C24750yX.A0G(c6g9, 0);
        if (c6g9.A02.getColor() != iIntValue) {
            if (iIntValue != 0 || c6g9.A01 == 0) {
                c6g9.A02 = new Paint(1);
            } else {
                c6g9.A02.setAlpha(255);
                c6g9.A02.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            c6g9.A02.setColor(iIntValue);
            c6g9.A04 = true;
            c6g9.invalidateSelf();
        }
        return C0Es.A00;
    }
}
