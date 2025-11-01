package p000X;

import android.view.View;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;
import com.facebook.user.model.User;

/* renamed from: X.Gmr */
/* loaded from: classes7.dex */
public final class C35206Gmr implements InterfaceC36375HQa {
    public final /* synthetic */ C25691C4m A00;

    public C35206Gmr(C25691C4m c25691C4m) {
        this.A00 = c25691C4m;
    }

    @Override // p000X.InterfaceC36375HQa
    public void C2k(View view, String str) {
        FhG fhG = this.A00.A06;
        if (fhG != null) {
            fhG.A09(C5QV.A0F, str);
        }
    }

    @Override // p000X.InterfaceC36375HQa
    public void CIM(Integer num) {
        String str;
        String string;
        C24750yX.A0G(num, 0);
        C25691C4m c25691C4m = this.A00;
        c25691C4m.A1e();
        if (c25691C4m.A01 == null) {
            str = "fbUserSession";
        } else {
            User user = c25691C4m.A0A;
            String str2 = user != null ? user.A17 : null;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_birthday_spark_viewer_click_event");
            if (c62112rgA0A.isSampled() && str2 != null) {
                c62112rgA0A.A0C();
                ERU eru = new ERU();
                ECF.A1M(C2KN.A04, eru);
                eru.A01(C2KO.A03, "minor_surface");
                eru.A01(EnumC131656Hr.A0D, "entry_point");
                c62112rgA0A.A7h(eru, "surface");
                ERV erv = new ERV();
                AbstractC22352AkD.A1A(C2KS.A0S, erv);
                C18O.A10(new ERY(), erv, C18O.A0c(str2));
                ERW erw = new ERW();
                erw.A06("id", C18O.A0Z());
                erv.A02(erw, "message_thread");
                c62112rgA0A.A7h(erv, "target");
                ERT ert = new ERT();
                ert.A01(C2KS.A13, C18M.A00(76));
                c62112rgA0A.A7h(ert, "action_context");
                c62112rgA0A.Beo();
            }
            C43961wV c43961wV = c25691C4m.A0B;
            str = "reactionsComposerViewStubHolder";
            if (c43961wV != null) {
                if (((MontageViewerReactionsComposerView) c43961wV.A01()).A0X()) {
                    C43961wV c43961wV2 = c25691C4m.A0B;
                    string = c43961wV2 != null ? ((MontageViewerReactionsComposerView) c43961wV2.A01()).A03.A05.getText().toString() : null;
                }
                FhG fhG = c25691C4m.A06;
                if (fhG != null) {
                    fhG.A08(c25691C4m, string, num.intValue() != 0 ? "swiped_up_on_story" : "tapped_reply_bar");
                    return;
                }
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36375HQa
    public void CIU() {
    }

    @Override // p000X.InterfaceC36375HQa
    public void CRs(float f) {
        this.A00.A1e();
    }
}
