package com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.inproductcontrolrows;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.C35533Gtw;
import p000X.ECG;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.H9Y;
import p000X.ViewOnClickListenerC34484GaH;

/* loaded from: classes7.dex */
public final class MessengerThreadSettingsInProductControlRows {
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, ThreadKey threadKey, String str, String str2) {
        GS9 gs9A00 = GS9.A00();
        gs9A00.A05(str);
        gs9A00.A02 = FND.A1P;
        gs9A00.A00 = AbstractC165607oQ.A06(MessengerThreadSettingsInProductControlRows.class) + str.hashCode();
        gs9A00.A05 = new GL2(null, null, enumC34131dQ, null, null);
        return C35533Gtw.A00(new ViewOnClickListenerC34484GaH(context, fbUserSession, threadKey, str2, 0), gs9A00);
    }

    public static final void A01(Context context) {
        AbstractC165627oS.A0N().A06(new H9Y(ECG.A0O(context)));
    }
}
