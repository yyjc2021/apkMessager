package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.LOx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45106LOx extends AbstractC09640Lv {
    public static C45106LOx A00(String str, String str2) {
        C45106LOx c45106LOx = new C45106LOx();
        c45106LOx.A01(MKZ.PURCHASE, "flow_step");
        c45106LOx.A07(TraceFieldType.RequestID, str);
        c45106LOx.A07("product_id", str2);
        return c45106LOx;
    }
}
