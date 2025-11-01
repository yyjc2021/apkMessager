package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.RQj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54858RQj implements Runnable {
    public static final String __redex_internal_original_name = "FbMobileConfigInitTests$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C99834lM A01;

    public RunnableC54858RQj(FbUserSession fbUserSession, C99834lM c99834lM) {
        this.A01 = c99834lM;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        mobileConfigUnsafeContext.AxI(36599645417247831L);
        mobileConfigUnsafeContext.AxI(36599649712215128L);
        mobileConfigUnsafeContext.AxI(36599654007182425L);
        mobileConfigUnsafeContext.AxI(36599658302149722L);
        mobileConfigUnsafeContext.AkJ(37156492222202166L);
        mobileConfigUnsafeContext.AkJ(37156243114164490L);
        mobileConfigUnsafeContext.AkJ(37156522286973240L);
        mobileConfigUnsafeContext.AkJ(37156530876907833L);
        mobileConfigUnsafeContext.AkJ(37156539466842426L);
        if (Math.random() < 0.5d) {
            mobileConfigUnsafeContext.AkJ(37156496517169463L);
        }
    }
}
