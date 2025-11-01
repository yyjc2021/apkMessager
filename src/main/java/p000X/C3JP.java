package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.3JP */
/* loaded from: classes2.dex */
public final class C3JP {
    public FbUserSession A00;
    public C0M4 A01;
    public C68483Ah A02;

    public static final C3JP A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C3JP c3jp = new C3JP();
        c3jp.A00 = fbUserSession;
        Integer num = C1C7.A00;
        c3jp.A01 = new C29931Lm(fbUserSession, 100323);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3jp;
    }

    public C68483Ah A01() {
        C68483Ah c68483Ah = this.A02;
        if (c68483Ah != null) {
            return c68483Ah;
        }
        C33689Ftr c33689Ftr = (C33689Ftr) C1Y5.A00("com_facebook_messaging_virtualfolders_plugins_interfaces_webservicehandler_VirtualFolderWebServiceHandlerSpec", "All", new Object[]{this.A00, FbInjector.A00(), this.A01.get()});
        C68483Ah c68483Ah2 = new C68483Ah();
        c68483Ah2.A00 = c33689Ftr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c68483Ah2;
        return c68483Ah2;
    }
}
