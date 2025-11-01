package p000X;

import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Npv */
/* loaded from: classes9.dex */
public final class C49522Npv implements C4ZB {
    public final /* synthetic */ LZ5 A00;

    public C49522Npv(LZ5 lz5) {
        this.A00 = lz5;
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        return ImmutableList.m411of((Object) new C43S(TriState.UNSET, this.A00.A02, null, null, "contacts_upload_settings"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        LZ5 lz5 = this.A00;
        C48403N2z c48403N2z = lz5.A01;
        boolean zA02 = c48403N2z.A02();
        C46748MOc c46748MOc = (C46748MOc) map.get("contacts_upload_settings");
        if (c46748MOc != null) {
            boolean z = c46748MOc.A00;
            if (!zA02 || z) {
                return;
            }
            c48403N2z.A01(false);
            lz5.A00.A00();
        }
    }
}
