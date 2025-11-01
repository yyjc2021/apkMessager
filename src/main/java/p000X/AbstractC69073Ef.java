package p000X;

import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69073Ef {
    public static final int[] A00(ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(threadThemeInfo, 0);
        ImmutableList immutableList = threadThemeInfo.A0b;
        C24750yX.A0C(immutableList);
        if (immutableList.isEmpty()) {
            return new int[]{threadThemeInfo.A08};
        }
        int[] iArrA04 = threadThemeInfo.A0o ? C1TD.A04(immutableList.reverse()) : C1TD.A04(immutableList);
        C24750yX.A0C(iArrA04);
        return iArrA04;
    }
}
