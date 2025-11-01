package p000X;

import android.content.res.Resources;
import com.facebook.fbservice.service.ServiceException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class AV6 implements Runnable {
    public static final String __redex_internal_original_name = "MsysThreadViewQuerySubscriber$callbackWithError$1";
    public final /* synthetic */ C83323tg A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public AV6(C83323tg c83323tg, String str, String str2, boolean z, boolean z2) {
        this.A00 = c83323tg;
        this.A02 = str;
        this.A03 = z;
        this.A04 = z2;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        List list = this.A00.A0N;
        String str = this.A02;
        boolean z = this.A03;
        boolean z2 = this.A04;
        String str2 = this.A01;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C180658ec c180658ec = ((C9HL) it.next()).A00;
            ServiceException serviceExceptionA00 = ServiceException.A00(AnonymousClass001.A0T(str2));
            C24750yX.A0C(serviceExceptionA00);
            c180658ec.A00(serviceExceptionA00, str, z, z2, true);
        }
    }
}
