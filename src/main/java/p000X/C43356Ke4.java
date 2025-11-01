package p000X;

import android.widget.ImageView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ke4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43356Ke4 extends C0L1 implements Function2 {
    public static final C43356Ke4 A00 = new C43356Ke4();

    public C43356Ke4() {
        super(2, ImageView.class, "setScaleType", "setScaleType(Landroid/widget/ImageView$ScaleType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImageView imageView = (ImageView) obj;
        C24750yX.A0G(imageView, 0);
        imageView.setScaleType((ImageView.ScaleType) obj2);
        return C0Es.A00;
    }
}
