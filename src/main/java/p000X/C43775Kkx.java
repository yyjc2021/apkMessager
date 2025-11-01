package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkx */
/* loaded from: classes8.dex */
public final class C43775Kkx extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2588$t;
    public final long A00;
    public final long A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43775Kkx(Object obj, int i, long j, long j2) {
        super(1);
        this.f2588$t = i;
        this.A02 = obj;
        this.A01 = j;
        this.A00 = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        if (this.f2588$t != 0) {
            InterfaceC22262Aii interfaceC22262Aii = (InterfaceC22262Aii) obj;
            C24750yX.A0G(interfaceC22262Aii, 0);
            interfaceC22262Aii.C9h((byte[]) this.A02, this.A00, this.A01);
            return C0Es.A00;
        }
        CharSequence text = AbstractC36437HSs.A0S((View) this.A02).getText(R.string._name_removed__res_0x7f140113);
        C24750yX.A0C(text);
        Integer num = C0RG.A01;
        Integer num2 = C0RG.A00;
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        long j = this.A01;
        long j2 = this.A00;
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
