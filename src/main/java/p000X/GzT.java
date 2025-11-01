package p000X;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class GzT implements InterfaceC09450Kv {
    public final C0M4 A00 = C271818c.A00(100709);

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(909174062);
        String stringExtra = intent.getStringExtra("shortcut_receiver_page_id");
        if (stringExtra == null) {
            i = 1218626691;
        } else {
            G3I g3i = (G3I) this.A00.get();
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(g3i.A03), "messenger_business_biim_shortcut_created");
            if (c62112rgA0A.isSampled()) {
                String str = g3i.A00;
                if (str == null) {
                    str = "";
                }
                AbstractC93734aB.A1M(c62112rgA0A, str);
                AbstractC165617oR.A12(c62112rgA0A, stringExtra);
            }
            i = 928959553;
        }
        C0D8.A01(i, iA00);
    }
}
