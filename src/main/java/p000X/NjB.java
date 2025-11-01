package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class NjB implements CallerContextable {
    public static final String __redex_internal_original_name = "QuicksilverShortcutHelper";
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public NH0 A06;
    public boolean A07;

    private final boolean A00() {
        C46852MSw c46852MSw = this.A06.A06;
        String str = c46852MSw != null ? c46852MSw.A02 : null;
        if (str == null) {
            return false;
        }
        C273418w.A0G(this.A02);
        C1BN.A09();
        String strA0k = C18O.A0k(C1CO.A08(), 36874038041706784L);
        if (strA0k.length() <= 0) {
            strA0k = "facebook%7Emain_games_tab%7Erecently_played,facebook%7Ebookmark%7Erecently_played,facebook%7Earcade%7Erecently_played,facebook%7Emain_games_tab%7Erecently_played_see_all,facebook%7Ebookmark%7Erecently_played_see_all messenger~chat_thread~composer,messenger~chat_thread~custom_invite,messenger~chat_thread~custom_update_dxma,messenger~bot_thread~bot_menu,messenger~bot_thread~media_attachment,messenger~chat_thread~custom_invite_share,messenger~bot_thread~unified_a2u_bot_message,messenger~chat_thread~custom_update,messenger~bot_thread~bot_message,messenger~chat_thread~custom_update_coplay,\n";
        }
        return AbstractC18130li.A0V(strA0k, str, false);
    }

    public final void A01() {
        String str;
        NH0 nh0 = this.A06;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 == null) {
            str = "GameInformation is null";
        } else {
            String str2 = c48215Mw4.A0g;
            String str3 = c48215Mw4.A0i;
            if (str2 != null && str3 != null) {
                try {
                    String strDecode = URLDecoder.decode(str3, "UTF-8");
                    C273418w.A0G(this.A02);
                    if (NPR.A03()) {
                        return;
                    }
                    QuicksilverIntentExtras quicksilverIntentExtras = nh0.A0A;
                    ((NjA) C273418w.A0D(this.A05)).A00(this.A00, new NzN(), c48215Mw4.A0f, str2, strDecode, quicksilverIntentExtras != null ? quicksilverIntentExtras.A00 : -1);
                    return;
                } catch (UnsupportedEncodingException e) {
                    C18960nH.A0S(__redex_internal_original_name, e, "Icon URL encoding unsupported");
                    return;
                }
            }
            str = "Either shortcut name is null or icon url";
        }
        C18960nH.A0G(__redex_internal_original_name, str);
    }

    public final boolean A02() {
        NP2 np2;
        String str;
        C48215Mw4 c48215Mw4 = this.A06.A09;
        String str2 = c48215Mw4 != null ? c48215Mw4.A0f : null;
        if (str2 != null) {
            C273418w.A0G(this.A02);
            if (!NPR.A03() && !A00()) {
                if (this.A07) {
                    np2 = (NP2) C273418w.A0D(this.A03);
                    str = "shortcut_check_failed_already_requested";
                } else {
                    if (!C273418w.A0B(this.A04).Ac7(C18O.A0K(AbstractC47627MlW.A05, str2), false)) {
                        int i = c48215Mw4.A05;
                        Context context = this.A00;
                        Object systemService = context.getSystemService((Class<Object>) ShortcutManager.class);
                        C24750yX.A0C(systemService);
                        C273418w.A0G(this.A05);
                        CallerContext callerContext = NjA.A04;
                        Intent intentA03 = AbstractC76803hP.A03();
                        intentA03.setClassName(context, "com.facebook.quicksilver.shortcut.QuicksilverShortcutExternalActivity");
                        intentA03.setAction("android.intent.action.VIEW");
                        intentA03.putExtra("app_id", str2);
                        intentA03.putExtra("game_type", i);
                        intentA03.addFlags(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                        CallerContext callerContext2 = C121695oB.A06;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(intentA03.getComponent());
                        sbA0k.append(intentA03.getDataString());
                        sbA0k.append(intentA03.getExtras());
                        if (!C121695oB.A01((ShortcutManager) systemService, AnonymousClass001.A0e(intentA03.getAction(), sbA0k))) {
                            NP2 np22 = (NP2) C273418w.A0D(this.A03);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("shortcut_check_result", "shortcut_check_passed");
                            np22.A0C(EnumC46668MKu.A0x, mapA0w);
                            return true;
                        }
                    }
                    np2 = (NP2) C273418w.A0D(this.A03);
                    str = "shortcut_check_failed_already_created";
                }
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("shortcut_check_result", str);
                np2.A0C(EnumC46668MKu.A0x, mapA0w2);
            }
        }
        return false;
    }

    public final boolean A03() {
        C48215Mw4 c48215Mw4 = this.A06.A09;
        if ((c48215Mw4 != null ? c48215Mw4.A0f : null) == null) {
            return false;
        }
        C273418w.A0G(this.A02);
        return (NPR.A03() || A00() || !c48215Mw4.A12 || this.A07) ? false : true;
    }
}
