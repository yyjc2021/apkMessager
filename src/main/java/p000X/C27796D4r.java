package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.D4r */
/* loaded from: classes6.dex */
public final class C27796D4r {
    public final C273418w A00 = C273518x.A00(67994);

    public static final ReshareHubTabModel A00(Context context, ThreadKey threadKey, String str, String str2, int i) {
        C27353CtH c27353CtH;
        String str3;
        int i2;
        FLJ flj = FLJ.A02;
        if (C24750yX.areEqual(str, flj.value)) {
            c27353CtH = new C27353CtH();
            String string = context.getString(2132031714);
            c27353CtH.A05 = string;
            str3 = "contentDescription";
            C2N6.A07(string, "contentDescription");
            c27353CtH.A02 = EnumC34131dQ.A4M;
            c27353CtH.A00 = i;
            c27353CtH.A08 = str2;
            c27353CtH.A04 = threadKey;
            c27353CtH.A01 = 2132031715;
            c27353CtH.A03 = flj;
            c27353CtH.A06 = context.getString(2132031709);
            i2 = 2132031710;
        } else {
            FLJ flj2 = FLJ.A03;
            if (!C24750yX.areEqual(str, flj2.value)) {
                return null;
            }
            c27353CtH = new C27353CtH();
            String string2 = context.getString(2132031720);
            c27353CtH.A05 = string2;
            str3 = "contentDescription";
            C2N6.A07(string2, "contentDescription");
            c27353CtH.A02 = EnumC34131dQ.A1B;
            c27353CtH.A00 = i;
            c27353CtH.A08 = str2;
            c27353CtH.A04 = threadKey;
            c27353CtH.A01 = 2132031721;
            c27353CtH.A03 = flj2;
            c27353CtH.A06 = context.getString(2132031712);
            i2 = 2132031713;
        }
        c27353CtH.A07 = context.getString(i2);
        ReshareHubTabModel reshareHubTabModel = new ReshareHubTabModel();
        String str4 = c27353CtH.A05;
        C2N6.A07(str4, str3);
        reshareHubTabModel.A05 = str4;
        EnumC34131dQ enumC34131dQ = c27353CtH.A02;
        C2N6.A07(enumC34131dQ, "icon");
        reshareHubTabModel.A02 = enumC34131dQ;
        reshareHubTabModel.A06 = c27353CtH.A06;
        reshareHubTabModel.A07 = c27353CtH.A07;
        reshareHubTabModel.A00 = c27353CtH.A00;
        String str5 = c27353CtH.A08;
        C2N6.A07(str5, "sessionId");
        reshareHubTabModel.A08 = str5;
        reshareHubTabModel.A04 = c27353CtH.A04;
        reshareHubTabModel.A01 = c27353CtH.A01;
        FLJ flj3 = c27353CtH.A03;
        C2N6.A07(flj3, "type");
        reshareHubTabModel.A03 = flj3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return reshareHubTabModel;
    }

    public final ReshareHubTabModel A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0H(fbUserSession, 0, str);
        List listA0w = C18O.A0w(C18O.A0k(C273418w.A09(this.A00), 36881425336763523L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        if (listA0w.isEmpty()) {
            return null;
        }
        return A00(context, threadKey, (String) listA0w.get(0), str, 0);
    }

    public final List A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0H(fbUserSession, 0, str);
        List listA0w = C18O.A0w(C18O.A0k(C273418w.A09(this.A00), 36881425336763523L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
        int i = 0;
        for (Object obj : listA0w) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            arrayListA1R.add(A00(context, threadKey, (String) obj, str, i));
            i = i2;
        }
        return AbstractC12100Xa.A0j(arrayListA1R);
    }
}
