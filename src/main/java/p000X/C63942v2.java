package p000X;

import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2v2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63942v2 implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f256$t;
    public final Object A00;

    public C63942v2(SettableFuture settableFuture, int i) {
        this.f256$t = i;
        switch (i) {
            case 2:
            case 4:
                this.A00 = settableFuture;
                break;
            case 3:
            default:
                this.A00 = settableFuture;
                break;
        }
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        switch (this.f256$t) {
            case 0:
                ((Function1) this.A00).invoke(th.toString());
                break;
            case 1:
            case 3:
                ((C4LW) this.A00).onFailure(th);
                break;
            case 2:
            case 4:
            default:
                ((AbstractC62992t9) this.A00).setException(th);
                break;
            case 5:
                C18960nH.A0K("VideoChatLinkStateSubscription", "Error on getting current state for link [%s]", th, ((C3Bw) this.A00).A05);
                break;
        }
    }

    @NeverInline
    public C63942v2(Object obj, int i) {
        this.f256$t = i;
        this.A00 = obj;
    }
}
