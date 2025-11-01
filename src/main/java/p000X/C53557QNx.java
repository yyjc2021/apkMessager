package p000X;

import java.util.HashMap;

/* renamed from: X.QNx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53557QNx {
    public int A00;
    public int A01;
    public int A02;
    public String A03;

    public static void A00(String str, HashMap map, int i, int i2) {
        if (str.length() > 0) {
            map.put("target_type", str);
        }
        map.put("batch_size", String.valueOf(i2));
        map.put("media_attachment_count", String.valueOf(1));
        map.put("xy_tag_count", String.valueOf(0));
        map.put("auto_retry_count", String.valueOf(i));
    }

    public final void A01(HashMap map) {
        String str = this.A03;
        if (str.length() > 0) {
            map.put("target_type", str);
        }
        map.put("batch_size", String.valueOf(this.A01));
        map.put("media_attachment_count", String.valueOf(this.A02));
        map.put("xy_tag_count", String.valueOf(0));
        map.put("auto_retry_count", String.valueOf(this.A00));
    }
}
