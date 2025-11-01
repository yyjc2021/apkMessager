package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.51n */
/* loaded from: classes4.dex */
public final class C1071551n implements InterfaceC78153k7, InterfaceC127355zJ, LifecycleEventObserver {
    public final LifecycleOwner A00;
    public final C1071651o A01;

    public C1071551n(LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 1);
        this.A00 = lifecycleOwner;
        this.A01 = new C1071651o((!AnonymousClass050.defaultInstance.A0K || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) ? C0RG.A00 : C0RG.A01);
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // p000X.InterfaceC78153k7
    public void A6H(C4BQ c4bq) {
        this.A01.A6H(c4bq);
    }

    @Override // p000X.InterfaceC127355zJ
    public final LifecycleOwner Aw5() {
        return this.A00;
    }

    @Override // p000X.InterfaceC78153k7
    public Integer BOI() {
        return this.A01.A00;
    }

    @Override // p000X.InterfaceC78153k7
    public void Bki(Integer num) {
        C24750yX.A0G(num, 0);
        this.A01.Bki(num);
    }

    @Override // p000X.InterfaceC78153k7
    public void Cos(C4BQ c4bq) {
        this.A01.Cos(c4bq);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Integer num;
        C24750yX.A0G(event, 1);
        int iOrdinal = event.ordinal();
        if (iOrdinal == 2) {
            num = C0RG.A00;
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal == 5) {
                    Bki(C0RG.A0C);
                    this.A00.getLifecycle().removeObserver(this);
                    return;
                }
                return;
            }
            num = C0RG.A01;
        }
        Bki(num);
    }
}
