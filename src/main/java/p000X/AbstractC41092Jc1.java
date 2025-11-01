package p000X;

import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;

/* renamed from: X.Jc1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41092Jc1 {
    public static final EnumC39923Ix6 A00(int i) {
        Preconditions.checkArgument(C18O.A1S(i));
        int i2 = i % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        return (i2 < 45 || i2 >= 315) ? EnumC39923Ix6.A02 : i2 < 135 ? EnumC39923Ix6.A05 : i2 < 225 ? EnumC39923Ix6.A03 : EnumC39923Ix6.A04;
    }

    public static final EnumC39923Ix6 A01(int i) {
        if (i == 0) {
            return EnumC39923Ix6.A02;
        }
        if (i == 1) {
            return EnumC39923Ix6.A04;
        }
        if (i == 2) {
            return EnumC39923Ix6.A03;
        }
        if (i == 3) {
            return EnumC39923Ix6.A05;
        }
        throw AnonymousClass001.A0L("Invalid surface constant.");
    }
}
