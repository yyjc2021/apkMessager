package p000X;

import android.view.View;
import kotlin.jvm.functions.Function3;

/* renamed from: X.E4o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29999E4o extends C0RQ implements Function3 {
    public final /* synthetic */ int $layerType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29999E4o(int i) {
        super(3);
        this.$layerType = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj2;
        int i = 1;
        int iA04 = AbstractC93754aD.A04(view, obj3, 1);
        int layerType = view.getLayerType();
        int i2 = this.$layerType;
        if (i2 != 1) {
            i = 0;
            if (i2 == iA04) {
                i = 2;
            }
        }
        if (view.getLayerType() != i) {
            view.setLayerType(i, null);
        }
        return new C2K7(new C22457Alx(layerType, 20, view));
    }
}
