package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.location.model.NearbyPlace;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DLB implements EAU {
    public D9H A00;

    @Override // p000X.EAU
    public Parcelable BFK() {
        return null;
    }

    @Override // p000X.EAU
    public void BTw(Context context, Bundle bundle, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        C24750yX.A0G(abstractC90674Kz, 1);
        this.A00 = (D9H) abstractC90674Kz.A00(82489);
        String strA0t = C18N.A0t(context, 2132031202);
        D9H d9h = this.A00;
        if (d9h == null) {
            C24750yX.A0O("uiModel");
            throw C0RU.createAndThrow();
        }
        d9h.A04(strA0t);
    }

    @Override // p000X.EAU
    public void BeR(Context context, Parcelable parcelable) {
    }

    @Override // p000X.EAU
    public void DC4(Pi7 pi7, FbUserSession fbUserSession, C27567Cxl c27567Cxl, String str) {
        C24750yX.A0G(c27567Cxl, 4);
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC272018e.A05(99538);
        D9H d9h = this.A00;
        if (d9h != null) {
            String str2 = d9h.A02().A03;
            D9H d9h2 = this.A00;
            if (d9h2 != null) {
                Calendar calendar = d9h2.A02().A08;
                D9H d9h3 = this.A00;
                if (d9h3 != null) {
                    Calendar calendar2 = d9h3.A02().A06;
                    D9H d9h4 = this.A00;
                    if (d9h4 != null) {
                        String str3 = d9h4.A02().A04;
                        D9H d9h5 = this.A00;
                        if (d9h5 != null) {
                            NearbyPlace nearbyPlace = d9h5.A02().A00;
                            DLE dle = new DLE(c27567Cxl);
                            C24750yX.A0J(str2, calendar);
                            EZI ezi = new EZI(17);
                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                            ezi.A03().A0I(anonymousClass067.A02(), "acontext");
                            ezi.A0A("creation_entrypoint", pi7.toString());
                            ezi.A0A("event_privacy_type", "PUBLIC_TYPE");
                            AbstractC47186Mdu.A00(ezi, str2, calendar, calendar2);
                            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, AnonymousClass001.A0K(), "enable_event_chat");
                            C06T.A00(c06tA0Q, str, "link_existing_chat_id");
                            AbstractC22354AkF.A1B(c06tA0Q, ezi, "event_chat");
                            AbstractC272018e.A05(99536);
                            C34236GEc.A00(fbUserSession, ezi, dle, nearbyPlace, str3);
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O("uiModel");
        throw C0RU.createAndThrow();
    }
}
