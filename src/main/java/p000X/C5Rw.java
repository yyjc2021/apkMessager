package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5Rw */
/* loaded from: classes4.dex */
public final class C5Rw {
    public final C0M4 A00 = C273518x.A00(65727);
    public final C1Ae A01;
    public final C113075Rx A02;

    public C5Rw(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A02 = (C113075Rx) AbstractC272018e.A09(c1Ae.A00.A00, 99299);
    }

    public static final C113085Ry A00(Lifecycle lifecycle, CallerContext callerContext, C5Rw c5Rw, ThreadKey threadKey) {
        return A01(lifecycle, callerContext, c5Rw, threadKey, false, false);
    }

    public static final C113085Ry A01(Lifecycle lifecycle, CallerContext callerContext, C5Rw c5Rw, ThreadKey threadKey, boolean z, boolean z2) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(callerContext, 5);
        InterfaceC76673fl interfaceC76673fl = c5Rw.A01.A00.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C24750yX.A0G(fbUserSessionA06, 6);
        C24750yX.A0G(context, 7);
        return new C113085Ry(context, lifecycle, fbUserSessionA06, callerContext, c5Rw.A00, c5Rw.A02, threadKey, 4, z, z2);
    }

    public final C113085Ry A02(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C24750yX.A0G(fbUserSessionA06, 1);
        C24750yX.A0G(context, 2);
        return new C113085Ry(context, null, fbUserSessionA06, null, this.A00, this.A02, threadKey, 500, false, false);
    }
}
