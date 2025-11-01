package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kky, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43776Kky extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2589$t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43776Kky(LithoView lithoView, int i, int i2, long j, long j2) {
        super(1);
        this.f2589$t = i2;
        this.A03 = lithoView;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        int i = this.f2589$t;
        CharSequence text = AbstractC36437HSs.A0S((View) this.A03).getText(this.A00);
        C24750yX.A0C(text);
        Integer num = C0RG.A0C;
        Integer num2 = i != 0 ? C0RG.A01 : C0RG.A00;
        long j = this.A02;
        long j2 = this.A01;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C24750yX.A0J(num, num2);
        C39409IoZ c39409IoZ = new C39409IoZ(j, j2);
        IPR ipr = new IPR();
        ipr.A02 = text;
        ipr.A04 = num;
        ipr.A03 = num2;
        ipr.A00 = enumC65342xb;
        ipr.A01 = c39409IoZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ipr;
    }
}
