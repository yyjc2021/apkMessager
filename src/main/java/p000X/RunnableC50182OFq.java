package p000X;

import androidx.fragment.app.FragmentActivity;

/* renamed from: X.OFq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50182OFq implements Runnable {
    public static final String __redex_internal_original_name = "CDSBloksBottomSheetController$openBottomSheet$2";
    public final /* synthetic */ C09Z A00;
    public final /* synthetic */ FragmentActivity A01;
    public final /* synthetic */ OZN A02;
    public final /* synthetic */ HYD A03;
    public final /* synthetic */ OSV A04;
    public final /* synthetic */ LE7 A05;
    public final /* synthetic */ String A06;

    public RunnableC50182OFq(C09Z c09z, FragmentActivity fragmentActivity, OZN ozn, HYD hyd, OSV osv, LE7 le7, String str) {
        this.A00 = c09z;
        this.A01 = fragmentActivity;
        this.A06 = str;
        this.A02 = ozn;
        this.A04 = osv;
        this.A03 = hyd;
        this.A05 = le7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50494OVh interfaceC50494OVh = (InterfaceC50494OVh) this.A00;
        C44938LDg c44938LDgA00 = NP3.A00(interfaceC50494OVh.AcL());
        FragmentActivity fragmentActivity = this.A01;
        String str = this.A06;
        interfaceC50494OVh.AcL().A01(NP3.A01(fragmentActivity, this.A02, c44938LDgA00, this.A03, this.A04, str), AbstractC44942LDm.A00(this.A05));
    }
}
