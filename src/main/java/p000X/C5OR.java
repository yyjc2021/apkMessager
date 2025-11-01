package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.5OR, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5OR {
    public static final int A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        if (ThreadKey.A0c(threadKey)) {
            return ThreadKey.A0e(threadKey) ? 15 : 16;
        }
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 == C2M9.A0S) {
            return 154;
        }
        if (ThreadKey.A0l(threadKey)) {
            return 152;
        }
        if (c2m9 == C2M9.A0Q) {
            return 204;
        }
        if (ThreadKey.A0r(threadKey)) {
            return ThreadKey.A0q(threadKey) ? 1 : 2;
        }
        if (ThreadKey.A0X(threadKey)) {
            return 201;
        }
        return threadKey.A14() ? 202 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int A01(InterfaceC162797jO interfaceC162797jO) {
        C24750yX.A0G(interfaceC162797jO, 0);
        ECS ecs = (ECS) interfaceC162797jO;
        if (ecs.mResultSet.getCount() > 0) {
            return ecs.mResultSet.getInteger(0, 1);
        }
        return 0;
    }

    public static final boolean A02(int i) {
        if (A03(i)) {
            return true;
        }
        switch (i) {
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
                return true;
            default:
                return false;
        }
    }

    public static final boolean A03(int i) {
        switch (i) {
            case 18:
            case 19:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 27:
            case 28:
                return true;
            case 20:
            case 26:
            default:
                return false;
        }
    }

    public static final boolean A04(int i) {
        return 5 == i || i == 2 || i == 8 || i == 16;
    }

    public static final boolean A05(int i) {
        return 1 == i || 2 == i || 204 == i;
    }

    public static final boolean A06(int i) {
        return i == 1 || i == 2 || i == 13 || i == 15 || i == 16;
    }
}
