package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.6A3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6A3 implements C68G {
    public static final C6A3 A00 = new C6A3();
    public static final C6A4 A01 = C6A4.A00;

    public static final Long A00(String str) throws JSONException {
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(str);
                if (jSONObjectA18.has("transcript_id")) {
                    Object obj = jSONObjectA18.get("transcript_id");
                    if (obj instanceof Integer) {
                        return Long.valueOf(AnonymousClass001.A01(obj));
                    }
                    C24750yX.A0K(obj, AbstractC44809L6o.A00(0));
                    return (Long) obj;
                }
            } catch (Exception e) {
                C18960nH.A0H("CallSummaryMessageMetadataAdder", "Failed to parse transcript id from blob", e);
                return null;
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r0 == null) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws JSONException {
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
                Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 43);
                Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 53);
                Long lA00 = nullableInteger != null ? A00(ecs.mResultSet.getString(0, 52)) : null;
                if (nullableInteger2 != null) {
                    if (lA00 == null) {
                        lA00 = A00(ecs.mResultSet.getString(0, 62));
                    }
                    return new C9IK(lA00.longValue(), 0);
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
