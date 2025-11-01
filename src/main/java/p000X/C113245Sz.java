package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.5Sz */
/* loaded from: classes4.dex */
public final class C113245Sz {
    /* JADX WARN: Removed duplicated region for block: B:29:0x000b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(EnumC52332Tp enumC52332Tp, ThreadKey threadKey, Capabilities capabilities, Boolean bool) {
        boolean z;
        boolean z2;
        if (threadKey != null) {
            z = threadKey.A1H();
        }
        if (capabilities == null || !capabilities.A00(139)) {
            z2 = false;
        } else {
            z2 = true;
            if (!capabilities.A00(156)) {
            }
        }
        if (enumC52332Tp == EnumC52332Tp.A07) {
            if (z2 || C18O.A1Y(bool, false)) {
                return true;
            }
        } else if (z && z2) {
            return true;
        }
        return false;
    }
}
