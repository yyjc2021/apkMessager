package p000X;

import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.L7f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44823L7f implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2642$t;
    public final Object A00;

    public C44823L7f(SettableFuture settableFuture, int i) {
        this.f2642$t = i;
        switch (i) {
            case 0:
            case 2:
                this.A00 = settableFuture;
                break;
            case 1:
            default:
                this.A00 = settableFuture;
                break;
        }
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4;
        String strA0t;
        switch (this.f2642$t) {
            case 0:
            case 2:
                ((AbstractC62992t9) this.A00).set(interfaceC50532OXf);
                break;
            case 1:
            case 3:
            default:
                ((C4LW) this.A00).onSuccess(interfaceC50532OXf);
                break;
            case 4:
                if (interfaceC50532OXf != null && (ht4 = (HT4) interfaceC50532OXf.BAr()) != null && ht4.A0L(-102792234, C45862LlR.class, -1614178172) != null) {
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                    HT4 ht4A0J = C18N.A0J(ht4, C45862LlR.class, -102792234, -1614178172);
                    if (ht4A0J == null || (strA0t = ht4A0J.A0t(1513423123)) == null) {
                        strA0t = "";
                    }
                    abstractC62992t9.set(strA0t);
                    break;
                }
                break;
        }
    }

    @NeverInline
    public C44823L7f(C4LW c4lw, int i) {
        this.f2642$t = i;
        this.A00 = c4lw;
    }
}
