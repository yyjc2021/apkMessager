package com.facebook.businessintegrity.cloakingdetection.browserresourceextractor.logging;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC36436HSr;
import p000X.AnonymousClass001;
import p000X.C0M4;

/* loaded from: classes9.dex */
public final class CloakingDetectionFeaturesLogger {
    public final C0M4 A00 = AbstractC36436HSr.A0Y();
    public final C0M4 A01 = AbstractC36436HSr.A0X();

    public static final CloakingDetectionFeaturesLogger A00() {
        return new CloakingDetectionFeaturesLogger();
    }

    public static ArrayList A01(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(Double.valueOf(new BigDecimal(((Number) it.next()).doubleValue()).setScale(4, RoundingMode.DOWN).doubleValue()));
        }
        return arrayListA0t;
    }
}
