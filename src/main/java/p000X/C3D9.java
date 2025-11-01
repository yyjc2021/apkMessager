package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3D9, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3D9 {
    @NeverInline
    public static final FbUserSessionImpl A00(ViewerContext viewerContext, ViewerContext viewerContext2) {
        String str;
        C24750yX.A0I(viewerContext, viewerContext2);
        String str2 = viewerContext.mUserId;
        if (viewerContext2.mUserId == null) {
            AbstractC056702i.A00();
        }
        if (str2 != null && (str = viewerContext2.mUserId) != null) {
            return new FbUserSessionImpl(str2, str2, str);
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
