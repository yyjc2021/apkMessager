package com.facebook.msys.mci;

import java.util.List;
import java.util.Map;
import p000X.C0RU;
import p000X.C113785Vk;
import p000X.C1RM;
import p000X.C1US;

/* loaded from: classes2.dex */
public class TransportAgnosticLogging {
    static {
        C1US.A00();
    }

    public static native void logTalEventInNative(PrivacyContext privacyContext, String str, long j, int i, boolean z, int i2, Object[] objArr);

    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void logTalEventToPipe(PrivacyContext privacyContext, int i, boolean z, int i2, Object[] objArr, C113785Vk[] c113785VkArr) {
        boolean z2;
        boolean z3;
        boolean z4;
        int transportSubscriberSchemaNative = PrivacyContextSubscriberRouting.getTransportSubscriberSchemaNative(privacyContext);
        C113785Vk c113785Vk = c113785VkArr[0];
        if (c113785Vk.A00 == transportSubscriberSchemaNative) {
            for (int i3 = 0; i3 < i2; i3++) {
                objArr[(i3 * 4) + 1] = Long.valueOf(c113785Vk.A03[i3]);
            }
            String str = c113785Vk.A02;
            long j = c113785Vk.A01;
            if (privacyContext == null) {
                C1RM.A00(privacyContext);
            } else {
                if (objArr.length == i2 * 4) {
                    for (int i4 = 0; i4 < i2; i4++) {
                        int i5 = i4 * 4;
                        boolean z5 = objArr[i5] instanceof Integer;
                        if (z5 && ((z5 = objArr[i5 + 1] instanceof Long)) && ((z5 = objArr[i5 + 2] instanceof Byte))) {
                            int iIntValue = ((Number) objArr[i5]).intValue();
                            Object obj = objArr[i5 + 3];
                            if (iIntValue == 2) {
                                z4 = obj instanceof Boolean;
                            } else {
                                if (iIntValue == 24) {
                                    z2 = obj instanceof Boolean;
                                } else if (iIntValue == 4 || iIntValue == 3) {
                                    z2 = obj instanceof String;
                                } else if (iIntValue == 1) {
                                    z4 = obj instanceof Double;
                                } else if (iIntValue == 23) {
                                    z2 = obj instanceof Double;
                                } else if (iIntValue == 0) {
                                    z4 = obj instanceof Long;
                                } else if (iIntValue == 22) {
                                    z2 = obj instanceof Long;
                                } else if (iIntValue == 7 || iIntValue == 6 || iIntValue == 5 || iIntValue == 8 || iIntValue == 9 || iIntValue == 12 || iIntValue == 11 || iIntValue == 10 || iIntValue == 13) {
                                    z2 = obj instanceof List;
                                } else if (iIntValue == 14 || iIntValue == 16 || iIntValue == 15 || iIntValue == 17 || iIntValue == 18 || iIntValue == 20 || iIntValue == 19) {
                                    z3 = true;
                                    C1RM.A01(z3);
                                    z2 = obj instanceof Map;
                                } else {
                                    z3 = false;
                                    if (iIntValue == 21) {
                                    }
                                    C1RM.A01(z3);
                                    z2 = obj instanceof Map;
                                }
                                if (!z2 && obj != null) {
                                    C1RM.A01(false);
                                }
                            }
                            if (!z4 || obj == null) {
                                C1RM.A01(false);
                            }
                        } else {
                            C1RM.A01(z5);
                        }
                    }
                    Stats.enter(232, false);
                    logTalEventInNative(privacyContext, str, j, 0, false, i2, objArr);
                    return;
                }
                C1RM.A01(false);
            }
            throw C0RU.createAndThrow();
        }
    }
}
