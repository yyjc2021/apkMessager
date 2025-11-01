package p000X;

import java.io.StringWriter;
import java.util.ArrayList;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;

/* renamed from: X.N6m */
/* loaded from: classes9.dex */
public abstract class AbstractC48472N6m {
    public static String A00(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        StringWriter stringWriter = new StringWriter();
        C4MK c4mkA04 = AbstractC47544MkA.A00.A04(stringWriter);
        c4mkA04.A0m();
        if (fxCalAccountLinkageInfoForSwitcher.A01 != null) {
            c4mkA04.A16("accounts");
            c4mkA04.A0l();
            for (FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo : fxCalAccountLinkageInfoForSwitcher.A01) {
                if (fxCalAccountWithSwitcherInfo != null) {
                    c4mkA04.A0m();
                    String str = fxCalAccountWithSwitcherInfo.A05;
                    if (str != null) {
                        c4mkA04.A16("account_type");
                        c4mkA04.A1A(str);
                    }
                    String str2 = fxCalAccountWithSwitcherInfo.A07;
                    if (str2 != null) {
                        c4mkA04.A16("account_name");
                        c4mkA04.A1A(str2);
                    }
                    String str3 = fxCalAccountWithSwitcherInfo.A09;
                    if (str3 != null) {
                        c4mkA04.A16("profile_picture_url");
                        c4mkA04.A1A(str3);
                    }
                    String str4 = fxCalAccountWithSwitcherInfo.A0D;
                    if (str4 != null) {
                        c4mkA04.A16("username");
                        c4mkA04.A1A(str4);
                    }
                    String str5 = fxCalAccountWithSwitcherInfo.A08;
                    if (str5 != null) {
                        c4mkA04.A16("obfuscated_id");
                        c4mkA04.A1A(str5);
                    }
                    int i = fxCalAccountWithSwitcherInfo.A00;
                    c4mkA04.A16("badge_count");
                    c4mkA04.A0q(i);
                    int i2 = fxCalAccountWithSwitcherInfo.A04;
                    c4mkA04.A16("unfiltered_badge_count");
                    c4mkA04.A0q(i2);
                    int i3 = fxCalAccountWithSwitcherInfo.A02;
                    c4mkA04.A16("ig_l28");
                    c4mkA04.A0q(i3);
                    String str6 = fxCalAccountWithSwitcherInfo.A0C;
                    if (str6 != null) {
                        c4mkA04.A16("unpacked_notifications");
                        c4mkA04.A1A(str6);
                    }
                    boolean z = fxCalAccountWithSwitcherInfo.A0F;
                    c4mkA04.A16("has_threads_account");
                    c4mkA04.A1D(z);
                    String str7 = fxCalAccountWithSwitcherInfo.A0A;
                    if (str7 != null) {
                        c4mkA04.A16("threads_profile_picture_url");
                        c4mkA04.A1A(str7);
                    }
                    int i4 = fxCalAccountWithSwitcherInfo.A03;
                    c4mkA04.A16("threads_badge_count");
                    c4mkA04.A0q(i4);
                    if (fxCalAccountWithSwitcherInfo.A0E != null) {
                        c4mkA04.A16("switcher_category_notif_data");
                        SwitcherCategorizedNotifMap switcherCategorizedNotifMap = fxCalAccountWithSwitcherInfo.A0E;
                        c4mkA04.A0m();
                        int i5 = switcherCategorizedNotifMap.A01;
                        c4mkA04.A16("chats");
                        c4mkA04.A0q(i5);
                        int i6 = switcherCategorizedNotifMap.A05;
                        c4mkA04.A16("friend_updates");
                        c4mkA04.A0q(i6);
                        int i7 = switcherCategorizedNotifMap.A06;
                        c4mkA04.A16("group_updates");
                        c4mkA04.A0q(i7);
                        int i8 = switcherCategorizedNotifMap.A08;
                        c4mkA04.A16("reactions");
                        c4mkA04.A0q(i8);
                        int i9 = switcherCategorizedNotifMap.A04;
                        c4mkA04.A16("friend_requests");
                        c4mkA04.A0q(i9);
                        int i10 = switcherCategorizedNotifMap.A02;
                        c4mkA04.A16("comments");
                        c4mkA04.A0q(i10);
                        int i11 = switcherCategorizedNotifMap.A03;
                        c4mkA04.A16("follows");
                        c4mkA04.A0q(i11);
                        int i12 = switcherCategorizedNotifMap.A07;
                        c4mkA04.A16("likes");
                        c4mkA04.A0q(i12);
                        ECK.A1W(c4mkA04, "birthday_reminders", switcherCategorizedNotifMap.A00);
                    }
                    String str8 = fxCalAccountWithSwitcherInfo.A0B;
                    if (str8 != null) {
                        c4mkA04.A16("threads_user_igid");
                        c4mkA04.A1A(str8);
                    }
                    boolean z2 = fxCalAccountWithSwitcherInfo.A0G;
                    c4mkA04.A16("is_excluded_from_shared_filtering");
                    c4mkA04.A1D(z2);
                    boolean z3 = fxCalAccountWithSwitcherInfo.A0H;
                    c4mkA04.A16("is_ig_ai_profile");
                    c4mkA04.A1D(z3);
                    String str9 = fxCalAccountWithSwitcherInfo.A06;
                    if (str9 != null) {
                        c4mkA04.A16("current_account_status");
                        c4mkA04.A1A(str9);
                    }
                    ECK.A1W(c4mkA04, "ig_days_since_last_active", fxCalAccountWithSwitcherInfo.A01);
                }
            }
            c4mkA04.A0i();
        }
        long j = fxCalAccountLinkageInfoForSwitcher.A00;
        c4mkA04.A16("last_update_time_ms");
        c4mkA04.A0u(j);
        C2WR c2wr = fxCalAccountLinkageInfoForSwitcher.A02;
        if (c2wr != null) {
            C2WR c2wr2 = C2WR.A03;
            String strName = c2wr.name();
            c4mkA04.A16("data_source");
            c4mkA04.A1A(strName);
        }
        c4mkA04.A0j();
        c4mkA04.close();
        return stringWriter.toString();
    }

