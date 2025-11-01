package p000X;

import android.os.Bundle;

/* renamed from: X.Cef, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26506Cef {
    public static final C23323B3s A00(CJ5 cj5, CJZ cjz, String str) {
        C24750yX.A0G(str, 3);
        C23323B3s c23323B3s = new C23323B3s();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("search_text", null);
        bundleA0G.putString("session_id", null);
        bundleA0G.putSerializable("entry_point", cj5);
        bundleA0G.putSerializable("invite_link", str);
        bundleA0G.putSerializable("invite_link_entry_point", cjz);
        c23323B3s.setArguments(bundleA0G);
        return c23323B3s;
    }
}
