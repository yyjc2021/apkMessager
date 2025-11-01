package p000X;

import android.content.Context;
import com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowBloksActivity;

/* loaded from: classes9.dex */
public abstract class MYP {
    public void A00() {
        if (this instanceof C45154LTu) {
            C45154LTu c45154LTu = (C45154LTu) this;
            C78343kV.A03.A05("JoinerTransparencyController", "Successfully launched bloks action", C18N.A1Z());
            C8BA c8ba = c45154LTu.A02;
            String strA0g = C18O.A0g(c45154LTu.A00);
            C48147Mug c48147Mug = c45154LTu.A01;
            c8ba.A01 = strA0g;
            c8ba.A00 = c48147Mug;
            return;
        }
        if (this instanceof C45153LTt) {
            C45153LTt c45153LTt = (C45153LTt) this;
            int i = c45153LTt.f2721$t;
            Object obj = c45153LTt.A00;
            if (i == 0) {
                AbstractC165617oR.A1T((C133746Pz) AbstractC165627oS.A12((Context) obj, 49494), 2132027364);
                return;
            }
            MessengerPrivacyFlowBloksActivity messengerPrivacyFlowBloksActivity = (MessengerPrivacyFlowBloksActivity) obj;
            if (messengerPrivacyFlowBloksActivity.isDestroyed()) {
                return;
            }
            DialogC37021HhG dialogC37021HhG = messengerPrivacyFlowBloksActivity.A00;
            if (dialogC37021HhG == null) {
                C24750yX.A0O("loadingDialog");
                throw C0RU.createAndThrow();
            }
            dialogC37021HhG.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Throwable th) {
        String str;
        String str2;
        if (this instanceof C45154LTu) {
            C45154LTu c45154LTu = (C45154LTu) this;
            C78353kW c78353kW = C78343kV.A03;
            c78353kW.A06("JoinerTransparencyController", "Bloks action failed to launch, starting call anyway", new Object[0]);
            C48147Mug c48147Mug = c45154LTu.A01;
            c48147Mug.A04.setFuture(AnonymousClass463.A03(c48147Mug.A00, c48147Mug.A01, c48147Mug.A02, c48147Mug.A03));
            C8BA c8ba = c45154LTu.A02;
            c78353kW.A05("JoinerTransparencyController", "Resetting controller state", new Object[0]);
            c8ba.A01 = null;
            c8ba.A00 = null;
            return;
        }
        if (!(this instanceof C45153LTt)) {
            if (1 - ((C45152LTs) this).f2720$t == 0) {
                C18960nH.A05(N6E.class, "Failed to CSAT launch action", th);
                return;
            }
            return;
        }
        C45153LTt c45153LTt = (C45153LTt) this;
        if (c45153LTt.f2721$t != 0) {
            C24750yX.A0G(th, 0);
            MessengerPrivacyFlowBloksActivity messengerPrivacyFlowBloksActivity = (MessengerPrivacyFlowBloksActivity) c45153LTt.A00;
            if (messengerPrivacyFlowBloksActivity.isDestroyed()) {
                MLZ mlz = new MLZ("Error in executing Bloks action", th);
                C273418w.A06(messengerPrivacyFlowBloksActivity.A0A).softReport("ConsentUIFramework-Alaska", mlz);
                str = messengerPrivacyFlowBloksActivity.A02;
                if (str == null) {
                    NMy.A01(null, str, mlz);
                    return;
                }
                str2 = "experienceId";
            } else {
                DialogC37021HhG dialogC37021HhG = messengerPrivacyFlowBloksActivity.A00;
                if (dialogC37021HhG == null) {
                    str2 = "loadingDialog";
                } else {
                    dialogC37021HhG.dismiss();
                    MLZ mlz2 = new MLZ("Error in executing Bloks action", th);
                    C273418w.A06(messengerPrivacyFlowBloksActivity.A0A).softReport("ConsentUIFramework-Alaska", mlz2);
                    str = messengerPrivacyFlowBloksActivity.A02;
                    if (str == null) {
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }
}
