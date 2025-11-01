package com.facebook.messaging.threadview.plugins.defaults.weburl;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC10760Rg;
import p000X.AbstractC187008qz;
import p000X.AnonymousClass016;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C56332fO;
import p000X.EMG;
import p000X.EMH;
import p000X.EMI;
import p000X.EMJ;

/* loaded from: classes7.dex */
public final class AdminMessageWebUrlHandler {
    public final Context A00;
    public final FbUserSession A01;
    public final AdminMessageCta A02;
    public final String A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public AdminMessageWebUrlHandler(Context context, FbUserSession fbUserSession, AdminMessageCta adminMessageCta, String str) {
        C18Q.A0W(context, fbUserSession, adminMessageCta);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = adminMessageCta;
        this.A03 = str;
        Integer num = C0RG.A0C;
        this.A05 = AnonymousClass016.A00(num, EMG.A00);
        this.A06 = AnonymousClass016.A00(num, EMI.A00);
        this.A04 = AnonymousClass016.A00(num, EMH.A00);
        this.A07 = AnonymousClass016.A00(num, EMJ.A00);
    }

    public static final void A00(String str, Uri uri) {
        C56332fO c56332fOA03 = C56332fO.A03(AbstractC187008qz.A00());
        if (C0JZ.A00(c56332fOA03)) {
            c56332fOA03.A0C("sanitized_url", AbstractC10760Rg.A0k(uri.getScheme(), "://", uri.getHost()));
            c56332fOA03.A0C(Property.SYMBOL_Z_ORDER_SOURCE, AbstractC10760Rg.A0a("AdminMessageWebUrlHandler.getAdminMessageWithLinkViewModel;", str, ';'));
            c56332fOA03.Beo();
        }
    }

    public static final boolean A01(Uri uri) {
        return C24750yX.areEqual(uri.getScheme(), "fb-messenger") || C24750yX.areEqual(uri.getScheme(), "fb-messenger-secure") || C24750yX.areEqual(uri.getScheme(), "fb-messenger-sametask");
    }
}
