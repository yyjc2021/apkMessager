package p000X;

/* loaded from: classes9.dex */
public final class NKb {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final EnumC46665MKr A00(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return EnumC46665MKr.A0C;
        }
        if (iIntValue == 2) {
            return EnumC46665MKr.A0E;
        }
        if (iIntValue == 0) {
            return EnumC46665MKr.A0D;
        }
        if (iIntValue != 3) {
            throw C18N.A16();
        }
        return EnumC46665MKr.A0B;
    }

    public static final void A01(NKb nKb, Boolean bool, Integer num) {
        String str;
        EnumC46652MKe enumC46652MKe;
        C56332fO c56332fOA01 = C56332fO.A01(C273418w.A03(nKb.A00));
        if (C0JZ.A00(c56332fOA01)) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                str = "msgr_thread_header_subtitle_app_link_impression";
            } else if (iIntValue == 2) {
                str = "msgr_thread_info_subtitle_app_link_impression";
            } else if (iIntValue == 0) {
                str = "msgr_thread_info_c50_settings_impression";
            } else {
                if (iIntValue != 3) {
                    throw C18N.A16();
                }
                str = "msgr_contextual_imagine_mustache_upsell_impression";
            }
            int iA03 = AbstractC44813L6s.A03(c56332fOA01, bool, num, str);
            if (iA03 == 1) {
                enumC46652MKe = EnumC46652MKe.META_AI_CHAT;
            } else if (iA03 == 2 || iA03 == 0) {
                enumC46652MKe = EnumC46652MKe.THREAD_INFO;
            } else {
                if (iA03 != 3) {
                    throw C18N.A16();
                }
                enumC46652MKe = EnumC46652MKe.MUSTACHE_UPSELL;
            }
            c56332fOA01.A08(enumC46652MKe, "interaction_source");
            c56332fOA01.A08(A00(num), "surface");
            c56332fOA01.Beo();
        }
    }
}
