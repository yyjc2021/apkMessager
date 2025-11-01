package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;

/* renamed from: X.8pX */
/* loaded from: classes5.dex */
public final class C186158pX extends AbstractC88894Cm {
    public C186148pW A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C186148pW A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(CallerContext callerContext) {
        this.A00.A07 = callerContext;
        this.A02.set(0);
    }

    public void A2Q(String str) {
        this.A00.A08 = str;
        this.A02.set(1);
    }
}
