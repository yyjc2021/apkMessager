package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;

/* loaded from: classes9.dex */
public final class NzR implements InterfaceC50478OUp {
    public final /* synthetic */ NzB A00;

    public NzR(NzB nzB) {
        this.A00 = nzB;
    }

    @Override // p000X.InterfaceC50478OUp
    public final void Bfp(EnumC46668MKu enumC46668MKu) {
        NzB nzB = this.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("logTag", String.valueOf(enumC46668MKu));
        nzB.A09(bundleA0G, WebViewToServiceMessageEnum.A0Y);
    }
}
