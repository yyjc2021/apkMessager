package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.BitSet;

/* renamed from: X.2Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53452Zv {
    public static C869842v A00(FbUserSession fbUserSession, C41681s6 c41681s6, EnumC53392Zp enumC53392Zp, float f, float f2, float f3, float f4, int i, boolean z) {
        int iRound;
        int iRound2;
        if (i == 0 && enumC53392Zp != EnumC53392Zp.A02 && enumC53392Zp != EnumC53392Zp.A03) {
            return null;
        }
        if (z) {
            double d = f / 2.0f;
            float fA00 = AbstractC53552a5.A00((f2 / 2.0f) + f3, d, d);
            iRound = Math.round(AbstractC53522a2.A00() + fA00);
            iRound2 = Math.round(360.0f - (fA00 * 2.0f));
        } else {
            iRound = 0;
            iRound2 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        C869942w c869942w = new C869942w(c41681s6, new C869842v());
        C869842v c869842v = c869942w.A01;
        c869842v.A05 = fbUserSession;
        BitSet bitSet = c869942w.A02;
        bitSet.set(0);
        c869842v.A06 = enumC53392Zp;
        c869842v.A01 = i;
        C41731sB c41731sB = ((AbstractC88894Cm) c869942w).A02;
        c869842v.A02 = c41731sB.A01(f4);
        c869842v.A00 = c41731sB.A01(f);
        c869842v.A03 = iRound;
        c869842v.A04 = iRound2;
        c869942w.A25(C2GD.ABSOLUTE);
        c869942w.A1v(AnonymousClass277.LEFT, 0.0f);
        c869942w.A1v(AnonymousClass277.TOP, 0.0f);
        AbstractC88894Cm.A05(bitSet, c869942w.A03, 1);
        if (!AnonymousClass050.isZeroAlphaLoggingEnabled) {
            return c869842v;
        }
        c869942w.A0D();
        return c869842v;
    }
}
