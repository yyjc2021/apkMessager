package p000X;

import android.R;
import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.Gia */
/* loaded from: classes7.dex */
public final class C34982Gia implements InterfaceC36335HOk {
    public final /* synthetic */ PageAccountSwitchActivity A00;

    public C34982Gia(PageAccountSwitchActivity pageAccountSwitchActivity) {
        this.A00 = pageAccountSwitchActivity;
    }

    @Override // p000X.InterfaceC36335HOk
    public void onFailure(Throwable th) {
        PageAccountSwitchActivity pageAccountSwitchActivity = this.A00;
        PageAccountSwitchActivity.A1E(pageAccountSwitchActivity, AbstractC10760Rg.A1C("Login failed. ", th));
        PageAccountSwitchActivity.A1F(pageAccountSwitchActivity, th);
    }

    @Override // p000X.InterfaceC36335HOk
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Intent intentPutExtra;
        Serializable serializable;
        N2G n2g;
        PageAccountSwitchActivity pageAccountSwitchActivity = this.A00;
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = pageAccountSwitchActivity.A06;
        if ((messengerAccountSwitchUiInfo != null ? messengerAccountSwitchUiInfo.A00() : null) != EnumC32451FKt.A02) {
            C29131Ht.A00(pageAccountSwitchActivity.A0O, C18M.A00(1484));
        }
        InterfaceC12750aj interfaceC12750aj = pageAccountSwitchActivity.A0D;
        if (interfaceC12750aj != null && (n2g = (N2G) interfaceC12750aj.get()) != null) {
            BlueServiceOperationFactory blueServiceOperationFactory = pageAccountSwitchActivity.A00;
            if (blueServiceOperationFactory == null) {
                C24750yX.A0O("blueServiceOperationFactory");
                throw C0RU.createAndThrow();
            }
            C1ER c1erA01 = C1EO.A01(C18N.A0G(), pageAccountSwitchActivity.A0J, CallerContext.A0B("PageAccountSwitchActivity"), blueServiceOperationFactory, "ensure_sync", 0, 1541405301);
            c1erA01.A0A = true;
            n2g.A01(c1erA01);
        }
        Bundle bundle = ActivityOptions.makeCustomAnimation(pageAccountSwitchActivity, 0, R.anim.fade_out).toBundle();
        Intent intentA00 = pageAccountSwitchActivity.A0R.A00();
        intentA00.putExtra(AbstractC76793hO.A00(284), true);
        C24750yX.A0G(pageAccountSwitchActivity.A0J, 0);
        HashMap mapA00 = AbstractC33010Fhl.A00(pageAccountSwitchActivity);
        if (mapA00 != null && !mapA00.isEmpty() && C18N.A1X(C1CO.A08(), 36317925627409661L)) {
            Iterator itA0t = C18O.A0t(mapA00);
            while (itA0t.hasNext()) {
                String str = (String) C18N.A0o(itA0t);
                Object obj2 = mapA00.get(str);
                if (obj2 instanceof String) {
                    intentPutExtra = intentA00.putExtra(str, AbstractC93734aB.A17(str, mapA00));
                } else {
                    if (obj2 instanceof Boolean) {
                        serializable = (Boolean) mapA00.get(str);
                    } else if (obj2 instanceof Integer) {
                        serializable = (Integer) mapA00.get(str);
                    } else if (obj2 instanceof Parcelable) {
                        intentPutExtra = intentA00.putExtra(str, (Parcelable) mapA00.get(str));
                    }
                    intentPutExtra = intentA00.putExtra(str, serializable);
                }
                C24750yX.A0F(intentPutExtra);
            }
        }
        pageAccountSwitchActivity.A0T.A06().A0K(pageAccountSwitchActivity, intentA00, bundle);
        pageAccountSwitchActivity.A0P.A0I("ACCOUNT_SWITCH_COMPLETED");
        pageAccountSwitchActivity.finishAffinity();
    }
}
