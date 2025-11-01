package p000X;

import android.webkit.ValueCallback;

/* renamed from: X.Nbn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48836Nbn implements ValueCallback {
    public final /* synthetic */ OY0 A00;
    public final /* synthetic */ OW2 A01;

    public C48836Nbn(OY0 oy0, OW2 ow2) {
        this.A00 = oy0;
        this.A01 = ow2;
    }

    @Override // android.webkit.ValueCallback
    public /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
        String str = (String) obj;
        AbstractC48721NNh.A04(this.A00, (short) 2);
        OW2 ow2 = this.A01;
        if (ow2 != null) {
            ow2.CQQ(str);
        }
    }
}
