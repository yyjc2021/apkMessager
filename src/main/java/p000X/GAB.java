package p000X;

import android.os.Bundle;
import com.facebook.messaging.location.model.NearbyPlace;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class GAB {
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ InterfaceC36390HQp A01;
    public final /* synthetic */ F2l A02;

    public GAB(Bundle bundle, InterfaceC36390HQp interfaceC36390HQp, F2l f2l) {
        this.A02 = f2l;
        this.A00 = bundle;
        this.A01 = interfaceC36390HQp;
    }

    public void A00() {
        F2l f2l = this.A02;
        Bundle bundle = this.A00;
        f2l.A05 = bundle != null ? bundle.getString("customized_message_key") : this.A01.AjE();
        InterfaceC36390HQp interfaceC36390HQp = this.A01;
        f2l.A06 = interfaceC36390HQp.B9Q();
        f2l.A07 = interfaceC36390HQp.B9R();
        f2l.A01 = interfaceC36390HQp.B9P();
        f2l.A02 = bundle != null ? (NearbyPlace) bundle.getParcelable("customized_location_key") : null;
        f2l.A00 = bundle != null ? bundle.getLong("customized_time_key") : 0L;
        Calendar calendar = Calendar.getInstance();
        f2l.A08 = calendar;
        calendar.add(10, 1);
    }
}
