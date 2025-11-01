package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.IlR */
/* loaded from: classes8.dex */
public final class C39293IlR extends KIL {
    public String A00;
    public Set A01;

    public C39293IlR() {
        super(null, false, true);
        this.A01 = ECG.A18(new String[]{"zero_rating_state_changed_received", "on_screen_load"});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.KIL, p000X.InterfaceC44580Kz0
    public void ARE(String str) {
        super.ARE("banner_flow_end");
    }
}
