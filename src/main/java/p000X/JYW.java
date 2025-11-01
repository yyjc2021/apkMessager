package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYW {
    public C33656FtK A00;

    public static JYW A00(FbUserSession fbUserSession) {
        C33656FtK c33656FtK = (C33656FtK) C1Y5.A00("com_facebook_messaging_montage_composer_plugins_interfaces_fbstorieseditor_MontageFbStoriesEditorLauncherSpec", "All", new Object[]{fbUserSession});
        JYW jyw = new JYW();
        jyw.A00 = c33656FtK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jyw;
    }

    public boolean A01() {
        C34072G3i c34072G3i = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34072G3i.A03;
        c1ye.A05("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorLauncherSpec", "isFbStoriesEditorEnabled");
        try {
            if (!C34072G3i.A00(c34072G3i)) {
                c1ye.A00();
                return false;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.montage.composer.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl", "isFbStoriesEditorEnabled");
            try {
                try {
                    return C18N.A1V(C1DO.A0A, C1CO.A08(), 36314781711868716L);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A02(Context context) {
        C34072G3i c34072G3i = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34072G3i.A03;
        c1ye.A05("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorLauncherSpec", "isVoltronModuleLoaded");
        try {
            if (!C34072G3i.A00(c34072G3i)) {
                c1ye.A00();
                return false;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.montage.composer.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl", "isVoltronModuleLoaded");
            try {
                try {
                    C24750yX.A0G(context, 0);
                    return ((MZQ) AbstractC272018e.A07(context, 98833)).A01(((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36596256689294455L));
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(Context context, C6HV c6hv) {
        boolean z;
        C34072G3i c34072G3i = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34072G3i.A03;
        c1ye.A05("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorLauncherSpec", "isPhotoCaptureUnified");
        try {
            if (!C34072G3i.A00(c34072G3i)) {
                c1ye.A00();
                return false;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.montage.composer.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl", "isPhotoCaptureUnified");
            try {
                try {
                    MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl = c34072G3i.A02;
                    C24750yX.A0G(context, 1);
                    if (AbstractC147896v0.A0B(montageFbStoriesEditorLauncherImpl.A00, c6hv)) {
                        z = C18N.A1V(C1DO.A0A, C1CO.A08(), 36314781712851761L);
                    }
                    return z;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
