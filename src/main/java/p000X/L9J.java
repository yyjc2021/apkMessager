package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class L9J {
    public String A00 = "2.0";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static Enum A00(Class cls, String str) {
        if (str == null) {
            str = "";
        }
        try {
            switch (str.hashCode()) {
                case -2022672681:
                    if (str.equals("INACTIVE_LOGGED_IN_ACCOUNTS")) {
                        str = "INACTIVE_LOGGED_IN_ACCOUNT";
                        break;
                    }
                    break;
                case -1637367954:
                    if (str.equals("FACEBOOK_RELEASE")) {
                        str = "FACEBOOK";
                        break;
                    }
                    break;
                case 430549694:
                    if (str.equals("SAVED_ACCOUNTS")) {
                        str = "SAVED_ACCOUNT";
                        break;
                    }
                    break;
                case 1925346054:
                    if (str.equals("ACTIVE")) {
                        str = "ACTIVE_ACCOUNT";
                        break;
                    }
                    break;
            }
            return Enum.valueOf(cls, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static void A01(EnumC46662MKo enumC46662MKo, Integer num, String str, String str2, String str3, String str4, String str5, Map map, L9J l9j) {
        C56332fO c56332fOA02 = l9j.A02();
        if (c56332fOA02 != null) {
            if (!"".isEmpty() || C0JZ.A00(c56332fOA02)) {
                c56332fOA02.A08(enumC46662MKo, "event");
                c56332fOA02.A08((MK4) A00(MK4.class, num.intValue() != 0 ? "DEVICE_ITEM" : "ACCOUNT_ITEM"), "item_type");
                c56332fOA02.A08((MK2) A00(MK2.class, str2), "target_credential_source");
                c56332fOA02.A08((MK1) A00(MK1.class, str), "target_app_source");
                c56332fOA02.A08((MK3) A00(MK3.class, str3), "target_device_item_source");
                c56332fOA02.A0C("failure_reason", str4);
                c56332fOA02.A0C(ECE.A00(499), str5);
                c56332fOA02.A00.A6Z("debug_test_data", map);
                c56332fOA02.A0C("version_id", l9j.A00);
                c56332fOA02.A0C("table_join_id", "");
                c56332fOA02.Beo();
            }
        }
    }

    public abstract C56332fO A02();

    public HashMap A03(String... strArr) {
        HashMap mapA0w = AnonymousClass001.A0w();
        int length = strArr.length;
        if (length % 2 != 1) {
            for (int i = 0; i < length; i += 2) {
                String str = strArr[i];
                if (str == null) {
                    str = "";
                }
                String str2 = strArr[i + 1];
                if (str2 == null) {
                    str2 = "";
                }
                mapA0w.put(str, str2);
            }
        }
        return mapA0w;
    }

    public abstract LGL A04();

    public void A05(Integer num, String str, String str2, Map map) {
        A01(EnumC46662MKo.A01, C0RG.A00, str, str2, null, LGR.A00(num), null, map, this);
        if (A04() != null) {
            A04().A01(map);
        }
    }

    public void A06(Integer num, String str, String str2, Map map) {
        A01(EnumC46662MKo.A02, C0RG.A00, str, str2, null, LGR.A00(num), null, map, this);
        if (A04() != null) {
            A04().A01(map);
        }
    }

    public void A07(String str, String str2, Map map) {
        String str3;
        String str4 = str2;
        EnumC46662MKo enumC46662MKo = EnumC46662MKo.A03;
        Integer num = C0RG.A00;
        A01(enumC46662MKo, num, str, str4, null, null, null, map, this);
        if (A04() != null) {
            LGL lglA04 = A04();
            String strA0c = AnonymousClass001.A0c("instance_key", map);
            int i = strA0c != null ? Integer.parseInt(strA0c) : -1;
            QuickPerformanceLogger quickPerformanceLogger = lglA04.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerStart(857814189, i);
                quickPerformanceLogger.markerAnnotate(857814189, i, "platform", "Android");
                quickPerformanceLogger.markerAnnotate(857814189, i, "app_id", 350685531728L);
                quickPerformanceLogger.markerAnnotate(857814189, i, "app_source", str);
                quickPerformanceLogger.markerAnnotate(857814189, i, "item_type", num.intValue() != 0 ? "DEVICE_ITEM" : "ACCOUNT_ITEM");
                if (str2 == null) {
                    str4 = "";
                }
                quickPerformanceLogger.markerAnnotate(857814189, i, "credential_source", str4);
                quickPerformanceLogger.markerAnnotate(857814189, i, "logging_version", "3.0");
            }
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Integer[] numArrA00 = C0RG.A00(4);
                int length = numArrA00.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        switch (numArrA00[i2].intValue()) {
                            case 1:
                                str3 = "CALLER_NAME";
                                break;
                            case 2:
                                str3 = "FAILURE_REASON";
                                break;
                            case 3:
                                str3 = "TARGET_APP_FETCH_RESULT";
                                break;
                            default:
                                str3 = "RESOLVER_NAME";
                                break;
                        }
                        if (C24750yX.A04(str3).equals(entryA13.getKey())) {
                            CharSequence charSequence = (CharSequence) entryA13.getValue();
                            if (charSequence != null && charSequence.length() != 0 && quickPerformanceLogger != null) {
                                quickPerformanceLogger.markerAnnotate(857814189, i, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                            }
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public void A08(String str, String str2, Map map) {
        A01(EnumC46662MKo.A04, C0RG.A00, str, str2, null, null, null, map, this);
        if (A04() != null) {
            LGL lglA04 = A04();
            String strA0c = AnonymousClass001.A0c("instance_key", map);
            int i = strA0c != null ? Integer.parseInt(strA0c) : -1;
            QuickPerformanceLogger quickPerformanceLogger = lglA04.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerEnd(857814189, i, (short) 2);
            }
        }
    }
}
