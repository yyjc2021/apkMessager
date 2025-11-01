package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.util.TriState;

/* renamed from: X.H6y */
/* loaded from: classes7.dex */
public final class C35908H6y implements InterfaceC44360KvO {
    public final C02P A00;
    public final C34159G9w A01;

    public C35908H6y() {
        C02P c02p = (C02P) AbstractC93734aB.A11();
        C34159G9w c34159G9w = (C34159G9w) C272118f.A01(101335);
        this.A00 = c02p;
        this.A01 = c34159G9w;
    }

    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        C02P c02p;
        Uri data = intent.getData();
        return (data == null || C0CU.A06(data) || !(((c02p = this.A00) == C02P.A0D || c02p == C02P.A0Q) && this.A01.A00(data))) ? TriState.UNSET : TriState.YES;
    }
}
