package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

/* renamed from: X.ENn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30448ENn extends AnonymousClass794 {
    public LiveData A00;
    public Observer A01;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        this.A00.observeForever(this.A01);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        this.A00.removeObserver(this.A01);
    }
}
