package com.facebook.livequery.auxiliary;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C19p;
import p000X.C1Ae;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30851Pw;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class LiveQueryClientInfo {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(LiveQueryClientInfo.class, "viewerContextManager", "getViewerContextManager()Lcom/facebook/auth/viewercontext/ViewerContextManager;"), new C072509z(LiveQueryClientInfo.class, "uniqueIdForDeviceHolder", "getUniqueIdForDeviceHolder()Lcom/facebook/device_id/UniqueIdForDeviceHolder;")};
    public C1Ae kinjector;
    public C273418w uniqueIdForDeviceHolder$delegate;
    public C273418w viewerContextManager$delegate;

    private final ViewerContext getViewerContext() {
        ViewerContext viewerContextB40 = ((InterfaceC90234Iy) this.viewerContextManager$delegate.A00.get()).B40();
        if (viewerContextB40 != null) {
            return viewerContextB40;
        }
        if (C24750yX.areEqual(((InterfaceC90234Iy) this.viewerContextManager$delegate.A00.get()).Ax1(), ViewerContext.A01)) {
            return null;
        }
        return ((InterfaceC90234Iy) this.viewerContextManager$delegate.A00.get()).Ax1();
    }

    public final String accessToken() {
        ViewerContext viewerContext = getViewerContext();
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (viewerContext == null || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314661452915347L)) {
            return null;
        }
        return viewerContext.mAuthToken;
    }

    public final String deviceId() {
        return ((C30851Pw) C273418w.A0D(this.uniqueIdForDeviceHolder$delegate)).A03();
    }

    public final String userAgent() {
        return (String) AbstractC93744aC.A0f(this.kinjector, 98450);
    }

    public final String userId() {
        ViewerContext viewerContext = getViewerContext();
        if (viewerContext == null) {
            return null;
        }
        return viewerContext.mUserId;
    }
}
