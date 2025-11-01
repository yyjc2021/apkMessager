package p000X;

import android.view.MotionEvent;

/* loaded from: classes8.dex */
public final class KIE implements InterfaceC44359KvM {
    public final /* synthetic */ MotionEvent A00;
    public final /* synthetic */ C36476HUs A01;

    public KIE(MotionEvent motionEvent, C36476HUs c36476HUs) {
        this.A01 = c36476HUs;
        this.A00 = motionEvent;
    }

    @Override // p000X.InterfaceC44359KvM
    public void BxG() {
        super/*X.AnP*/.onSingleTapConfirmed(this.A00);
    }
}
