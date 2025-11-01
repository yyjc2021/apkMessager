package com.mapbox.android.accounts.p125v1;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.security.SecureRandom;
import java.util.UUID;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.MDp;

/* loaded from: classes10.dex */
public class MapboxAccounts {
    public static final String SKU_ID_MAPS_MAUS = "00";
    public static final String SKU_ID_NAVIGATION_MAUS = "02";
    public static final String SKU_ID_NAVIGATION_TRIPS = "03";

    public static String A00(long j) {
        String string = Long.toString(j, 36);
        int length = string.length();
        return length > 8 ? string.substring(length - 8) : length < 8 ? String.format(AbstractC10760Rg.A0i("%1$", MDp.__redex_internal_original_name, 8), string).replace(" ", ConstantsKt.CAMERA_ID_FRONT) : string;
    }

    public static String A01(Object[] objArr) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        boolean z = true;
        for (Object obj : objArr) {
            if (z) {
                z = false;
            } else {
                sbA0k.append((CharSequence) "");
            }
            sbA0k.append(obj);
        }
        return sbA0k.toString();
    }

    public static long getNow() {
        return System.currentTimeMillis();
    }

    public static String obtainEndUserId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static String obtainMapsSkuUserToken(String str) {
        return A01(new String[]{ConstantsKt.CAMERA_ID_BACK, SKU_ID_MAPS_MAUS, A00(System.currentTimeMillis()), str});
    }

    public static String obtainNavigationSkuSessionToken() {
        char[] charArray = C18M.A00(662).toCharArray();
        char[] cArr = new char[10];
        SecureRandom secureRandom = new SecureRandom();
        int i = 0;
        do {
            cArr[i] = charArray[secureRandom.nextInt(charArray.length)];
            i++;
        } while (i < 10);
        return A01(new String[]{ConstantsKt.CAMERA_ID_BACK, SKU_ID_NAVIGATION_TRIPS, new String(cArr)});
    }

    public static String obtainNavigationSkuUserToken(String str) {
        return A01(new String[]{ConstantsKt.CAMERA_ID_BACK, SKU_ID_NAVIGATION_MAUS, A00(System.currentTimeMillis()), str});
    }
}