    public static FxCalAccountLinkageInfoForSwitcher A01(String str) {
        ArrayList arrayListA0t;
        AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str);
        try {
            FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher = new FxCalAccountLinkageInfoForSwitcher();
            EnumC39391nP enumC39391nPA19 = abstractC78133k5A00.A19();
            EnumC39391nP enumC39391nP = EnumC39391nP.A06;
            if (enumC39391nPA19 != enumC39391nP) {
                abstractC78133k5A00.A2B();
                return null;
            }
            while (true) {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5A00.A22();
                EnumC39391nP enumC39391nP2 = EnumC39391nP.A02;
                if (enumC39391nPA22 == enumC39391nP2) {
                    return fxCalAccountLinkageInfoForSwitcher;
                }
                String strA0q = AbstractC44810L6p.A0q(abstractC78133k5A00);
                if ("accounts".equals(strA0q)) {
                    if (abstractC78133k5A00.A19() == EnumC39391nP.A05) {
                        arrayListA0t = AnonymousClass001.A0t();
                        while (abstractC78133k5A00.A22() != EnumC39391nP.A01) {
                            try {
                                FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo = new FxCalAccountWithSwitcherInfo();
                                if (abstractC78133k5A00.A19() != enumC39391nP) {
                                    abstractC78133k5A00.A2B();
                                } else {
                                    while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                        String strA0q2 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                        if ("account_type".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A05 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                        } else if ("account_name".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A07 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("profile_picture_url".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A09 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("username".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0D = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("obfuscated_id".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A08 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("badge_count".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A00 = abstractC78133k5A00.A1y();
                                        } else if ("unfiltered_badge_count".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A04 = abstractC78133k5A00.A1y();
                                        } else if ("ig_l28".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A02 = abstractC78133k5A00.A1y();
                                        } else if ("unpacked_notifications".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0C = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("has_threads_account".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0F = abstractC78133k5A00.A1S();
                                        } else if ("threads_profile_picture_url".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0A = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("threads_badge_count".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A03 = abstractC78133k5A00.A1y();
                                        } else if ("switcher_category_notif_data".equals(strA0q2)) {
                                            try {
                                                SwitcherCategorizedNotifMap switcherCategorizedNotifMap = new SwitcherCategorizedNotifMap();
                                                if (abstractC78133k5A00.A19() != enumC39391nP) {
                                                    abstractC78133k5A00.A2B();
                                                    switcherCategorizedNotifMap = null;
                                                } else {
                                                    while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                                        String strA0q3 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                                        if ("chats".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A01 = abstractC78133k5A00.A1y();
                                                        } else if ("friend_updates".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A05 = abstractC78133k5A00.A1y();
                                                        } else if ("group_updates".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A06 = abstractC78133k5A00.A1y();
                                                        } else if ("reactions".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A08 = abstractC78133k5A00.A1y();
                                                        } else if ("friend_requests".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A04 = abstractC78133k5A00.A1y();
                                                        } else if ("comments".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A02 = abstractC78133k5A00.A1y();
                                                        } else if ("follows".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A03 = abstractC78133k5A00.A1y();
                                                        } else if ("likes".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A07 = abstractC78133k5A00.A1y();
                                                        } else if ("birthday_reminders".equals(strA0q3)) {
                                                            switcherCategorizedNotifMap.A00 = abstractC78133k5A00.A1y();
                                                        }
                                                        abstractC78133k5A00.A2B();
                                                    }
                                                }
                                                C24750yX.A0G(switcherCategorizedNotifMap, 0);
                                                fxCalAccountWithSwitcherInfo.A0E = switcherCategorizedNotifMap;
                                            } catch (Exception e) {
                                                throw AbstractC871143l.A01(e);
                                            }
                                        } else if ("threads_user_igid".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0B = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("is_excluded_from_shared_filtering".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0G = abstractC78133k5A00.A1S();
                                        } else if ("is_ig_ai_profile".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A0H = abstractC78133k5A00.A1S();
                                        } else if ("current_account_status".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A06 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("ig_days_since_last_active".equals(strA0q2)) {
                                            fxCalAccountWithSwitcherInfo.A01 = abstractC78133k5A00.A1y();
                                        }
                                        abstractC78133k5A00.A2B();
                                    }
                                    arrayListA0t.add(fxCalAccountWithSwitcherInfo);
                                }
                            } catch (Exception e2) {
                                throw AbstractC871143l.A01(e2);
                            }
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    C24750yX.A0G(arrayListA0t, 0);
                    fxCalAccountLinkageInfoForSwitcher.A01 = arrayListA0t;
                } else if ("last_update_time_ms".equals(strA0q)) {
                    fxCalAccountLinkageInfoForSwitcher.A00 = abstractC78133k5A00.A16();
                } else if ("data_source".equals(strA0q)) {
                    String strA02 = AbstractC871143l.A02(abstractC78133k5A00);
                    if (strA02 == null) {
                        strA02 = "UNSET";
                    }
                    C2WR c2wrValueOf = C2WR.valueOf(strA02);
                    C24750yX.A0G(c2wrValueOf, 0);
                    fxCalAccountLinkageInfoForSwitcher.A02 = c2wrValueOf;
                }
                abstractC78133k5A00.A2B();
            }
        } catch (Exception e3) {
            throw AbstractC871143l.A01(e3);
        }
    }
}
