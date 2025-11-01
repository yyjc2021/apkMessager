package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.8ZL */
/* loaded from: classes5.dex */
public final class C8ZL extends C99J implements InterfaceC22329Ajq {
    public C209429xY A00;
    public String A01;

    @NeverInline
    public C8ZL(C209429xY c209429xY, String str) {
        this.A00 = c209429xY;
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0A;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C8ZL.class)) {
            return false;
        }
        C8ZL c8zl = (C8ZL) interfaceC22329Ajq;
        return this.A00.equals(c8zl.A00) && C24750yX.areEqual(this.A01, c8zl.A01);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0A == interfaceC22329Ajq.BBO();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RowHotLikePreviewItem{hotLikePreviewData=");
        sbA0k.append(this.A00);
        sbA0k.append("offlineThreadingId=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
