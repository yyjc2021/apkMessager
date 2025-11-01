package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;

/* renamed from: X.GtO */
/* loaded from: classes7.dex */
public final class C35499GtO implements InterfaceC36406HRg {
    public final /* synthetic */ EW2 A00;

    public C35499GtO(EW2 ew2) {
        this.A00 = ew2;
    }

    @Override // p000X.InterfaceC36406HRg
    public void CAP(ThreadKey threadKey, LifeEvent lifeEvent) {
        String str;
        EW2 ew2 = this.A00;
        if (ew2.A01 == null) {
            C24750yX.A0O("sharingConfig");
        } else {
            if (!C31351Sk.A00()) {
                ELN eln = (ELN) C273418w.A0D(ew2.A09);
                FL5 fl5 = FL5.A03;
                int i = lifeEvent.A01;
                int i2 = lifeEvent.A00;
                Integer num = C0RG.A00;
                String str2 = lifeEvent.A0B;
                C24750yX.A0C(str2);
                String str3 = lifeEvent.A0F;
                C24750yX.A0C(str3);
                eln.A01(fl5, num, str2, str3, lifeEvent.A0D, i, i2);
            }
            ELL ell = ew2.A04;
            String str4 = "lifeEventsLogger";
            if (ell != null) {
                FL5 fl52 = FL5.A03;
                int i3 = lifeEvent.A01;
                int i4 = lifeEvent.A00;
                Integer num2 = C0RG.A00;
                String str5 = lifeEvent.A0B;
                C24750yX.A0C(str5);
                String str6 = lifeEvent.A0F;
                C24750yX.A0C(str6);
                ell.A04(fl52, num2, str5, str6, lifeEvent.A0D, i3, i4);
                if (ew2.A01 != null) {
                    if (!C31351Sk.A00()) {
                        ((C1289265n) AbstractC22356AkH.A0l(ew2, 68269)).A06(threadKey, "content_discovery_life_event");
                        return;
                    }
                    C34128G8f c34128G8f = (C34128G8f) AbstractC272018e.A05(99829);
                    FbUserSession fbUserSession = ew2.A00;
                    if (fbUserSession == null) {
                        str4 = "fbUserSession";
                    } else {
                        Context contextRequireContext = ew2.requireContext();
                        ELL ell2 = ew2.A04;
                        if (ell2 != null) {
                            synchronized (ell2) {
                                str = ell2.A01;
                            }
                            c34128G8f.A00(contextRequireContext, fbUserSession, lifeEvent, str);
                            ELL ell3 = ew2.A04;
                            if (ell3 != null) {
                                ell3.A01();
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O("sharingConfig");
            }
            C24750yX.A0O(str4);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36406HRg
    public void CAX(ThreadKey threadKey, LifeEvent lifeEvent) {
        EW2 ew2 = this.A00;
        ELL ell = ew2.A04;
        if (ell == null) {
            C24750yX.A0O("lifeEventsLogger");
            throw C0RU.createAndThrow();
        }
        FL5 fl5 = FL5.A03;
        ell.A02(fl5, lifeEvent.A00, lifeEvent.A01);
        LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment = new LifeEventsBottomSheetDialogFragment();
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putSerializable("surface", fl5);
        bundleA0A.putParcelable("life_event", lifeEvent);
        lifeEventsBottomSheetDialogFragment.setArguments(bundleA0A);
        lifeEventsBottomSheetDialogFragment.A0t(ew2.getChildFragmentManager(), "LifeEventsBottomSheetDialogFragment");
    }

    @Override // p000X.InterfaceC36406HRg
    public /* synthetic */ void CSa() {
    }
}
