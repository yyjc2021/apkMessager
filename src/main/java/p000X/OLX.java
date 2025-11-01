package p000X;

import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;

/* loaded from: classes9.dex */
public final class OLX extends C0M7 {

    /* renamed from: $t */
    public final int f3040$t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public boolean A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLX(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f3040$t = i;
        this.A09 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f3040$t;
        this.A07 = obj;
        this.A00 |= Integer.MIN_VALUE;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) this.A09;
        return i != 0 ? MDCoreAuthoritativeStoreV1Impl.A03(mDCoreAuthoritativeStoreV1Impl, null, null, null, null, this, 0L, false) : mDCoreAuthoritativeStoreV1Impl.DDZ(null, null, null, this, null, 0L, false);
    }
}
