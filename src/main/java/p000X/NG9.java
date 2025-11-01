package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.facebook.browser.lite.extensions.autofill.base.jsbridge.AutofillSharedJSBridgeProxy;
import java.util.Map;
import java.util.concurrent.FutureTask;

/* loaded from: classes9.dex */
public final class NG9 {
    public Context A00;
    public Bundle A01;
    public View A02;
    public LifecycleOwner A03;
    public Observer A04;
    public C99454kk A05;
    public C48243Mxl A06;
    public C48213Mw2 A07;
    public LJ5 A08;
    public C48400N2s A09;
    public C46979MYz A0A;
    public MZY A0B;
    public C99414kg A0C;
    public C99424kh A0D;
    public MOM A0E;
    public MON A0F;
    public JV7 A0G;
    public C41875Jqv A0H;
    public MTP A0I;
    public C99434ki A0J;
    public InterfaceC50561OYr A0K;
    public InterfaceC50550OYb A0L;
    public LVK A0M;
    public C0NX A0N;
    public C48372N0p A0O;
    public NE0 A0P;
    public AnonymousClass473 A0Q;
    public Map A0R;
    public C4D0 A0S;
    public C4D0 A0T;

    public static BTP A00(NG9 ng9, C99544kt c99544kt) {
        BTP btp = ng9.A07.A0A.A01;
        AbstractC47037MbH.A00(ng9, c99544kt, btp);
        return btp;
    }

    public static void A01(NG9 ng9, C99544kt c99544kt) {
        N4a.A00(ng9, c99544kt);
        ng9.A0J.A00(c99544kt.A00());
    }

    public final C0X0 A02() {
        try {
            if (!C24750yX.areEqual(Thread.currentThread(), AnonymousClass001.A09().getLooper().getThread())) {
                FutureTask futureTask = new FutureTask(new LAp(this, 3));
                AnonymousClass001.A09().post(futureTask);
                return (C0X0) futureTask.get();
            }
            InterfaceC50561OYr interfaceC50561OYr = this.A0K;
            if (interfaceC50561OYr != null) {
                return interfaceC50561OYr.getParentFragmentManager();
            }
            return null;
        } catch (Exception unused) {
            NHD.A02(this.A0N, "parentFragmentManager was unable to be detected");
            return null;
        }
    }

    public final AutofillSharedJSBridgeProxy A03() {
        LVK lvk = this.A0M;
        if (lvk != null) {
            return (AutofillSharedJSBridgeProxy) this.A0R.get(lvk);
        }
        throw AnonymousClass001.A0L("WebView cannot be null");
    }
}
