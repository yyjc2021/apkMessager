package p000X;

import android.net.Uri;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.messaging.audio.fetch.RequestIgnoredException;

/* renamed from: X.6Py */
/* loaded from: classes4.dex */
public final class C133736Py extends AbstractC64482w2 {
    public final C273418w A00 = C273518x.A00(16518);
    public final C273418w A01 = C273518x.A00(16831);

    @Override // p000X.AbstractC64482w2
    public InterfaceC12540aG A03() {
        return (InterfaceC12540aG) this.A00.A00.get();
    }

    public final void A07(Uri uri, Throwable th, long j, boolean z) {
        super.A05(uri, th instanceof RequestIgnoredException ? "REQUEST_IGNORED" : ((FbDataConnectionManager) C273418w.A0D(this.A01)).A04().name(), th, j, z);
    }

    public final void A08(Integer num, Integer num2) {
        C24750yX.A0G(num, 1);
        String strA00 = num2 != null ? AbstractC202399it.A00(num2) : null;
        int iIntValue = num.intValue();
        super.Bgl(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? C83W.LOCK : C83W.CLICK : C83W.LONG_CLICK : C83W.IMPRESSION, strA00);
    }
}
