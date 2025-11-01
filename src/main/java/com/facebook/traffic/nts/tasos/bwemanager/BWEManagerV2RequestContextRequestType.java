package com.facebook.traffic.nts.tasos.bwemanager;

import p000X.AbstractC10760Rg;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class BWEManagerV2RequestContextRequestType {
    public static final int FNFStitchTuning = 2;
    public static final BWEManagerV2RequestContextRequestType INSTANCE = new BWEManagerV2RequestContextRequestType();
    public static final int Live = 0;
    public static final int VoD = 1;

    public final int fromName(String str) {
        C24750yX.A0G(str, 0);
        int iHashCode = str.hashCode();
        if (iHashCode != 86155) {
            if (iHashCode != 2368780) {
                if (iHashCode == 844720740 && str.equals("FNFStitchTuning")) {
                    return 2;
                }
            } else if (str.equals("Live")) {
                return 0;
            }
        } else if (str.equals("VoD")) {
            return 1;
        }
        throw AbstractC10760Rg.A04("Invalid value: ", str);
    }

    public final String getName(int i) {
        if (i == 0) {
            return "Live";
        }
        if (i == 1) {
            return "VoD";
        }
        if (i == 2) {
            return "FNFStitchTuning";
        }
        throw AbstractC10760Rg.A03("Invalid value: ", i);
    }
}
