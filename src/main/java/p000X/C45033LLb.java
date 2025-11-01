package p000X;

import androidx.lifecycle.LiveData;

/* renamed from: X.LLb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45033LLb extends LiveData {
    public final OVF A00 = new O20(this, 3);
    public final /* synthetic */ OXD A01;

    public C45033LLb(OXD oxd) {
        this.A01 = oxd;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        this.A01.A6q(this.A00);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        this.A01.ANd(this.A00);
    }
}
