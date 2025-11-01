package p000X;

import android.content.Context;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class NHA {
    public static final ArrayList A00(C48706NLt c48706NLt, String str, boolean z) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(str);
        NGo nGo = new NGo();
        MW9 mw9 = c48706NLt.A01;
        nGo.A05(mw9.A02, c48706NLt.A03.A01);
        NGo.A00(nGo, str);
        long j = mw9.A00;
        StringBuilder sb = nGo.A00;
        AbstractC44811L6q.A1S(sb, "Max-Age");
        sb.append(j);
        sb.append(";");
        StringBuilder sb2 = nGo.A00;
        sb2.append("SameSite");
        sb2.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sb2.append("None");
        sb2.append(";");
        arrayListA19.add(C24750yX.A03(sb2));
        C48008Mrz c48008Mrz = c48706NLt.A00;
        String str2 = c48008Mrz.A02;
        if ((str2 != null && str2.length() != 0) || z) {
            NGo nGo2 = new NGo();
            nGo2.A05(c48706NLt.A01.A01, str2);
            NGo.A00(nGo2, str);
            nGo2.A03(z ? 946684800L : c48008Mrz.A00);
            StringBuilder sb3 = nGo2.A00;
            AnonymousClass001.A1F("SameSite", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, "None", sb3);
            sb3.append(";");
            arrayListA19.add(C24750yX.A03(sb3));
        }
        return arrayListA19;
    }

    public static final C03R A01(C48706NLt c48706NLt) {
        C48710NLy c48710NLy;
        String str;
        String strA00 = AbstractC47020Man.A00(c48706NLt.A03.A03);
        if (strA00.length() == 0) {
            c48710NLy = NBY.A01;
            str = "Invalid url";
        } else {
            boolean zA05 = c48706NLt.A05(strA00);
            c48710NLy = NBY.A01;
            if (zA05) {
                C48710NLy.A01(c48710NLy, "URL is validated");
                return C18N.A17(AnonymousClass001.A0K(), C24750yX.A03(AbstractC93734aB.A0F(strA00).buildUpon().clearQuery().build()));
            }
            str = "Domain not allowed to set cookies or local storage";
        }
        C48710NLy.A01(c48710NLy, str);
        return C18N.A17(false, "");
    }

    public static final void A02(Context context, C48706NLt c48706NLt, boolean z) {
        C03R c03rA01 = A01(c48706NLt);
        boolean zA1U = AnonymousClass001.A1U(c03rA01.first);
        String str = (String) c03rA01.second;
        if (zA1U) {
            HashMap mapA0w = AnonymousClass001.A0w();
            ArrayList arrayListA00 = A00(c48706NLt, c48706NLt.A04, z);
            MW9 mw9 = c48706NLt.A01;
            String str2 = mw9.A03;
            ArrayList arrayListA002 = A00(c48706NLt, str2, z);
            String strA0Z = AbstractC10760Rg.A0Z("https://", str2);
            if (mw9.A0C) {
                String str3 = c48706NLt.A04;
                C24750yX.A0Q(0, str3, str2);
                if (!str3.endsWith(str2)) {
                    mapA0w.put(str, arrayListA00);
                }
            }
            mapA0w.put(strA0Z, arrayListA002);
            C48710NLy c48710NLy = NBY.A01;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("For url ");
            sbA0k.append(str);
            C48710NLy.A01(c48710NLy, AnonymousClass001.A0Z(mapA0w, ", setting bwp cookies- ", sbA0k));
            AbstractC48728NNx.A03(context, mapA0w, true);
        }
    }
}
