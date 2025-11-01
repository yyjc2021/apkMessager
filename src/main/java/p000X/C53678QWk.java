package p000X;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.QWk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53678QWk {
    public final InterfaceC56076RvQ A00;
    public final Map A01;
    public final Map A02;

    public C53678QWk(InterfaceC56076RvQ interfaceC56076RvQ, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A02 = mapA0w;
        if (map != null) {
            mapA0w.putAll(map);
        }
        this.A00 = interfaceC56076RvQ;
        this.A01 = AnonymousClass001.A0w();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C53769Qah c53769Qah, C53678QWk c53678QWk, Exception exc, String str, JSONObject jSONObject, long j) {
        String strValueOf;
        String str2;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(c53678QWk.A02);
        mapA0w.put("segment_type", AbstractC76803hP.A0I(c53769Qah.A04.name()));
        mapA0w.put("segment_id", String.valueOf(c53769Qah.A00));
        long j2 = c53769Qah.A02;
        if (j2 == -1) {
            long j3 = c53769Qah.A01;
            if (j3 != -1) {
                strValueOf = String.valueOf(j3);
                str2 = "estimated_chunk_size";
            }
            if (jSONObject != null) {
                AbstractC93744aC.A1M(jSONObject, "debug", mapA0w);
            }
            Q8G.A00(c53678QWk.A00, exc, str, mapA0w, j);
        }
        strValueOf = String.valueOf(j2);
        str2 = "chunk_size";
        mapA0w.put(str2, strValueOf);
        if (jSONObject != null) {
        }
        Q8G.A00(c53678QWk.A00, exc, str, mapA0w, j);
    }
}
