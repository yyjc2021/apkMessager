package p000X;

import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4M9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4M9 extends C0M7 {

    /* renamed from: $t */
    public final int f340$t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    @NeverInline
    public C4M9(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.f340$t != 0) {
            this.A03 = obj;
            this.A00 |= Integer.MIN_VALUE;
            return AbstractC85313yE.A00(this, null, null);
        }
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        return JewelDataProvider.A03(null, (JewelDataProvider) this.A03, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4M9(JewelDataProvider jewelDataProvider, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.A03 = jewelDataProvider;
    }
}
