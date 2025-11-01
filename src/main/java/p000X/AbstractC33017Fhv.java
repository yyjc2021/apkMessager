package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Fhv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33017Fhv {
    public static void A00(FNl fNl, EnumC32516FNs enumC32516FNs, C273418w c273418w, String str, String str2) {
        if (fNl == null || str == null) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c273418w), C18M.A00(1892));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC32516FNs, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(fNl, "category_tier");
            c62112rgA0A.A7f("query", str);
            if (str2 != null) {
                c62112rgA0A.A7f("action_type", str2);
            }
            c62112rgA0A.Beo();
        }
    }
}
