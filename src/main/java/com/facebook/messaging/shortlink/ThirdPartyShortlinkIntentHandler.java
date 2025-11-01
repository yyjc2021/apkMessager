package com.facebook.messaging.shortlink;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Locale;
import p000X.AbstractC76803hP;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1FJ;
import p000X.C272118f;
import p000X.C2AH;
import p000X.C34781ei;
import p000X.C35934H7y;
import p000X.C51S;
import p000X.C83493uC;
import p000X.ECI;
import p000X.EnumC28021Bz;
import p000X.GCX;
import p000X.InterfaceC76673fl;

/* loaded from: classes7.dex */
public final class ThirdPartyShortlinkIntentHandler {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public InterfaceC76673fl A0H;

    public static ListenableFuture A00(Context context, Intent intent, FbUserSession fbUserSession, ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler, C83493uC c83493uC, String str) {
        Preconditions.checkNotNull(intent.getData());
        List<String> pathSegments = intent.getData().getPathSegments();
        if (pathSegments.isEmpty() || !str.equals(((String) C18N.A0p(pathSegments)).toLowerCase(Locale.US))) {
            return null;
        }
        if (pathSegments.size() == 1) {
            return c83493uC.A09(context, intent);
        }
        String str2 = pathSegments.get(1);
        C0M4 c0m4 = thirdPartyShortlinkIntentHandler.A0F;
        C2AH c2ahA01 = ((GCX) c0m4.get()).A01(fbUserSession, str2);
        if (c2ahA01 == null) {
            return GCX.A00(c0m4);
        }
        return ECI.A0n(thirdPartyShortlinkIntentHandler.A0E, new C35934H7y(context, intent, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, str2, 1), c2ahA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A01(Context context, FbUserSession fbUserSession, ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler, C83493uC c83493uC, String str) {
        boolean z;
        if (str != null) {
            C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321052380120236L)) {
                try {
                    Long.parseLong(str);
                    ThreadKey threadKeyA01 = ((C51S) thirdPartyShortlinkIntentHandler.A0D.get()).A01(Long.parseLong(str));
                    if (threadKeyA01 != null) {
                        Intent intentA03 = AbstractC76803hP.A03();
                        intentA03.putExtra("modify_backstack_override", false);
                        if (c34781ei.A1M(fbUserSession, threadKeyA01, false)) {
                            z = C18N.A1X(C1CO.A08(), 36325471885154824L);
                        }
                        if (z) {
                            intentA03.putExtra("extra_thread_view_source", EnumC28021Bz.A2l);
                            return c83493uC.A0D(context, intentA03, threadKeyA01, null);
                        }
                        intentA03.putExtra("extra_thread_view_source", EnumC28021Bz.A1n);
                        return c83493uC.A0C(context, intentA03, threadKeyA01);
                    }
                } catch (NumberFormatException unused) {
                    C18960nH.A0E("ThirdPartyShortlinkIntentHandler", "thread Id is not valid");
                    return new C1FJ(false);
                }
            }
        }
        return new C1FJ(false);
    }
}
