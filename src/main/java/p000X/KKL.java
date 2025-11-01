package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKL implements InterfaceC44801L6f {
    public Uri A00;
    public Integer A01;
    public Integer A02;

    @Override // p000X.InterfaceC44387Kvq
    public C1GB BOe() {
        Uri uri = this.A00;
        Integer num = this.A02;
        Integer num2 = this.A01;
        C18Q.A0W(uri, num, num2);
        IN3 in3 = new IN3();
        in3.A00 = uri;
        in3.A03 = num;
        in3.A02 = num2;
        in3.A04 = null;
        in3.A05 = false;
        in3.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return in3;
    }
}
