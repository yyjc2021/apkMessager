package p000X;

import android.os.Handler;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class NiC implements OTQ {
    public final /* synthetic */ InterfaceC44080Kql A00;
    public final /* synthetic */ C40290J8l A01;
    public final /* synthetic */ EffectItem A02;
    public final /* synthetic */ SettableFuture A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public NiC(InterfaceC44080Kql interfaceC44080Kql, C40290J8l c40290J8l, EffectItem effectItem, SettableFuture settableFuture, String str, String str2, boolean z, boolean z2) {
        this.A02 = effectItem;
        this.A07 = z;
        this.A06 = z2;
        this.A05 = str;
        this.A01 = c40290J8l;
        this.A04 = str2;
        this.A03 = settableFuture;
        this.A00 = interfaceC44080Kql;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OTQ
    public final void Bwe(C48015Ms7 c48015Ms7) throws Exception {
        E e;
        E e2;
        ARRequestAsset aRRequestAsset;
        InterfaceC44080Kql interfaceC44080Kql;
        String str;
        C48168MvA c48168MvAA00;
        K46 k46;
        ARRequestAsset aRRequestAsset2;
        EffectItem effectItem = this.A02;
        boolean z = effectItem.A0n;
        boolean z2 = this.A07;
        ImmutableList immutableListA02 = effectItem.A02(this.A06);
        if (z) {
            if (z2) {
                if (immutableListA02 == null || (aRRequestAsset2 = (ARRequestAsset) immutableListA02.get(0)) == null) {
                    return;
                }
                String str2 = this.A05;
                C40290J8l c40290J8l = this.A01;
                String str3 = this.A04;
                SettableFuture settableFuture = this.A03;
                interfaceC44080Kql = this.A00;
                str = aRRequestAsset2.A02.A09;
                c48168MvAA00 = NG2.A00(str2);
                C24750yX.A0F(settableFuture);
                k46 = new K46(c40290J8l, settableFuture, str3);
                C24750yX.A0G(str, 0);
                c48168MvAA00.A04 = true;
            } else {
                if (immutableListA02 == null || (aRRequestAsset = (ARRequestAsset) immutableListA02.get(0)) == null) {
                    return;
                }
                String str4 = this.A05;
                C40290J8l c40290J8l2 = this.A01;
                String str5 = this.A04;
                SettableFuture settableFuture2 = this.A03;
                interfaceC44080Kql = this.A00;
                str = aRRequestAsset.A02.A09;
                c48168MvAA00 = NG2.A00(str4);
                C24750yX.A0F(settableFuture2);
                k46 = new K46(c40290J8l2, settableFuture2, str5);
                C24750yX.A0G(str, 0);
                c48168MvAA00.A04 = false;
            }
            C48015Ms7.A00(c48015Ms7, interfaceC44080Kql, k46, c48168MvAA00, str);
            return;
        }
        if (z2) {
            if (immutableListA02 == null || (e2 = immutableListA02.get(0)) == 0) {
                return;
            }
            String str6 = this.A05;
            C40290J8l c40290J8l3 = this.A01;
            String str7 = this.A04;
            SettableFuture settableFuture3 = this.A03;
            C48168MvA c48168MvAA002 = NG2.A00(str6);
            C24750yX.A0F(settableFuture3);
            K46 k462 = new K46(c40290J8l3, settableFuture3, str7);
            Handler handlerA0I = AbstractC93754aD.A0I(c40290J8l3.A03);
            NjK njK = c48015Ms7.A01;
            C24750yX.A0G(c48168MvAA002, 1);
            NjK.A00(handlerA0I, new NiO(k462, 1), njK.A06, njK, c48168MvAA002, C24750yX.A07(e2), true);
            return;
        }
        if (immutableListA02 == null || (e = immutableListA02.get(0)) == 0) {
            return;
        }
        String str8 = this.A05;
        C40290J8l c40290J8l4 = this.A01;
        String str9 = this.A04;
        SettableFuture settableFuture4 = this.A03;
        C48168MvA c48168MvAA003 = NG2.A00(str8);
        C24750yX.A0F(settableFuture4);
        K46 k463 = new K46(c40290J8l4, settableFuture4, str9);
        Handler handlerA0I2 = AbstractC93754aD.A0I(c40290J8l4.A03);
        NjK njK2 = c48015Ms7.A01;
        C24750yX.A0G(c48168MvAA003, 1);
        NjK.A00(handlerA0I2, new NiO(k463, 0), njK2.A06, njK2, c48168MvAA003, C24750yX.A07(e), false);
    }
}
