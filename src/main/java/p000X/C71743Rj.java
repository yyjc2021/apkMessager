package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData;

/* renamed from: X.3Rj */
/* loaded from: classes2.dex */
public final class C71743Rj implements C4KC {

    /* renamed from: $t */
    public final int f309$t;
    public final Object A00;

    public C71743Rj(Object obj, int i) {
        this.f309$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0065  */
    @Override // p000X.C4KC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CUE() {
        C35521g8 c35521g8;
        String str;
        MutableLiveData mutableLiveData;
        C22571Anq c22571Anq;
        if (this.f309$t != 0) {
            B69 b69 = (B69) this.A00;
            D3T d3t = b69.A03;
            BR6 br6 = (d3t == null || (mutableLiveData = d3t.A01) == null || (c22571Anq = (C22571Anq) mutableLiveData.getValue()) == null) ? null : (BR6) c22571Anq.A00;
            C273418w.A0G(b69.A0H);
            if (br6 == null || !br6.A02) {
                return;
            }
            B69.A04(br6, b69);
            return;
        }
        C667430c c667430c = (C667430c) this.A00;
        EnumC35341fo enumC35341fo = C667430c.A0R;
        C37851kJ c37851kJ = (C37851kJ) C273418w.A0D(c667430c.A0N);
        if (c667430c.A04 == null) {
            str = "fbUserSession";
        } else if (c37851kJ.A02.A00()) {
            c35521g8 = c667430c.A0B;
            if (c35521g8 == null) {
                c35521g8.A04();
                return;
            }
            str = "inboxViewData";
        } else {
            InterfaceC875945w interfaceC875945w = c37851kJ.A01;
            if (interfaceC875945w == null) {
                str = "publisher";
            } else {
                interfaceC875945w.Cjl(RequestLoadMoreData.A00);
                c35521g8 = c667430c.A0B;
                if (c35521g8 == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
