package p000X;

/* renamed from: X.Dc8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28518Dc8 implements C4LW {

    /* renamed from: $t */
    public final int f1385$t;
    public final long A00;
    public final Object A01;

    public C28518Dc8(Object obj, long j, int i) {
        this.f1385$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f1385$t == 0) {
            C24750yX.A0G(th, 0);
            ((C27859DAp) this.A01).A0K = false;
        } else {
            C24750yX.A0G(th, 0);
            AbstractC93744aC.A0O(((C6R) this.A01).A05).flowEndFail(this.A00, "Failed to update IP address protection setting", null);
            C18960nH.A0H("protect_ip_address_setting_fragment", "Failed to update IP address protection setting", th);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.f1385$t != 0) {
            AbstractC93744aC.A0O(((C6R) this.A01).A05).flowEndSuccess(this.A00);
            return;
        }
        BR2 br2 = (BR2) obj;
        C24750yX.A0G(br2, 0);
        C27859DAp c27859DAp = (C27859DAp) this.A01;
        c27859DAp.A0K = br2.A01;
        c27859DAp.A0I = String.valueOf(br2.A00);
        C27859DAp.A03(c27859DAp, this.A00);
    }
}
