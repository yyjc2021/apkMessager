package p000X;

import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.6RE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RE implements C68G {
    public static final C6RE A00 = new C6RE();
    public static final InterfaceC21907AcR A01 = C6RF.A00;

    public static final List A00(String str) {
        if (str == null || str.length() == 0) {
            return C17700kr.A00;
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            return !jSONObjectA18.has("tiers") ? C17700kr.A00 : (List) C5I4.A03.A00(jSONObjectA18.get("tiers").toString(), new C2WP(C5IV.A01));
        } catch (Exception e) {
            C18960nH.A0H("OpenActionContentTiersXmaMetadataAdder", "Failed to parse tiers from blob", e);
            return C17700kr.A00;
        }
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
                Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 43);
                Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 53);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (nullableInteger != null) {
                    linkedHashMapA10.put(nullableInteger, A00(ecs.mResultSet.getString(0, 52)));
                }
                if (nullableInteger2 != null) {
                    linkedHashMapA10.put(nullableInteger2, A00(ecs.mResultSet.getString(0, 62)));
                }
                if (!linkedHashMapA10.isEmpty()) {
                    return new C9IU(9, linkedHashMapA10);
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
