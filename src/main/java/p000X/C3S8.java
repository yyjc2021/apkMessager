package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;

/* renamed from: X.3S8 */
/* loaded from: classes2.dex */
public final class C3S8 implements HNR {
    public Context A00;
    public C0X0 A01;
    public EnumC198429Yx A02;
    public EnumC28021Bz A03;
    public EnumC25905CJd A04;
    public String A05;
    public boolean A06;

    @Override // p000X.HNR
    public boolean BR7(Uri uri) {
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, null, this.A05, null, uri.getQueryParameter(AbstractC93724aA.A00(445)), null, this.A02.toString(), null, null, null, null, null, null, null, null, null, null, null, null);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            c22367AkTA0G.A0D(this.A00, this.A01, onThreadOpenSendMessageParamsMetadata, this.A04, null, this.A03.toString(), null, this.A06);
        }
        return true;
    }
}
