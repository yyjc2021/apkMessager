package p000X;

import androidx.compose.foundation.layout.SizeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U3Q extends C0RQ implements Function2 {
    public final /* synthetic */ float $height;
    public final /* synthetic */ float $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3Q(float f, float f2) {
        super(2);
        this.$width = f;
        this.$height = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            float f = this.$width;
            float f2 = this.$height;
            Function1 function1 = AbstractC57772Suu.A00;
            SizeElement sizeElement = new SizeElement();
            sizeElement.A03 = f;
            sizeElement.A02 = f2;
            sizeElement.A01 = f;
            sizeElement.A00 = f2;
            sizeElement.A05 = true;
            sizeElement.A04 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC58569TUj.A03(interfaceC10960Sg, sizeElement, 0);
        }
        return C0Es.A00;
    }
}
