package p000X;

import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1Zt */
/* loaded from: classes2.dex */
public final class C32401Zt extends C47D {
    public final C056302e A00;
    public final C32421Zv A01;
    public final C32411Zu A02;

    public C32401Zt() {
        C32411Zu c32411Zu = (C32411Zu) C272118f.A01(67163);
        C056302e c056302e = (C056302e) C272118f.A01(66309);
        C24750yX.A0G(c32411Zu, 1);
        C24750yX.A0G(c056302e, 2);
        this.A02 = c32411Zu;
        this.A00 = c056302e;
        this.A01 = new C32421Zv(c32411Zu.A00);
    }

    @Override // p000X.C47D
    public Map A05() {
        String str;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        int[] iArr = {1052862948, 768001389, 185768382, 1728883873, 444910677, 163540940, 320477103, 777765580, 1093349884, 1441932234, 1836017460, 372429001, 1706177295};
        int i = 0;
        do {
            int i2 = iArr[i];
            switch (i2) {
                case 163540940:
                    str = "android_messenger_adaptive_img_transcoder";
                    break;
                case 185768382:
                    str = "android_messenger_mc_fb_event_tooltip";
                    break;
                case 320477103:
                    str = "fb_in_app_purchases_cache";
                    break;
                case 372429001:
                    str = "android_messenger_prompts_tooltip";
                    break;
                case 444910677:
                    str = "android_facebook_music_sticker_preferences";
                    break;
                case 768001389:
                    str = "fb4a_cameraroll_inspiration_single_media";
                    break;
                case 777765580:
                    str = "android_active_forward_limit";
                    break;
                case 1052862948:
                    str = "android_safety_interventions";
                    break;
                case 1093349884:
                    str = "android_dark_theme_preferences";
                    break;
                case 1441932234:
                    str = "android_facebook_pay_with_x_mfa";
                    break;
                case 1706177295:
                    str = "dcp";
                    break;
                case 1728883873:
                    str = "android_messenger_in_app_updater";
                    break;
                case 1836017460:
                    str = "android_facebook_gemstone_access_token_store";
                    break;
                default:
                    str = null;
                    break;
            }
            C1S3 c1s3A00 = AbstractC32431Zw.A00(i2);
            if (c1s3A00 != null && str != null && c1s3A00.A02) {
                String strA01 = AbstractC32431Zw.A01(i2);
                C32421Zv c32421Zv = this.A01;
                C24750yX.A0F(strA01);
                boolean z = c1s3A00.A00;
                Iterator itA10 = AnonymousClass001.A10(c32421Zv.A00(strA01, z));
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    File file = (File) entryA13.getKey();
                    C32471a2 c32471a2 = (C32471a2) entryA13.getValue();
                    String str2 = c32471a2.A01;
                    String str3 = c32471a2.A00;
                    String name = file.getName();
                    if (!z && c1s3A00.A01) {
                        str3 = this.A02.A02().A00;
                    }
                    linkedHashMapA10.put(name, new C37591jn(new C32471a2(str2, str3), c1s3A00, str, System.currentTimeMillis()));
                }
            }
            i++;
        } while (i < 13);
        return linkedHashMapA10;
    }

    @Override // p000X.C47D
    public void A06(String str) {
        C24750yX.A0G(str, 0);
        C06F c06fA0E = C18O.A0E(this.A00, str);
        c06fA0E.A06();
        c06fA0E.A0D();
        Iterator itA0t = C18O.A0t(this.A01.A00(str, false));
        while (itA0t.hasNext()) {
            this.A02.A05((File) itA0t.next());
        }
    }
}
