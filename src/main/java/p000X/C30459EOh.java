package p000X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.EOh */
/* loaded from: classes7.dex */
public final class C30459EOh extends MutableLiveData {
    public final /* synthetic */ C34077G3o A00;
    public final /* synthetic */ String A01;

    public C30459EOh(C34077G3o c34077G3o, String str) {
        this.A00 = c34077G3o;
        this.A01 = str;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        C34077G3o c34077G3o = this.A00;
        C273418w.A0E(c34077G3o.A01).execute(new RunnableC36063HDf(this, c34077G3o, this.A01));
    }
}
