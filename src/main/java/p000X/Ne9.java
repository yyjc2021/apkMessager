package p000X;

import android.content.Context;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class Ne9 implements InterfaceC44628Kzm {
    public final /* synthetic */ AbstractC36523HXa A00;
    public final /* synthetic */ OT8 A01;
    public final /* synthetic */ C46106LqV A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    @NeverInline
    public Ne9(AbstractC36523HXa abstractC36523HXa, OT8 ot8, C46106LqV c46106LqV, C273418w c273418w, boolean z, boolean z2) {
        this.A00 = abstractC36523HXa;
        this.A05 = z;
        this.A04 = z2;
        this.A02 = c46106LqV;
        this.A01 = ot8;
        this.A03 = c273418w;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        AbstractC36523HXa abstractC36523HXa;
        C24750yX.A0G(context, 0);
        if (c118825ig == null || (abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02) == null) {
            abstractC36523HXa = this.A00;
        }
        C0X0 c0x0A00 = AbstractC47009Mac.A00(abstractC36523HXa);
        if (c0x0A00 != null) {
            boolean z = this.A05;
            boolean z2 = this.A04;
            C46106LqV c46106LqV = this.A02;
            OT8 ot8 = this.A01;
            C273418w c273418w = this.A03;
            if (z || !z2) {
                C44827L7j.A02(context, c0x0A00, null, (C44827L7j) C273418w.A0D(c273418w), c46106LqV, 100, 48);
            } else {
                ((C44827L7j) C273418w.A0D(c273418w)).A0A(context, c0x0A00, new MSGBloksBottomSheetBehavior(true, true, true), ot8, c46106LqV, 70, 70);
            }
        }
    }
}
