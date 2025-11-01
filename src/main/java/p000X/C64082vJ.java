package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2vJ */
/* loaded from: classes2.dex */
public final class C64082vJ implements C4LW {

    /* renamed from: $t */
    public final int f263$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C64082vJ(int i, Object obj, Object obj2, Object obj3) {
        this.f263$t = i;
        this.A01 = obj3;
        this.A02 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws ClassNotFoundException {
        AbstractC62992t9 abstractC62992t9;
        ThreadKey threadKeyA02;
        switch (this.f263$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("FriendsInboxUnitItemListener", th, "Failed to resolve the thread key.");
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                threadKeyA02 = C2QR.A02((C2QR) this.A02, (C78453ki) this.A00);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("FriendsInboxUnitItemListener", th, "Failed to resolve the thread key.");
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                C2QR c2qr = (C2QR) this.A02;
                threadKeyA02 = C51S.A00((C51S) C273418w.A0D(c2qr.A0K), ((C56512ft) this.A00).A03.A0n);
                break;
            default:
                C41191r8 c41191r8 = (C41191r8) this.A02;
                ThreadViewParams threadViewParams = (ThreadViewParams) this.A01;
                C41191r8.A00(c41191r8, (C34041dG) this.A00, threadViewParams, c41191r8.A0A.A07(threadViewParams.A08));
                return;
        }
        abstractC62992t9.set(threadKeyA02);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws ClassNotFoundException {
        switch (this.f263$t) {
            case 0:
                if (obj == null) {
                    ((AbstractC62992t9) this.A01).set(C2QR.A02((C2QR) this.A02, (C78453ki) this.A00));
                    return;
                }
                break;
            case 1:
                if (obj == null) {
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                    C2QR c2qr = (C2QR) this.A02;
                    abstractC62992t9.set(C51S.A00((C51S) C273418w.A0D(c2qr.A0K), ((C56512ft) this.A00).A03.A0n));
                    return;
                }
                break;
            default:
                C41191r8 c41191r8 = (C41191r8) this.A02;
                ThreadViewParams threadViewParams = (ThreadViewParams) this.A01;
                C41191r8.A00(c41191r8, (C34041dG) this.A00, threadViewParams, c41191r8.A0A.A07(threadViewParams.A08));
                return;
        }
        ((AbstractC62992t9) this.A01).set(obj);
    }
}
