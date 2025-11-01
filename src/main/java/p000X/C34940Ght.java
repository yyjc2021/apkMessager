package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper$ProfileParam;

/* renamed from: X.Ght */
/* loaded from: classes7.dex */
public final class C34940Ght implements L0J {
    public static final String __redex_internal_original_name = "LaunchTimelineHelper$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34410GQa A01;

    public C34940Ght(FbUserSession fbUserSession, C34410GQa c34410GQa) {
        this.A01 = c34410GQa;
        this.A00 = fbUserSession;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) throws NumberFormatException {
        boolean z;
        C34410GQa c34410GQa = this.A01;
        FbUserSession fbUserSession = this.A00;
        LaunchTimelineHelper$ProfileParam launchTimelineHelper$ProfileParam = (LaunchTimelineHelper$ProfileParam) obj;
        C5S9 c5s9 = (C5S9) c34410GQa.A07.get();
        if (c5s9.A01) {
            c5s9.A01 = false;
            z = true;
        } else {
            c5s9.A00 = C273418w.A01(c5s9.A02);
            z = false;
        }
        if (z) {
            Uri uriA00 = C34410GQa.A00(c34410GQa, launchTimelineHelper$ProfileParam.A06);
            C34410GQa.A01(c34410GQa).A00("LaunchTimelineHelper", AnonymousClass001.A0Z(uriA00, "Open profile in IAB with time check, profileUri: ", AnonymousClass001.A0k()));
            ((GTB) c34410GQa.A04.get()).A0D(c34410GQa.A00, uriA00, fbUserSession, EnumC93794aH.A13);
            return;
        }
        C0M4 c0m4 = c34410GQa.A08;
        InterfaceC90164Io interfaceC90164IoA09 = C1CO.A09(c0m4);
        C1DO c1do = C1DO.A0A;
        boolean zA1V = C18N.A1V(c1do, interfaceC90164IoA09, 36312814616844083L);
        long jA0A = C18N.A0A(c1do, C1CO.A09(c0m4), 36594289593485433L);
        C34410GQa.A01(c34410GQa).A00("LaunchTimelineHelper", AbstractC10760Rg.A1D("Start gotoProfileInternal openFbAppBasedOnRam: ", zA1V));
        if (!zA1V) {
            C34410GQa.A02(fbUserSession, launchTimelineHelper$ProfileParam, c34410GQa, jA0A);
            return;
        }
        C45611zV c45611zV = (C45611zV) c34410GQa.A02.get();
        Context context = c34410GQa.A00;
        String str = launchTimelineHelper$ProfileParam.A06;
        boolean z2 = launchTimelineHelper$ProfileParam.A07;
        C24750yX.A0G(context, 0);
        AbstractC22360AkL.A1N(str, fbUserSession);
        C2AH c2ahA04 = C45611zV.A04(fbUserSession, new C35178Gls(context, fbUserSession, c45611zV, str, jA0A, z2), c45611zV);
        C1E6.A0C(c34410GQa.A01, new C28522DcC(3, jA0A, fbUserSession, launchTimelineHelper$ProfileParam, c34410GQa), c2ahA04);
    }
}
