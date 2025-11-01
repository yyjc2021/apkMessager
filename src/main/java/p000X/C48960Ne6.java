package p000X;

import android.content.Context;
import com.facebook.orca.R;

/* renamed from: X.Ne6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48960Ne6 implements InterfaceC44628Kzm {
    public final /* synthetic */ AbstractC36523HXa A00;
    public final /* synthetic */ C46106LqV A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C48960Ne6(AbstractC36523HXa abstractC36523HXa, C46106LqV c46106LqV, C273418w c273418w, boolean z, boolean z2) {
        this.A00 = abstractC36523HXa;
        this.A04 = z;
        this.A03 = z2;
        this.A01 = c46106LqV;
        this.A02 = c273418w;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        AbstractC36523HXa abstractC36523HXa;
        C46106LqV c46106LqV;
        int i;
        C24750yX.A0G(context, 0);
        if (c118825ig == null || (abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02) == null) {
            abstractC36523HXa = this.A00;
        }
        C0X0 c0x0A00 = AbstractC47009Mac.A00(abstractC36523HXa);
        if (c0x0A00 != null) {
            if (this.A04 || !this.A03) {
                C273418w.A0G(this.A02);
                c46106LqV = this.A01;
                i = 100;
            } else {
                C273418w.A0G(this.A02);
                c46106LqV = this.A01;
                i = 70;
            }
            boolean zA1Z = AbstractC22357AkI.A1Z(c46106LqV);
            AbstractC93754aD.A13(context);
            C0A7 c0a7A0F = ECF.A0F(c0x0A00);
            c0a7A0F.A0F(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f01006d, R.anim._name_removed__res_0x7f01006e, R.anim._name_removed__res_0x7f010066);
            c0a7A0F.A0T(AbstractC47010Mad.A00(C44827L7j.A00(context, c46106LqV), i, zA1Z), "MSGBloksScreenFragment_default_screen_id", R.id._name_removed__res_0x7f0b0267);
            c0a7A0F.A0X("MSGBloksScreenFragment_default_screen_id");
            c0a7A0F.A06();
        }
    }
}
