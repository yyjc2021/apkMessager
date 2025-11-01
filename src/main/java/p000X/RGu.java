package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RGu implements InterfaceC163357kK {
    public FbUserSession A00;

    @Override // p000X.InterfaceC163357kK
    public void BjQ(Uri uri, C5M5 c5m5) {
        Long lA0g;
        if (uri != null) {
            String str = ((FbUserSessionImpl) this.A00).A02;
            if (C18N.A1X(C1CO.A03(), 72343209363580633L)) {
                List<String> pathSegments = uri.getPathSegments();
                C24750yX.A0F(pathSegments);
                if (pathSegments.isEmpty() || (lA0g = AbstractC18180ln.A0g((String) AbstractC93744aC.A0g(pathSegments, 0))) == null) {
                    return;
                }
                C9HM c9hm = new C9HM(str, lA0g.longValue());
                C189428w8 c189428w8 = C189428w8.A00;
                if (!c189428w8.A02(c9hm)) {
                    c5m5.A04("is_metadata_available", false);
                    return;
                }
                C51763P0z c51763P0zA00 = c189428w8.A00(c9hm);
                if (c51763P0zA00 != null) {
                    c5m5.A04("is_metadata_available", true);
                    c5m5.A04("is_tam_legacy_attachment", c51763P0zA00.A0E);
                    Integer num = c51763P0zA00.A00;
                    if (num != null) {
                        c5m5.A00("tam_attachment_type", num.intValue());
                    }
                    String str2 = c51763P0zA00.A06;
                    if (str2 != null) {
                        c5m5.A03("tam_mime_type", str2);
                    }
                    Long l = c51763P0zA00.A02;
                    if (l != null) {
                        c5m5.A01("tam_message_age_ms", l.longValue());
                    }
                    if (c51763P0zA00.A0B != null) {
                        c5m5.A04("has_tam_sticker_cdn_url", true);
                    }
                    if (c51763P0zA00.A08 != null) {
                        c5m5.A04("has_tam_receiver_fetch_cdn_url", true);
                    }
                    Long l2 = c51763P0zA00.A04;
                    if (l2 != null) {
                        c5m5.A01("tam_receiver_fetch_cdn_url_expiration_timestamp", l2.longValue());
                    }
                    if (c51763P0zA00.A0A != null) {
                        c5m5.A04("has_tam_receiver_fetch_lottie_cdn_url", true);
                    }
                    Long l3 = c51763P0zA00.A05;
                    if (l3 != null) {
                        c5m5.A01("tam_receiver_fetch_lottie_cdn_url_expiration_timestamp", l3.longValue());
                    }
                    String str3 = c51763P0zA00.A09;
                    if (str3 != null) {
                        c5m5.A03("tam_receiver_fetch_id", str3);
                    }
                    c5m5.A04("tam_device_backup_eligible", c51763P0zA00.A0D);
                    Map map = c51763P0zA00.A0C;
                    if (map != null) {
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            int iA0G = AbstractC50864Ofz.A0G(entryA13);
                            C51762P0y c51762P0y = (C51762P0y) entryA13.getValue();
                            String strValueOf = iA0G != 0 ? iA0G != 1 ? iA0G != 2 ? iA0G != 3 ? iA0G != 4 ? String.valueOf(iA0G) : "overlay" : "static_preview" : "header_attribution" : "full" : "preview";
                            c5m5.A04(AbstractC10760Rg.A0k("has_", strValueOf, "_media_key"), !AnonymousClass001.A1O(c51762P0y.A08.length));
                            c5m5.A01(AbstractC10760Rg.A0Z(strValueOf, "_media_key_timestamp"), c51762P0y.A03);
                            c5m5.A00(AbstractC10760Rg.A0Z(strValueOf, "_media_type"), c51762P0y.A00);
                            c5m5.A04(AbstractC10760Rg.A0k("has_", strValueOf, "_plain_text_hash"), !AnonymousClass001.A1O(c51762P0y.A09.length));
                            c5m5.A04(AbstractC10760Rg.A0k("has_", strValueOf, "_file_enc_sha256"), !AnonymousClass001.A1O(c51762P0y.A07.length));
                            c5m5.A04(AbstractC10760Rg.A0k("has_", strValueOf, "_direct_path"), C18O.A1T(c51762P0y.A04.length()));
                            if (c51762P0y.A0A != null) {
                                c5m5.A04(AbstractC10760Rg.A0k("has_", strValueOf, "_side_car"), !AnonymousClass001.A1O(r2.length));
                            }
                            String str4 = c51762P0y.A05;
                            if (str4 != null) {
                                c5m5.A04(AbstractC10760Rg.A0k("has_", strValueOf, "_object_id"), C18O.A1T(str4.length()));
                            }
                            String str5 = c51762P0y.A06;
                            if (str5 != null) {
                                c5m5.A03(AbstractC10760Rg.A0Z(strValueOf, "_scan_lengths"), str5);
                            }
                            int i = c51762P0y.A02;
                            if (i != -1) {
                                c5m5.A00(AbstractC10760Rg.A0Z(strValueOf, "_scan_range_length"), i);
                            }
                            int i2 = c51762P0y.A01;
                            if (i2 != -1) {
                                c5m5.A00(AbstractC10760Rg.A0Z(strValueOf, "_scan_number"), i2);
                            }
                        }
                    }
                }
            }
        }
    }
}
