package p000X;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IN3 extends C1H4 {
    public Uri A00;
    public C29X A01;
    public Integer A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uri = this.A00;
        Integer num = this.A03;
        Integer num2 = this.A02;
        boolean z = this.A05;
        C18P.A1J(num, num2);
        KKS kks = new KKS();
        kks.A01 = num;
        kks.A00 = num2;
        kks.A02 = z;
        kks.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function0 = this.A04;
        C29X c29x = this.A01;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        C24750yX.A0G(uri, 1);
        IMI imi = new IMI();
        imi.A00 = uri;
        imi.A02 = kks;
        imi.A03 = function0;
        imi.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return imi;
    }
}
