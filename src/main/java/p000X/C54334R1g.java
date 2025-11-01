package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.google.common.collect.ImmutableList;

/* renamed from: X.R1g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54334R1g implements OTP {
    public final /* synthetic */ InterfaceC44080Kql A00;
    public final /* synthetic */ OW7 A01;
    public final /* synthetic */ ARRequestAsset A02;
    public final /* synthetic */ PnI A03;
    public final /* synthetic */ C48168MvA A04;

    public C54334R1g(InterfaceC44080Kql interfaceC44080Kql, OW7 ow7, ARRequestAsset aRRequestAsset, PnI pnI, C48168MvA c48168MvA) {
        this.A03 = pnI;
        this.A02 = aRRequestAsset;
        this.A04 = c48168MvA;
        this.A01 = ow7;
        this.A00 = interfaceC44080Kql;
    }

    @Override // p000X.OTP
    public void C2b(NjK njK) {
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) this.A02);
        njK.A04(this.A01, this.A04, immutableListM411of);
    }
}
