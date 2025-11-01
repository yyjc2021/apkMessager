package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class QOV {
    public String A00;
    public final int A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final transient String A07;

    public QOV(Integer num, String str, String str2, String str3, String str4, String str5, int i) {
        C24750yX.A0G(str2, 4);
        this.A06 = str;
        this.A01 = i;
        this.A02 = num;
        this.A05 = str2;
        this.A04 = str3;
        this.A00 = str5;
        this.A03 = str4 != null ? AbstractC53231Q8e.A00(str4) : null;
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            throw C18N.A0k();
        }
        this.A07 = AbstractC53197Q6o.A00(i);
    }

    public HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, this.A06);
        String str = this.A07;
        if (str != null) {
            mapA0w.put("media_type", str);
        }
        mapA0w.put("source_type", this.A04);
        mapA0w.put("is_native_resizing", this.A05);
        String strA00 = AbstractC53191Q6i.A00(this.A02);
        if (!C24750yX.areEqual(strA00, AbstractC53191Q6i.A00(C0RG.A00))) {
            mapA0w.put("upload_method", strA00);
        }
        String str2 = this.A03;
        if (str2 != null) {
            mapA0w.put("asset_id", str2);
        }
        return mapA0w;
    }
}
