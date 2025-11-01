package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DRN implements UBW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ BusinessInboxPlacedOrder A02;
    public final /* synthetic */ CuY A03;
    public final /* synthetic */ InterfaceC90164Io A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Function0 A07;

    public DRN(Context context, FbUserSession fbUserSession, BusinessInboxPlacedOrder businessInboxPlacedOrder, CuY cuY, InterfaceC90164Io interfaceC90164Io, String str, String str2, Function0 function0) {
        this.A07 = function0;
        this.A04 = interfaceC90164Io;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = cuY;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = businessInboxPlacedOrder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.UBW
    public final void onClick(View view) {
        FbUserSession fbUserSession;
        Context context;
        GTB gtbA0W;
        Uri uriA0A;
        ZonePolicy zonePolicy;
        Function0 function0 = this.A07;
        if (function0 != null) {
            function0.invoke();
        }
        boolean zA1X = C18N.A1X(this.A04, 36318535513028536L);
        if (C24750yX.areEqual(this.A05, "ORDER_URL")) {
            String str = this.A06;
            if (str != null) {
                fbUserSession = this.A01;
                context = this.A00;
                gtbA0W = AbstractC22359AkK.A0W();
                zonePolicy = null;
                try {
                    uriA0A = C0C4.A04(str);
                    if (uriA0A != null) {
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                throw AnonymousClass001.A0O();
            }
            return;
        }
        if (zA1X) {
            Context context2 = this.A00;
            BusinessInboxPlacedOrder businessInboxPlacedOrder = this.A02;
            HXU.A00(context2);
            C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            mapA0w.put("order_id", Long.valueOf(AbstractC93734aB.A09(businessInboxPlacedOrder.A03)));
            bitSetA1D.set(0);
            if (bitSetA1D.nextClearBit(0) < 1) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            HashMap mapA01 = C3K5.A01(mapA0w);
            String strA00 = AbstractC165597oP.A00(154);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            HashMap mapA0w4 = AnonymousClass001.A0w();
            mapA0w4.putAll(mapA0w3);
            L7Y.A02(context2, c49946O5f, strA00, arrayListA0t, mapA0w4, mapA0w2, mapA01);
            return;
        }
        fbUserSession = this.A01;
        context = this.A00;
        BusinessInboxPlacedOrder businessInboxPlacedOrder2 = this.A02;
        gtbA0W = AbstractC22359AkK.A0W();
        uriA0A = AbstractC22356AkH.A0A(new Uri.Builder().scheme("https").authority("m.facebook.com").path("/mcom_uot/"), "target_id", businessInboxPlacedOrder2.A03);
        zonePolicy = null;
        String str2 = zonePolicy;
        String str3 = zonePolicy;
        gtbA0W.A0E(context, uriA0A, fbUserSession, new MessengerInAppBrowserLaunchParam(zonePolicy, EnumC93794aH.A1V, new MessengerWebViewParams(str2, str3, 1.0d, false, false, false, true, false, false, true), str2, str3, zonePolicy, zonePolicy, zonePolicy, zonePolicy, false, false));
    }
}
