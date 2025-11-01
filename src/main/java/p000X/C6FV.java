package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.admin.plugins.actiongetter.pollcreation.PollCreationAdminMessageAction;
import com.facebook.messaging.msys.thread.admin.plugins.actiongetter.pollupdate.PollUpdateAdminMessageAction;
import com.facebook.messaging.msys.thread.admin.plugins.actiongetter.sharedalbums.SharedAlbumAdditionAction;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6FV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FV {
    public SharedAlbumAdditionAction A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public PollCreationAdminMessageAction A0P;
    public PollUpdateAdminMessageAction A0Q;
    public Object A0R;
    public Object A0S;
    public final FbUserSession A0T;
    public final C4H2 A0U = C1Y9.A02;
    public final C1YE A0V = C1YE.A01;

    public C6FV(FbUserSession fbUserSession) {
        this.A0T = fbUserSession;
    }

    public static boolean A00(C6FV c6fv) {
        Object obj;
        if (c6fv.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c6fv.A0V;
            c1ye.A02("messaging.msys.thread.admin.actiongetter.pollcreation.PollCreationAdminMessageAction");
            try {
                try {
                    if (A02(c6fv, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c6fv.A0T;
                        C24750yX.A0G(fbUserSession, 1);
                        PollCreationAdminMessageAction pollCreationAdminMessageAction = new PollCreationAdminMessageAction();
                        pollCreationAdminMessageAction.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c6fv.A0P = pollCreationAdminMessageAction;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6fv.A0R = obj;
                } catch (Exception e) {
                    c6fv.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c6fv.A0R != C1Y5.A03;
    }

    public static boolean A01(C6FV c6fv) {
        Object obj;
        if (c6fv.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c6fv.A0V;
            c1ye.A02("messaging.msys.thread.admin.actiongetter.pollupdate.PollUpdateAdminMessageAction");
            try {
                try {
                    if (A02(c6fv, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c6fv.A0T;
                        C24750yX.A0G(fbUserSession, 1);
                        PollUpdateAdminMessageAction pollUpdateAdminMessageAction = new PollUpdateAdminMessageAction();
                        pollUpdateAdminMessageAction.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c6fv.A0Q = pollUpdateAdminMessageAction;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6fv.A0S = obj;
                } catch (Exception e) {
                    c6fv.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c6fv.A0S != C1Y5.A03;
    }

    public static boolean A02(C6FV c6fv, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c6fv.A0U.BZU("com.facebook.messaging.msys.thread.admin.plugins.actiongetter.MsysThreadAdminActiongetterKillSwitch");
        return (boolBZU != null || (C6FW.A00 == (i = C1Y5.A00) && (boolBZU = C6FW.A01) != null)) ? boolBZU.booleanValue() : C6FW.A01(c1ye, atomicInteger, i);
    }
}
