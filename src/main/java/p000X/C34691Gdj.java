package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gdj */
/* loaded from: classes7.dex */
public final class C34691Gdj implements C4G2 {

    /* renamed from: $t */
    public final int f1825$t;
    public final Object A00;

    public C34691Gdj(Object obj, int i) {
        this.f1825$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        switch (this.f1825$t) {
            case 0:
                C135536Wz c135536Wz = (C135536Wz) this.A00;
                c135536Wz.A0J = false;
                C135536Wz.A05(c135536Wz, true);
                break;
            case 1:
                ((AbstractC62992t9) this.A00).set(C17700kr.A00);
                break;
            default:
                Throwable th = (Throwable) obj2;
                C24750yX.A0G(th, 1);
                ((AbstractC62992t9) this.A00).setException(th);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        AbstractC62992t9 abstractC62992t9;
        List listA0g;
        switch (this.f1825$t) {
            case 0:
                return;
            case 1:
                FWB fwb = (FWB) obj2;
                C24750yX.A0G(fwb, 1);
                AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A00;
                listA0g = fwb.A01;
                abstractC62992t9 = abstractC62992t92;
                break;
            case 2:
                C52458Pni c52458Pni = (C52458Pni) obj2;
                C24750yX.A0G(c52458Pni, 1);
                ArrayList arrayListA02 = AbstractC29301Ir.A02(c52458Pni.A00);
                C24750yX.A0F(arrayListA02);
                C0VB.A02(arrayListA02, RX8.A00);
                AbstractC62992t9 abstractC62992t93 = (AbstractC62992t9) this.A00;
                String str = c52458Pni.A01;
                C24750yX.A0B(str);
                FWA fwa = new FWA();
                fwa.A01 = arrayListA02;
                fwa.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                listA0g = fwa;
                abstractC62992t9 = abstractC62992t93;
                break;
            default:
                J2M j2m = (J2M) obj2;
                C24750yX.A0G(j2m, 1);
                AbstractC62992t9 abstractC62992t94 = (AbstractC62992t9) this.A00;
                listA0g = AbstractC12100Xa.A0g(j2m.A00);
                abstractC62992t9 = abstractC62992t94;
                break;
        }
        abstractC62992t9.set(listA0g);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        if (this.f1825$t == 0) {
            G4B g4b = (G4B) obj;
            C32711FZq c32711FZq = (C32711FZq) obj2;
            if (c32711FZq != null) {
                C135536Wz c135536Wz = (C135536Wz) this.A00;
                c135536Wz.A0E = c32711FZq.A02;
                ImmutableList immutableList = c32711FZq.A01;
                List list = c135536Wz.A0G;
                if (list == null) {
                    throw AnonymousClass001.A0O();
                }
                list.addAll(immutableList);
                c135536Wz.A01 = c32711FZq.A00;
                c135536Wz.A0J = c32711FZq.A03;
                if (g4b != null && g4b.A04) {
                    c135536Wz.A00 = 0;
                    C135536Wz.A04(c135536Wz, null);
                }
                C135536Wz.A06(c135536Wz, false);
                C135536Wz.A05(c135536Wz, true);
            }
        }
    }
}
