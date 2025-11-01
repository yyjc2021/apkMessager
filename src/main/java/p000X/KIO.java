package p000X;

import android.os.Bundle;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase;

/* loaded from: classes8.dex */
public final class KIO implements InterfaceC44474KxG {
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ ZeroOptinInterstitialActivityBase A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public KIO(Bundle bundle, ZeroOptinInterstitialActivityBase zeroOptinInterstitialActivityBase, String str, String str2) {
        this.A01 = zeroOptinInterstitialActivityBase;
        this.A02 = str;
        this.A00 = bundle;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC44474KxG
    public void onFailure(Throwable th) {
        ZeroOptinInterstitialActivityBase zeroOptinInterstitialActivityBase = this.A01;
        ((C1CI) ECG.A0t(zeroOptinInterstitialActivityBase.A00)).A06(new RunnableC42976KTc(this));
        C18N.A0I(zeroOptinInterstitialActivityBase.A03).DBI("zero_rating", AbstractC10760Rg.A0Z("Error performing the server request for opt in state: ", this.A03));
    }

    @Override // p000X.InterfaceC44474KxG
    public void onSuccess(String str) {
        ((C1CI) ECG.A0t(this.A01.A00)).A06(new RunnableC42975KTb(this));
    }
}
