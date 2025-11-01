package p000X;

import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NFO {
    public String A01;
    public String A02;
    public String A03;
    public final String A04;
    public Integer A00 = null;
    public final Set A05 = AnonymousClass001.A0x();
    public final Set A07 = AnonymousClass001.A0x();
    public final Set A06 = AnonymousClass001.A0x();

    public NFO(String str) {
        this.A04 = str;
    }

    public static ArrayList A00(List list) throws NoSuchAlgorithmException {
        String str;
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NFO nfo = (NFO) it.next();
            Set set = nfo.A07;
            ArrayList arrayListA0u = AnonymousClass001.A0u(set.size());
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                C47683MmT c47683MmT = new C47683MmT();
                c47683MmT.A00 = strA0h;
                arrayListA0u.add(c47683MmT);
            }
            Set set2 = nfo.A05;
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(set2.size());
            Iterator it3 = set2.iterator();
            while (it3.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it3);
                C47682MmS c47682MmS = new C47682MmS();
                c47682MmS.A00 = strA0h2;
                arrayListA0u2.add(c47682MmS);
            }
            String strA00 = AbstractC48513N8e.A00(nfo.toString());
            AnonymousClass066.A00(strA00);
            C48190Mvc c48190Mvc = new C48190Mvc();
            c48190Mvc.A06 = nfo.A04;
            Integer num = nfo.A00;
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        str = "REMOVE";
                        break;
                    case 2:
                        str = "UPDATE";
                        break;
                    default:
                        str = "ADD";
                        break;
                }
            } else {
                str = null;
            }
            c48190Mvc.A04 = str;
            c48190Mvc.A05 = nfo.A01;
            c48190Mvc.A01 = nfo.A02;
            c48190Mvc.A02 = nfo.A03;
            c48190Mvc.A08 = arrayListA0u;
            c48190Mvc.A07 = arrayListA0u2;
            c48190Mvc.A03 = strA00;
            c48190Mvc.A00 = strA00;
            arrayListA0r.add(c48190Mvc);
        }
        return arrayListA0r;
    }

    public String toString() {
        ArrayList arrayListA0v = AnonymousClass001.A0v(this.A07);
        ArrayList arrayListA0v2 = AnonymousClass001.A0v(this.A05);
        Collections.sort(arrayListA0v);
        Collections.sort(arrayListA0v2);
        return TextUtils.join(";", new String[]{this.A04, this.A01, this.A02, this.A03, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0v), TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0v2)});
    }
}
