package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.3MD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MD {
    public static final C3MD A00 = new C3MD();
    public static final C273418w A01 = C18N.A0L();
    public static final Map A02 = C05A.A0D(C18N.A17("eng", "en"), C18N.A17("vie", "vi"), C18N.A17("zho", "zh"), C18N.A17("hin", "hi"), C18N.A17("ara", "ar"), C18N.A17("por", "pt"), C18N.A17("spa", "es"), C18N.A17("deu", "de"), C18N.A17("ita", "it"), C18N.A17("fra", "fr"), C18N.A17("ben", "bn"), C18N.A17("ind", "id"), C18N.A17("jpn", "ja"), C18N.A17("kor", "ko"), C18N.A17("rus", "ru"), C18N.A17("tha", "th"), C18N.A17("tur", "tr"), C18N.A17("tel", "te"), C18N.A17("tam", "ta"), C18N.A17("pan", "pa"), C18N.A17("pol", "pl"), C18N.A17("mar", "mr"));

    public static final void A00(C39C c39c, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "auto_dubbing_consumption");
        if (c62112rgA0A.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("language", str);
            c62112rgA0A.A5q(c39c, "event");
            if (str2 != null && str2.length() > 0) {
                c62112rgA0A.A6X(TraceFieldType.VideoId, C18O.A0c(str2));
            }
            c62112rgA0A.A6Z("client_extra_data", mapA0w);
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A01(String str, String str2, String str3, List list) {
        String strBGH;
        ?? A0t;
        List listA0w;
        if (C18N.A1X(C1CO.A03(), 72341933758422963L)) {
            strBGH = AbstractC203899mA.A00();
            if (C24750yX.areEqual(strBGH, AbstractC165597oP.A00(674))) {
                strBGH = "";
            }
        } else {
            strBGH = C273418w.A0B(A01).BGH(AbstractC189088vZ.A07);
            if (strBGH == null) {
            }
        }
        String strBGH2 = C273418w.A0B(A01).BGH(AbstractC189088vZ.A06);
        if (strBGH2 == null || (listA0w = C18O.A0w(strBGH2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null) {
            A0t = C17700kr.A00;
        } else {
            A0t = AnonymousClass001.A0t();
            for (Object obj : listA0w) {
                if (((String) obj).length() > 0) {
                    A0t.add(obj);
                }
            }
        }
        if (C18N.A1X(C1CO.A03(), 72339597297846493L) && str != null && str.length() > 0 && A0t.contains(str)) {
            A00(C39C.FB_REEL_AUTO_DUB_CONSUMPTION_DO_NOT_TRANSLATE_LANGUAGES_MATCH, str, str3);
        } else if (C18N.A1X(C1CO.A03(), 72339597297912030L) && strBGH.length() > 0 && !((list instanceof Collection) && list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(it.next(), strBGH)) {
                    A00(C39C.FB_REEL_AUTO_DUB_CONSUMPTION_PREFERRED_LANGUAGE_MATCH, strBGH, str3);
                    if (!strBGH.equals(str)) {
                        return strBGH;
                    }
                }
            }
            if (C18N.A1X(C1CO.A03(), 72339597296863442L)) {
            }
            if (!list.isEmpty()) {
            }
        } else {
            if (C18N.A1X(C1CO.A03(), 72339597296863442L) || str2 == null || str2.length() <= 0) {
                if (!list.isEmpty()) {
                    return null;
                }
                C116885eQ.A02.A00();
                return null;
            }
            if (!str2.equals(str)) {
                return str2;
            }
        }
        return AbstractC165597oP.A00(675);
    }
}
