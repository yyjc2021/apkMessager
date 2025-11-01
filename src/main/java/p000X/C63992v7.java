package p000X;

import com.facebook.msys.mci.DataTask;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NetworkUtils;
import com.facebook.msys.mci.UrlRequest;
import com.facebook.tigon.TigonErrorException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* renamed from: X.2v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63992v7 implements C4LW {

    /* renamed from: $t */
    public final int f259$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C63992v7(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f259$t = i;
        this.A03 = obj3;
        this.A04 = str;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj4;
    }

    private final void A00() {
        Map map = ((C2F3) this.A03).A0B;
        String str = this.A04;
        Object obj = this.A02;
        synchronized (map) {
            Set set = (Set) map.get(str);
            if (set != null) {
                set.remove(obj);
            }
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f259$t != 0) {
            C18960nH.A0E(C33091bI.__redex_internal_original_name, "handleDataTask failed for handleDownloadTaskType");
            String str = this.A04;
            if (str != null) {
                C33091bI.A07(str, null, (th == null || !(th instanceof TigonErrorException)) ? 5 : ((TigonErrorException) th).tigonError.category.value, 562);
                C33091bI.A07(str, null, 0, 85);
            }
            NetworkUtils.A02((DataTask) this.A01, (NetworkSession) this.A02, NetworkUtils.A00((UrlRequest) this.A03), null, C33091bI.A03(th), C33091bI.__redex_internal_original_name, null);
            return;
        }
        C24750yX.A0G(th, 0);
        A00();
        this.A01.hashCode();
        boolean z = th instanceof CancellationException;
        InterfaceC55861RrF interfaceC55861RrF = (InterfaceC55861RrF) this.A00;
        if (z) {
            interfaceC55861RrF.BtI();
        } else {
            interfaceC55861RrF.onFailure(th);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.f259$t == 0) {
            A00();
            this.A01.hashCode();
        } else {
            String str = this.A04;
            C33091bI.A07(str, null, 0, 563);
            C33091bI.A07(str, null, 0, 84);
        }
    }
}
