package p000X;

import androidx.transition.FragmentTransitionSupport;

/* renamed from: X.TcS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58774TcS implements UAk {
    public final /* synthetic */ FragmentTransitionSupport A00;
    public final /* synthetic */ Runnable A01;

    public C58774TcS(FragmentTransitionSupport fragmentTransitionSupport, Runnable runnable) {
        this.A00 = fragmentTransitionSupport;
        this.A01 = runnable;
    }

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbT(AbstractC59561TsQ abstractC59561TsQ) {
        this.A01.run();
    }

    @Override // p000X.UAk
    public void CbV() {
    }

    @Override // p000X.UAk
    public void CbW() {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbX(AbstractC59561TsQ abstractC59561TsQ) {
    }
}
