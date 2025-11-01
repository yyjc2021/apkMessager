package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;

/* loaded from: classes9.dex */
public final class Nzw implements InterfaceC15950gF {

    /* renamed from: $t */
    public final int f2961$t;
    public final Object A00;

    public Nzw(Object obj, int i) {
        this.f2961$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC15950gF
    public boolean Bd4(Context context, Uri uri) {
        switch (this.f2961$t) {
            case 0:
                C24750yX.A0G(uri, 0);
                if (C24750yX.A0W(ECE.A00(538), 1, C24750yX.A03(uri))) {
                    ((FbFragmentActivity) this.A00).finish();
                    return true;
                }
                return false;
            case 1:
                C24750yX.A0G(uri, 0);
                if (C24750yX.A0W("https://www.messenger.com/consent_framework_switch_account", 1, C24750yX.A03(uri))) {
                    MessengerPrivacyFlowActivity messengerPrivacyFlowActivity = (MessengerPrivacyFlowActivity) this.A00;
                    FJ0 fj0 = messengerPrivacyFlowActivity.A01;
                    if (fj0 == null) {
                        fj0 = new FJ0();
                        messengerPrivacyFlowActivity.A01 = fj0;
                    }
                    C0X0 c0x0BH4 = messengerPrivacyFlowActivity.BH4();
                    fj0.A04 = AbstractC165627oS.A0o(messengerPrivacyFlowActivity.A0A);
                    if (fj0.isAdded()) {
                        View view = fj0.mView;
                        if (view != null) {
                            view.invalidate();
                            return true;
                        }
                    } else {
                        if (c0x0BH4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        fj0.A0x(c0x0BH4, "MessengerPrivacyFlowActivity");
                    }
                    return true;
                }
                return false;
            default:
                C24750yX.A0G(uri, 0);
                try {
                    Uri uriA04 = C0C4.A04(uri.toString());
                    if (uriA04 != null) {
                        return new C14530dk().Bd4((Context) this.A00, uriA04);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C18960nH.A0G("GenericXmaYoutubePlayerWebviewPrimitiveComponent", "invalid uri and cannot be parsed");
                return false;
        }
    }
}
