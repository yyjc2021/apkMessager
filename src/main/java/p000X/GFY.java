package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GFY {
    public static final AnonymousClass273 A00(FbUserSession fbUserSession, C41681s6 c41681s6, C31275Ejv c31275Ejv, MigColorScheme migColorScheme, UserKey userKey, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        float f;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2V();
        if (z5) {
            f = 26.0f;
        } else {
            f = 82.0f;
            if (AbstractC22358AkJ.A04(c41681s6.A0C) == 2) {
                f = 2.0f;
            }
        }
        anonymousClass273A00.A0s(f);
        C32001ExN c32001ExN = new C32001ExN();
        C31853EuS c31853EuS = new C31853EuS(c32001ExN, c41681s6, 0, 0);
        c31853EuS.A03 = new String[]{"colorScheme", "creatorKey", "emoji", "fbUserSession", "isE2eeEncrypted", "isIncomingCall", "isRinging", "shouldShowProfilePic", "subtitle", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        c31853EuS.A02 = bitSetA1D;
        c31853EuS.A01 = c32001ExN;
        c31853EuS.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32001ExN.A01 = fbUserSession;
        bitSetA1D.set(3);
        c32001ExN.A05 = str;
        bitSetA1D.set(2);
        c32001ExN.A04 = userKey;
        bitSetA1D.set(1);
        c32001ExN.A07 = str2;
        bitSetA1D.set(9);
        c32001ExN.A06 = str3;
        bitSetA1D.set(8);
        c32001ExN.A0D = z;
        bitSetA1D.set(7);
        c32001ExN.A0C = z2 || z6;
        bitSetA1D.set(6);
        bitSetA1D.set(5);
        c32001ExN.A09 = z5;
        c32001ExN.A0B = z3;
        c32001ExN.A08 = z7;
        bitSetA1D.set(4);
        c32001ExN.A03 = migColorScheme;
        bitSetA1D.set(0);
        c32001ExN.A0A = z4;
        c32001ExN.A00 = i;
        c32001ExN.A02 = c31275Ejv;
        anonymousClass273A00.A2O(c31853EuS);
        return anonymousClass273A00;
    }

    public static final C31852EuR A01(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC36379HQe interfaceC36379HQe, C34175GAv c34175GAv, S2B s2b, S2B s2b2, S2B s2b3, MigColorScheme migColorScheme, String str, boolean z, boolean z2) {
        C32021Exh c32021Exh = new C32021Exh();
        C31852EuR c31852EuR = new C31852EuR(c32021Exh, c41681s6, 0, 0);
        c31852EuR.A03 = new String[]{"backClickedListener", "cameraFacing", "colorScheme", "fbUserSession", "headerTitle", "isBackButtonEnabled", "isEndCallStyleEnabled", "isLocalVideoOn", "leaveClickedListener", "showVideoControls"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        c31852EuR.A02 = bitSetA1D;
        c31852EuR.A01 = c32021Exh;
        c31852EuR.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32021Exh.A00 = fbUserSession;
        bitSetA1D.set(3);
        c32021Exh.A0B = interfaceC36379HQe.BYq();
        bitSetA1D.set(7);
        c32021Exh.A01 = interfaceC36379HQe.Adb();
        bitSetA1D.set(1);
        c32021Exh.A02 = interfaceC36379HQe.Aai();
        c32021Exh.A08 = str;
        bitSetA1D.set(4);
        c32021Exh.A0D = interfaceC36379HQe.BE9();
        bitSetA1D.set(9);
        c32021Exh.A04 = s2b;
        bitSetA1D.set(0);
        c32021Exh.A03 = c34175GAv;
        c32021Exh.A05 = s2b2;
        bitSetA1D.set(8);
        c32021Exh.A06 = s2b3;
        c32021Exh.A07 = migColorScheme;
        bitSetA1D.set(2);
        c32021Exh.A0C = z;
        c32021Exh.A0A = z2;
        bitSetA1D.set(6);
        c32021Exh.A09 = true;
        bitSetA1D.set(5);
        return c31852EuR;
    }
}
