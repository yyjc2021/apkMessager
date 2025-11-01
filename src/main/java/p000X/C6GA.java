package p000X;

import android.graphics.Paint;
import kotlin.jvm.functions.Function2;

/* renamed from: X.6GA, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C6GA extends C0L1 implements Function2 {
    public static final C6GA A00 = new C6GA();

    public C6GA() {
        super(2, C6G9.class, "setBackgroundColor", "setBackgroundColor(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C6G9 c6g9 = (C6G9) obj;
        int iIntValue = ((Number) obj2).intValue();
        C24750yX.A0G(c6g9, 0);
        Paint paint = c6g9.A05;
        if (paint.getColor() != iIntValue) {
            paint.setColor(iIntValue);
            c6g9.invalidateSelf();
        }
        return C0Es.A00;
    }
}
