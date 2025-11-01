package p000X;

import com.facebook.common.network.FbNetworkManager;

/* renamed from: X.GIl */
/* loaded from: classes7.dex */
public final class C34329GIl {
    public final C273418w A03 = ECG.A0G();
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A02 = AbstractC165607oQ.A0P();
    public final C273418w A01 = C273518x.A00(65824);

    public static final C2R7 A00(C34329GIl c34329GIl, EnumC142866mB enumC142866mB, String str, long j) {
        C2R7 c2r7A0H = ECF.A0H("sticker_asset");
        c2r7A0H.A0E("event_type", "download");
        c2r7A0H.A0E("sticker_id", str);
        String str2 = enumC142866mB.dbName;
        String strA00 = AbstractC44809L6o.A00(98);
        c2r7A0H.A0E(strA00, str2);
        c2r7A0H.A0D("timestamp", C273418w.A00(c34329GIl.A00));
        c2r7A0H.A0D("download_time_ms", C273418w.A01(c34329GIl.A02) - j);
        c2r7A0H.A0G("appears_to_be_connected_on_wifi", ((FbNetworkManager) C273418w.A0D(c34329GIl.A01)).A0P());
        c2r7A0H.A0E(strA00, enumC142866mB.dbName);
        return c2r7A0H;
    }
}
