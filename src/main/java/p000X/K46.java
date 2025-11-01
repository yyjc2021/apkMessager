package p000X;

import android.os.Looper;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class K46 implements OW7 {
    public final SettableFuture A00;
    public final String A01;
    public final /* synthetic */ C40290J8l A02;

    public K46(C40290J8l c40290J8l, SettableFuture settableFuture, String str) {
        C24750yX.A0J(str, settableFuture);
        this.A02 = c40290J8l;
        this.A01 = str;
        this.A00 = settableFuture;
    }

    @Override // p000X.OW7
    public void C4T(MMH mmh) {
        C24750yX.A0G(mmh, 0);
        C40290J8l c40290J8l = this.A02;
        synchronized (c40290J8l) {
            c40290J8l.A05.put(this.A01, EnumC39817IvO.A04);
        }
        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.A00.setException(mmh);
        } else {
            AbstractC93754aD.A0I(c40290J8l.A03).post(new RunnableC43009KUj(mmh, this));
        }
    }

    @Override // p000X.OW7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C52788PtO c52788PtO = (C52788PtO) obj;
        C40290J8l c40290J8l = this.A02;
        synchronized (c40290J8l) {
            c40290J8l.A05.put(this.A01, EnumC39817IvO.A02);
        }
        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.A00.set(c52788PtO);
        } else {
            AbstractC93754aD.A0I(c40290J8l.A03).post(new RunnableC43010KUk(c52788PtO, this));
        }
    }
}
