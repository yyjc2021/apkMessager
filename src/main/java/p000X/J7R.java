package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.zero.protocol.params.FetchZeroInterstitialContentParams;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class J7R {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public Set A03;

    public void A00(String str, String str2, String str3) {
        C5H9 c5h9 = (C5H9) this.A00.get();
        C0M4 c0m4 = this.A01;
        FetchZeroInterstitialContentParams fetchZeroInterstitialContentParams = new FetchZeroInterstitialContentParams(((C57422hk) c0m4.get()).A00(), AbstractC36438HSt.A0v(c0m4));
        fetchZeroInterstitialContentParams.A01 = str;
        fetchZeroInterstitialContentParams.A02 = str2;
        fetchZeroInterstitialContentParams.A00 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5H9.A01(RequestPriority.INTERACTIVE, c5h9, fetchZeroInterstitialContentParams, KJX.A01(this, 40), C18M.A00(429), true);
    }
}
