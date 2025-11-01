package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* renamed from: X.6jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141626jv {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public Map A06;
    public Map A07;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "enter";
            case 2:
                return "execute";
            case 3:
                return "exit";
            case 4:
                return "load";
            case 5:
                return "resolve";
            case 6:
                return "view";
            default:
                return "click";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "inlinecode";
            case 2:
                return "inlinelatex";
            case 3:
                return "inlinemap";
            case 4:
                return "inlinemediagrid";
            case 5:
                return "inlineplanner";
            case 6:
                return "inlinereel";
            case 7:
                return "inlinerichtext";
            case 8:
                return "inlinesources";
            case 9:
                return "richresponseresolver";
            case 10:
                return "sendmessagemutation";
            case 11:
                return "threadmessages";
            case 12:
                return "transparencyattribution";
            case 13:
                return "depnavtoppill";
            case 14:
                return "threaddepsheet";
            default:
                return "inlinetable";
        }
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "init";
            case 2:
                return "success";
            case 3:
                return "fail";
            case 4:
                return "stream";
            default:
                return "atomic";
        }
    }

    public final void A03() {
        Map mapA0E;
        Set setEntrySet;
        this.A04 = AnonymousClass002.A06();
        String strA03 = C7NH.A00;
        if (strA03 == null) {
            strA03 = C24750yX.A03(UUID.randomUUID());
            C7NH.A00 = strA03;
        }
        this.A05 = strA03;
        try {
            A04(EnumC40018Iyh.A08, C24750yX.A03(((C2JA) C272118f.A01(68515)).A01));
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), C18M.A00(1790));
            if (c62112rgA0A.isSampled()) {
                Long l = this.A04;
                c62112rgA0A.A6X("actual_event_time", Long.valueOf(l != null ? l.longValue() : 0L));
                String str = this.A05;
                if (str == null) {
                    str = "";
                }
                AbstractC93734aB.A1L(c62112rgA0A, str);
                Integer num = this.A02;
                c62112rgA0A.A7f("side", num != null ? 1 - num.intValue() != 0 ? "user" : "client" : "");
                Integer num2 = this.A00;
                c62112rgA0A.A7f("action", num2 != null ? A00(num2) : "");
                Integer num3 = this.A01;
                c62112rgA0A.A7f("context", num3 != null ? A01(num3) : "");
                Integer num4 = this.A03;
                c62112rgA0A.A7f("status", num4 != null ? A02(num4) : "");
                c62112rgA0A.A7f("platform", "android");
                Map map = this.A07;
                if (map == null || (setEntrySet = map.entrySet()) == null) {
                    mapA0E = C05A.A0E();
                } else {
                    int iA00 = C03S.A00(AnonymousClass177.A1Q(setEntrySet, 10));
                    if (iA00 < 16) {
                        iA00 = 16;
                    }
                    mapA0E = new LinkedHashMap(iA00);
                    Iterator it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        mapA0E.put(((EnumC40018Iyh) entryA13.getKey()).toString(), entryA13.getValue());
                    }
                }
                c62112rgA0A.A6Z("payload", mapA0E);
                Map mapA0E2 = this.A06;
                if (mapA0E2 == null) {
                    mapA0E2 = C05A.A0E();
                }
                c62112rgA0A.A6Z("extra_data", mapA0E2);
                c62112rgA0A.Beo();
            }
        } catch (Exception e) {
            C18960nH.A0H("MessengerMetaAILogging", "Failed to log event", e);
        }
    }

    public final void A04(EnumC40018Iyh enumC40018Iyh, String str) {
        C24750yX.A0I(enumC40018Iyh, str);
        Map mapA10 = this.A07;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            this.A07 = mapA10;
        }
        mapA10.put(enumC40018Iyh, str);
    }

    public final void A05(JPD jpd) {
        Map map;
        if (jpd == null || (map = jpd.A00) == null) {
            return;
        }
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            A04((EnumC40018Iyh) entryA13.getKey(), AnonymousClass001.A0i(entryA13));
        }
    }

    @NeverInline
    public final void A06(String str, String str2) {
        C24750yX.A0G(str2, 1);
        Map mapA10 = this.A06;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            this.A06 = mapA10;
        }
        mapA10.put(str, str2);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAILoggingEvent(timestamp=");
        sbA0k.append(this.A04);
        sbA0k.append(", sessionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", side=");
        Integer num = this.A02;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "user" : "client" : StrictModeDI.empty);
        sbA0k.append(", action=");
        Integer num2 = this.A00;
        sbA0k.append(num2 != null ? A00(num2) : StrictModeDI.empty);
        sbA0k.append(", context=");
        Integer num3 = this.A01;
        sbA0k.append(num3 != null ? A01(num3) : StrictModeDI.empty);
        sbA0k.append(", status=");
        Integer num4 = this.A03;
        sbA0k.append(num4 != null ? A02(num4) : StrictModeDI.empty);
        sbA0k.append(", payload=");
        sbA0k.append(this.A07);
        sbA0k.append(", extraData=");
        return AnonymousClass001.A0a(this.A06, sbA0k);
    }
}
