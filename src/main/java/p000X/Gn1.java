package p000X;

import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gn1 implements HRD {
    public final /* synthetic */ C69933Ig A00;

    public Gn1(C69933Ig c69933Ig) {
        this.A00 = c69933Ig;
    }

    @Override // p000X.HRD
    public HRC B1C() {
        return (HRC) this.A00.A04.get();
    }

    @Override // p000X.HRD
    public EnumC32527FOd Bkj(Object obj) {
        return EnumC32527FOd.A0G;
    }

    @Override // p000X.HRD
    public void Brb(Object obj) {
    }

    @Override // p000X.HRD
    public void Brc() {
    }

    @Override // p000X.HRD
    public C35211Gmw C97(HM3 hm3, Object obj) {
        EnumC32527FOd enumC32527FOd = (EnumC32527FOd) hm3;
        C24750yX.A0G(enumC32527FOd, 0);
        return new C35211Gmw(enumC32527FOd, null, null, null, C0RG.A00, null, 0);
    }

    @Override // p000X.HRD
    public Object CG8(HNA hna) {
        return null;
    }

    @Override // p000X.HRD
    public C35211Gmw CGD(C0C8 c0c8, C0C8 c0c82, Exception exc, Object obj, int i, long j, boolean z) {
        return AbstractC34252GEv.A01(exc, EnumC32527FOd.A0D.errorCode);
    }

    @Override // p000X.HRD
    public void CGE(HNA hna, C0C8 c0c8, C0C8 c0c82, Object obj, int i, long j, long j2, boolean z) {
        AddMembersParams addMembersParams = (AddMembersParams) obj;
        C24750yX.A0G(addMembersParams, 3);
        FQF fqf = new FQF(AbstractC10760Rg.A0x("Error: ", "MQTT Request Failure", ". Inner Error: ", null));
        fqf.groupParams = addMembersParams;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC34252GEv.A01(fqf, EnumC32527FOd.A0C.errorCode);
    }

    @Override // p000X.HRD
    public void CGF(HNA hna, C0C8 c0c8, Object obj, int i, long j, boolean z) {
    }

    @Override // p000X.HRD
    public void CGG(C0C8 c0c8, C0C8 c0c82, Object obj, int i, long j, boolean z) {
    }

    @Override // p000X.HRD
    public /* bridge */ /* synthetic */ FetchThreadResult CGH(HNA hna) {
        C35211Gmw c35211Gmw = (C35211Gmw) hna;
        C69933Ig c69933Ig = this.A00;
        HQ2 hq2 = c35211Gmw.A02;
        c69933Ig.A01 = hq2 != null ? ((C35149GlO) hq2).A01 : ImmutableList.m410of();
        Preconditions.checkState(C18O.A1W(c35211Gmw.A05, C0RG.A0C));
        return c35211Gmw.A03;
    }

    @Override // p000X.HRD
    public void CVy(int i, Object obj) {
        this.A00.A00 = i;
    }

    @Override // p000X.HRD
    public Exception Cc9(HNA hna, Object obj) {
        C35211Gmw c35211Gmw = (C35211Gmw) hna;
        AddMembersParams addMembersParams = (AddMembersParams) obj;
        String strA00 = c35211Gmw.A00();
        Preconditions.checkState(C18O.A1W(c35211Gmw.A05, C0RG.A01));
        Exception exc = c35211Gmw.A04;
        C24750yX.A0G(addMembersParams, 3);
        FQF fqf = new FQF(AbstractC10760Rg.A0x("Error: ", strA00, ". Inner Error: ", exc != null ? exc.getMessage() : null));
        fqf.groupParams = addMembersParams;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fqf;
    }

    public Gn1() {
    }
}
