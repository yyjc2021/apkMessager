package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.G3i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34072G3i {
    public FbUserSession A00;
    public C4H2 A01;
    public MontageFbStoriesEditorLauncherImpl A02;
    public C1YE A03;
    public Object A04;

    public static boolean A00(C34072G3i c34072G3i) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34072G3i.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34072G3i.A03;
            c1ye.A02(AbstractC36434HSp.A00(50));
            try {
                try {
                    C4H2 c4h2 = c34072G3i.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.montage.composer.plugins.fbstorieseditor.MontageFbStoriesEditorKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRW.A00;
                        if (i2 != i || (bool = FRW.A01) == null) {
                            if (FRW.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorKillSwitch");
                                try {
                                    try {
                                        FRW.A01 = Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A08(), 2342157790927921977L));
                                        FRW.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FRW.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c34072G3i.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl = new MontageFbStoriesEditorLauncherImpl();
                        montageFbStoriesEditorLauncherImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34072G3i.A02 = montageFbStoriesEditorLauncherImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34072G3i.A04 = obj;
                } catch (Exception e2) {
                    c34072G3i.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34072G3i.A04 != C1Y5.A03;
    }
}
