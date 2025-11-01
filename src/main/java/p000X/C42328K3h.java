package p000X;

import android.os.Handler;

/* renamed from: X.K3h, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42328K3h implements InterfaceC36416HRw, HRT {

    /* renamed from: $t */
    public final int f2353$t;
    public final Object A00;

    public C42328K3h(Object obj, int i) {
        this.f2353$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        switch (this.f2353$t) {
            case 0:
                ((EGB) ((C37743Hvv) this.A00).A00).A05(th);
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            default:
                C37744Hvw.A04((C37744Hvw) this.A00, th);
                break;
            case 5:
                AbstractC36438HSt.A1S(((C41699Jm1) this.A00).A05.A01);
                break;
            case 6:
            case 7:
                break;
        }
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() {
        JB2 jb2;
        Integer num;
        switch (this.f2353$t) {
            case 0:
                ((EGB) ((C37743Hvv) this.A00).A00).A03();
                return;
            case 1:
                C37744Hvw c37744Hvw = (C37744Hvw) this.A00;
                AbstractC37745Hvx.A07(c37744Hvw, null, "PIN_ADDRESS_SHARED");
                ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw).A00).A06();
                jb2 = c37744Hvw.A0E;
                num = C0RG.A0C;
                break;
            case 2:
                C37744Hvw c37744Hvw2 = (C37744Hvw) this.A00;
                AbstractC37745Hvx.A07(c37744Hvw2, null, "LOADED");
                ((AbstractC37745Hvx) c37744Hvw2).A00.A01("onCurrentLocationShared", C18N.A1Z());
                jb2 = c37744Hvw2.A0E;
                num = C0RG.A0j;
                break;
            case 3:
                C37744Hvw c37744Hvw3 = (C37744Hvw) this.A00;
                AbstractC37745Hvx.A07(c37744Hvw3, null, "LOADED");
                ((AbstractC37745Hvx) c37744Hvw3).A00.A01("onAddressShared", C18N.A1Z());
                jb2 = c37744Hvw3.A0E;
                num = C0RG.A0N;
                break;
            case 4:
                C37744Hvw c37744Hvw4 = (C37744Hvw) this.A00;
                AbstractC37745Hvx.A07(c37744Hvw4, null, "LOADED");
                ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw4).A00).A07();
                jb2 = c37744Hvw4.A0E;
                num = C0RG.A0Y;
                break;
            case 5:
                AbstractC36438HSt.A1S(((C41699Jm1) this.A00).A05.A01);
                return;
            case 6:
                C41699Jm1 c41699Jm1 = (C41699Jm1) this.A00;
                Handler handler = c41699Jm1.A01;
                Runnable runnable = c41699Jm1.A07;
                handler.removeCallbacks(runnable);
                handler.post(runnable);
                return;
            default:
                C41699Jm1 c41699Jm12 = (C41699Jm1) this.A00;
                c41699Jm12.A06 = C0RG.A00;
                c41699Jm12.A05.A00();
                return;
        }
        jb2.A02(num);
    }
}
