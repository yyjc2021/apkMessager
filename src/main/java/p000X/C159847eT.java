package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.7eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159847eT implements InterfaceC50570OZf, C0LR {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public O1K A03;

    @Override // p000X.InterfaceC50570OZf
    public void Beu(String str, Map map) {
        C24750yX.A0G(str, 0);
        if (map != null) {
            HashMap map2 = new HashMap(map);
            Object obj = map.get("logger_data");
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC47316Mg4.A00((Throwable) map.get("throwable"), map2);
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                boolean z = entryA13.getValue() instanceof Integer;
                String strA0j = AnonymousClass001.A0j(entryA13);
                Object value = entryA13.getValue();
                if (z) {
                    c2l6A0v.A0j((Integer) value, strA0j);
                } else {
                    c2l6A0v.A0r(strA0j, AbstractC93754aD.A0s(value));
                }
            }
            String strA03 = C24750yX.A03(c2l6A0v);
            if (!TextUtils.isEmpty(strA03)) {
                map2.put(AbstractC44809L6o.A00(517), strA03);
            }
            map2.put("logger_data", obj);
            this.A03.Beu(str, Collections.unmodifiableMap(map2));
        }
    }

    @Override // p000X.C0LR
    public Context getContext() {
        return this.A00;
    }
}
