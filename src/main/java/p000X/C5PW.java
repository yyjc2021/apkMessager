package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5PW, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5PW {
    public static C2R7 A00(String str, String str2, String str3, String str4, Map map) {
        C2R7 c2r7 = new C2R7(str.toLowerCase());
        c2r7.A0E("status", str2.toLowerCase());
        if (str3 != null) {
            c2r7.A0E(C18M.A00(33), str3);
        }
        if (str4 != null) {
            c2r7.A0E("pigeon_reserved_keyword_obj_id", str4);
        }
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2r7.A0E(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        return c2r7;
    }
}
