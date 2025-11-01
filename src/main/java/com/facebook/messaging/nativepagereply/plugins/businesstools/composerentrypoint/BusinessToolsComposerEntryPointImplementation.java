package com.facebook.messaging.nativepagereply.plugins.businesstools.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2N6;
import p000X.C92454Ub;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class BusinessToolsComposerEntryPointImplementation {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final FbUserSession A03;

    @NeverInline
    public BusinessToolsComposerEntryPointImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A01 = C273518x.A00(66068);
        this.A02 = C273318u.A00(67437);
        this.A00 = C273318u.A00(67329);
    }

    public static final boolean A00(Context context, EBB ebb, int i) {
        Integer num = C0RG.A1O;
        C2N6.A07(num, "nuxType");
        String string = context.getString(i);
        C2N6.A07(string, "title");
        Integer num2 = C0RG.A00;
        C2N6.A07(num2, "tooltipStyle");
        return ebb.Bje(new C92454Ub(null, num, num2, "business_tools", string, 0));
    }
}
