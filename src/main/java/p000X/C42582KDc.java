package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.KDc */
/* loaded from: classes8.dex */
public final class C42582KDc implements InterfaceC44303KuO {
    public final /* synthetic */ C42041JuR A00;

    public C42582KDc(C42041JuR c42041JuR) {
        this.A00 = c42041JuR;
    }

    @Override // p000X.InterfaceC44303KuO
    public void CcJ(Object obj) {
        C41718JmO c41718JmO = this.A00.A0i;
        if (c41718JmO.A03 != C0RG.A0C && (obj instanceof EnumC39832Ivd) && obj == EnumC39832Ivd.A02) {
            int i = c41718JmO.A00 + 1;
            c41718JmO.A00 = i;
            Preconditions.checkState(i <= c41718JmO.A01);
            C41718JmO.A00(c41718JmO);
        }
    }
}
