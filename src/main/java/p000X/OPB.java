package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final class OPB extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3056$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPB(LifecycleOwner lifecycleOwner, LiveData liveData, NG9 ng9, InterfaceC17960lN interfaceC17960lN, String str, Function1 function1, Function2 function2, int i, long j) {
        super(1);
        this.f3056$t = i;
        this.A02 = interfaceC17960lN;
        this.A00 = j;
        this.A01 = ng9;
        this.A07 = str;
        if (i != 0) {
            this.A05 = function2;
            this.A04 = function1;
            this.A06 = liveData;
            this.A03 = lifecycleOwner;
        } else {
            this.A06 = function2;
            this.A05 = function1;
            this.A03 = liveData;
            this.A04 = lifecycleOwner;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String message;
        LiveData liveData;
        Object obj2;
        String message2;
        MX4 mx4 = (MX4) obj;
        if (this.f3056$t != 0) {
            if (mx4 != null) {
                long jNow = ((InterfaceC17960lN) this.A02).now() - this.A00;
                W3CCardDetail w3CCardDetail = (W3CCardDetail) mx4.A00().A01;
                CardDetails cardDetails = w3CCardDetail != null ? w3CCardDetail.A00 : null;
                Throwable th = mx4.A01;
                if (th != null) {
                    NG9 ng9 = (NG9) this.A01;
                    String str = this.A07;
                    message2 = th.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    NMR.A03(ng9, str, message2);
                    AbstractC22352AkD.A1V(this.A04, th);
                    liveData = (LiveData) this.A06;
                    obj2 = this.A03;
                    liveData.removeObservers((LifecycleOwner) obj2);
                } else if (cardDetails != null) {
                    NMR.A02((NG9) this.A01, this.A07, jNow);
                    ((Function2) this.A05).invoke(cardDetails, Long.valueOf(jNow));
                    liveData = (LiveData) this.A06;
                    obj2 = this.A03;
                    liveData.removeObservers((LifecycleOwner) obj2);
                } else {
                    th = new Throwable();
                    NG9 ng92 = (NG9) this.A01;
                    String str2 = this.A07;
                    message2 = th.getMessage();
                    if (message2 == null) {
                    }
                    NMR.A03(ng92, str2, message2);
                    AbstractC22352AkD.A1V(this.A04, th);
                    liveData = (LiveData) this.A06;
                    obj2 = this.A03;
                    liveData.removeObservers((LifecycleOwner) obj2);
                }
            }
        } else if (mx4 != null) {
            long jNow2 = ((InterfaceC17960lN) this.A02).now() - this.A00;
            W3CCardDetail w3CCardDetail2 = (W3CCardDetail) mx4.A00().A01;
            CardDetails cardDetails2 = w3CCardDetail2 != null ? w3CCardDetail2.A00 : null;
            Throwable th2 = mx4.A01;
            if (th2 != null) {
                NG9 ng93 = (NG9) this.A01;
                String str3 = this.A07;
                message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                NMR.A03(ng93, str3, message);
                AbstractC22352AkD.A1V(this.A05, th2);
                liveData = (LiveData) this.A03;
                obj2 = this.A04;
                liveData.removeObservers((LifecycleOwner) obj2);
            } else if (cardDetails2 != null) {
                NMR.A02((NG9) this.A01, this.A07, jNow2);
                ((Function2) this.A06).invoke(cardDetails2, Long.valueOf(jNow2));
                liveData = (LiveData) this.A03;
                obj2 = this.A04;
                liveData.removeObservers((LifecycleOwner) obj2);
            } else {
                th2 = new Throwable();
                NG9 ng932 = (NG9) this.A01;
                String str32 = this.A07;
                message = th2.getMessage();
                if (message == null) {
                }
                NMR.A03(ng932, str32, message);
                AbstractC22352AkD.A1V(this.A05, th2);
                liveData = (LiveData) this.A03;
                obj2 = this.A04;
                liveData.removeObservers((LifecycleOwner) obj2);
            }
        }
        return C0Es.A00;
    }
}
