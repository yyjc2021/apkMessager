package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.professionalservices.appointmentreminder.shared.AppointmentReminderExtensionParams;
import java.lang.ref.WeakReference;

/* renamed from: X.Gks */
/* loaded from: classes7.dex */
public final class C35118Gks implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        if (!(parcelable instanceof AppointmentReminderExtensionParams)) {
            return null;
        }
        C37784HxQ c37784HxQ = new C37784HxQ();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC36434HSp.A00(275), parcelable);
        c37784HxQ.setArguments(bundleA0G);
        return c37784HxQ;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A05;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
