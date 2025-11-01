package p000X;

import com.facebook.storage.cask.fbapps.FBCask;
import redex.C$StoreFenceHelper;

/* renamed from: X.OHi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50222OHi implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public volatile C47909MqK A01;

    @Override // p000X.InterfaceC12750aj
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C47909MqK get() {
        if (this.A01 == null && this.A01 == null) {
            synchronized (this) {
                if (this.A01 == null) {
                    FBCask fBCask = (FBCask) this.A00.get();
                    C2OQ c2oq = new C2OQ();
                    String strValueOf = String.valueOf(1L);
                    C1S8 c1s8 = new C1S8();
                    c1s8.A00 = strValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2OQ.A00(c2oq, c1s8);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append('v');
                    sbA0k.append(1L);
                    c2oq.A02(C18M.A00(151), sbA0k.toString());
                    this.A01 = new C47909MqK(this, fBCask.AZT(new C2OR(c2oq), 815955336));
                    if (this.A01 != null) {
                        AbstractC48426N4o.A00(AnonymousClass001.A0G(this.A01.A01.getAbsolutePath()));
                    }
                }
            }
        }
        return this.A01;
    }
}
