package com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.traveldrawerfolder;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUIConfigModel;
import p000X.AbstractC10200Or;
import p000X.AbstractC76803hP;
import p000X.C273318u;
import p000X.C32911Fee;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class TravelFolderClickHandlerImplementation {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;

    public static final boolean A00(Context context, TravelFolderClickHandlerImplementation travelFolderClickHandlerImplementation, String str) {
        C32911Fee c32911Fee = (C32911Fee) C273318u.A05(context, 100013);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("share_link_url", str);
        intentA03.putExtra("ShareType", "ShareType.urlShare");
        BroadcastFlowUIConfigModel broadcastFlowUIConfigModel = new BroadcastFlowUIConfigModel();
        broadcastFlowUIConfigModel.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        intentA03.putExtra("extra_config_ui_model", broadcastFlowUIConfigModel);
        return AbstractC10200Or.A09(context, c32911Fee.A00(context, intentA03, travelFolderClickHandlerImplementation.A01, false));
    }
}
