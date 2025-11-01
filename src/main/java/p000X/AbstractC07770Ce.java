package p000X;

import android.app.Notification;
import android.app.Service;
import com.facebook.profilo.provider.constants.ExternalProviders;
import java.util.Iterator;

/* renamed from: X.0Ce */
/* loaded from: classes.dex */
public abstract class AbstractC07770Ce {
    public static final void A04(Notification notification, Service service, int i) {
        C24750yX.A0G(notification, 2);
        service.startForeground(i, notification);
        AbstractC058102y.A01(service);
    }

    public static final void A05(Service service) {
        service.stopForeground(true);
        Iterator it = AbstractC058102y.A00.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public static final int A00(Service service, int i) {
        Iterator it = AbstractC058102y.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC09750Ml) it.next()).ByV(service);
        }
        return ExternalProviders.A02.A00().A01(6, 27, i, 0, 0L);
    }

    public static final int A01(Service service, int i) {
        Iterator it = AbstractC058102y.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC09750Ml) it.next()).CVs(service);
        }
        return ExternalProviders.A02.A00().A01(6, 27, i, 0, 0L);
    }

    public static final void A02(int i, int i2) {
        ExternalProviders.A02.A00().A01(6, 28, i, i2, 0L);
    }

    public static final void A03(int i, int i2) {
        ExternalProviders.A02.A00().A01(6, 28, i, i2, 0L);
    }
}
