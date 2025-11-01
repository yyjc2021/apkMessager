package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.EventRsvpInputParams;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class DMw implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.events.extension.eventrsvp.EventRsvpInputParams");
        EventRsvpInputParams eventRsvpInputParams = (EventRsvpInputParams) parcelable;
        String str = eventRsvpInputParams.A03;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long j = eventRsvpInputParams.A00;
        long j2 = eventRsvpInputParams.A01;
        String str2 = eventRsvpInputParams.A02;
        String str3 = eventRsvpInputParams.A04;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C23364B5k c23364B5k = new C23364B5k();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("arg_parent_surface", str);
        bundleA0G.putLong("arg_event_id", j);
        bundleA0G.putLong("arg_thread_id", j2);
        bundleA0G.putString("arg_community_id", str2);
        bundleA0G.putString("arg_source", str3);
        c23364B5k.setArguments(bundleA0G);
        return c23364B5k;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0D;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
