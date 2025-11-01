package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function2;

/* renamed from: X.6GB, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C6GB extends C0L1 implements Function2 {
    public static final C6GB A00 = new C6GB();

    public C6GB() {
        super(2, C6G9.class, "setBackgroundDrawable", "setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C6G9 c6g9 = (C6G9) obj;
        C24750yX.A0G(c6g9, 0);
        c6g9.A03 = (Drawable) obj2;
        c6g9.invalidateSelf();
        return C0Es.A00;
    }
}
