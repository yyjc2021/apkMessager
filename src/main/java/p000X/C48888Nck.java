package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.auth.AuthenticationParams;
import com.google.common.base.Preconditions;

/* renamed from: X.Nck */
/* loaded from: classes9.dex */
public final class C48888Nck implements Observer {

    /* renamed from: $t */
    public final int f2861$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C48888Nck(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2861$t = i;
        this.A00 = obj3;
        this.A04 = obj4;
        this.A01 = obj;
        this.A02 = obj5;
        this.A03 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0022  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        String strA00;
        Observer observer;
        LiveData liveData;
        int i;
        switch (this.f2861$t) {
            case 0:
                BTF btf = (BTF) obj;
                C24750yX.A0G(btf, 0);
                C31747Erm c31747Erm = (C31747Erm) btf.A01;
                boolean z = c31747Erm.A01;
                InterfaceC50461OTu interfaceC50461OTu = (InterfaceC50461OTu) this.A00;
                if (z) {
                    strA00 = GEZ.A00((Context) this.A01, c31747Erm, (ThreadKey) this.A04, 2132020447, 2132020448);
                } else {
                    strA00 = null;
                }
                interfaceC50461OTu.C7w(strA00);
                observer = (Observer) ((C03G) this.A02).element;
                if (observer != null) {
                    liveData = (LiveData) this.A03;
                    break;
                } else {
                    return;
                }
            case 1:
                observer = this;
                NLQ nlq = (NLQ) this.A00;
                NLQ.A01(null, (FragmentActivity) this.A01, NLQ.A00((MTW) obj, (AuthenticationParams) this.A02), nlq, (OY7) this.A04, true);
                liveData = nlq.A01;
                Preconditions.checkNotNull(liveData);
                break;
            default:
                NPO npo = (NPO) obj;
                if (NPO.A05(npo)) {
                    Throwable th = npo.A02;
                    if (th instanceof OKA) {
                        OKA oka = (OKA) th;
                        C24750yX.A0G(oka, 0);
                        int i2 = oka.code;
                        if (i2 != 12 && i2 != 1) {
                            i = 0;
                        }
                    }
                    i = 8;
                }
                View view = (View) this.A01;
                Preconditions.checkNotNull(view);
                view.setVisibility(i);
                ((View) this.A04).setVisibility(i);
                ((View) this.A03).setVisibility(i);
                ((View) this.A02).setVisibility(i);
                return;
        }
        liveData.removeObserver(observer);
    }
}
