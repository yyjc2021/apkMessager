package p000X;

import android.widget.ImageView;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38526IOt extends C1H4 {
    public C29X A00;
    public EnumC40032Iyw A01;
    public Integer A02;

    public C38526IOt(C29X c29x, EnumC40032Iyw enumC40032Iyw, Integer num) {
        C24750yX.A0G(enumC40032Iyw, 1);
        this.A01 = enumC40032Iyw;
        this.A02 = num;
        this.A00 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return new C38525IOs(AbstractC42038JuL.A09(c479229a, this.A01, null, this.A02), ImageView.ScaleType.CENTER_CROP, this.A00);
    }
}
