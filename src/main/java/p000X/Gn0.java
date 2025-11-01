package p000X;

import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.mqtt.request.MqttRetriableRequestHandler;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gn0 implements HRC {
    public final C0M4 A00;
    public final C0M4 A01;

    public Gn0(int i) {
    }

    @Override // p000X.HRC
    public FAq ALd(C0NH c0nh, HPF hpf, MqttRetriableRequestHandler.Deserializer deserializer, C81243pv c81243pv, Object obj) {
        return ((C81233pu) this.A01.get()).A01(c0nh, new Gz4(deserializer, this, (AddMembersParams) obj), c81243pv, hpf.BAp());
    }

    @Override // p000X.HRC
    public FbTraceNode Ao3(Object obj) {
        return null;
    }

    @Override // p000X.HRC
    public HPG BD9() {
        return (HPG) this.A00.get();
    }

    @Override // p000X.HRC
    public HPF BJO() {
        return EnumC32525FOb.A02;
    }

    @Override // p000X.HRC
    public void Boj(Object obj, long j) {
    }

    @Override // p000X.HRC
    public void Bra(FbTraceNode fbTraceNode, int i) {
    }

    @Override // p000X.HRC
    public C35211Gmw C8d(Exception exc) {
        EnumC32527FOd enumC32527FOd = EnumC32527FOd.A05;
        return AbstractC34252GEv.A00(enumC32527FOd, null, enumC32527FOd.errorCode);
    }

    @Override // p000X.HRC
    public void C94(FbTraceNode fbTraceNode) {
    }

    @Override // p000X.HRC
    public HNA CIm(Exception exc) {
        return null;
    }

    @Override // p000X.HRC
    public HNA CNH() {
        return null;
    }

    @Override // p000X.HRC
    public void CNL(Object obj, long j) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    @Override // p000X.HRC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35211Gmw CYQ(FZC fzc, Object obj) {
        boolean z;
        C32159F0c c32159F0c = (C32159F0c) fzc;
        FetchThreadResult fetchThreadResult = c32159F0c.A00;
        ImmutableList immutableList = c32159F0c.A01;
        C24750yX.A0G(immutableList, 1);
        C35149GlO c35149GlO = new C35149GlO();
        c35149GlO.A01 = immutableList;
        if (c35149GlO.A02) {
            z = c35149GlO.A00 == EnumC32527FOd.A04;
        }
        c35149GlO.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(fetchThreadResult, 0);
        return new C35211Gmw(EnumC32527FOd.A0G, c35149GlO, fetchThreadResult, null, C0RG.A0C, null, 0);
    }

    @Override // p000X.HRC
    public C35211Gmw Cc8(FZC fzc) {
        int i = fzc.A00;
        String str = fzc.A01;
        return new C35211Gmw(EnumC32527FOd.A04, null, null, null, C0RG.A01, str, i);
    }

    public Gn0() {
        this.A00 = C271918d.A00(100909);
        this.A01 = C271818c.A00(32864);
    }
}
