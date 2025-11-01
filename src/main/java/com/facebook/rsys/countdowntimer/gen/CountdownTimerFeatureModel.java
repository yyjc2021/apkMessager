package com.facebook.rsys.countdowntimer.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.HashSet;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CountdownTimerFeatureModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(11);
    public static long sMcfTypeId;
    public final CountdownTimerModel activeTimer;
    public final boolean canViewerConfigureCountdownTimer;
    public final boolean isCountdownTimerFeatureEnabled;
    public final boolean needSyncActiveTimer;
    public final HashSet participantActionCapabilities;

    public CountdownTimerFeatureModel(CountdownTimerModel countdownTimerModel, boolean z, boolean z2, HashSet hashSet, boolean z3) {
        AbstractC165627oS.A1S(Boolean.valueOf(z), z2);
        AbstractC165627oS.A1S(hashSet, z3);
        this.activeTimer = countdownTimerModel;
        this.isCountdownTimerFeatureEnabled = z;
        this.canViewerConfigureCountdownTimer = z2;
        this.participantActionCapabilities = hashSet;
        this.needSyncActiveTimer = z3;
    }

    public static native CountdownTimerFeatureModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CountdownTimerFeatureModel) {
                CountdownTimerFeatureModel countdownTimerFeatureModel = (CountdownTimerFeatureModel) obj;
                CountdownTimerModel countdownTimerModel = this.activeTimer;
                CountdownTimerModel countdownTimerModel2 = countdownTimerFeatureModel.activeTimer;
                if (countdownTimerModel != null ? countdownTimerModel.equals(countdownTimerModel2) : countdownTimerModel2 == null) {
                    if (this.isCountdownTimerFeatureEnabled != countdownTimerFeatureModel.isCountdownTimerFeatureEnabled || this.canViewerConfigureCountdownTimer != countdownTimerFeatureModel.canViewerConfigureCountdownTimer || !this.participantActionCapabilities.equals(countdownTimerFeatureModel.participantActionCapabilities) || this.needSyncActiveTimer != countdownTimerFeatureModel.needSyncActiveTimer) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.participantActionCapabilities, (((((527 + AnonymousClass001.A00(this.activeTimer)) * 31) + (this.isCountdownTimerFeatureEnabled ? 1 : 0)) * 31) + (this.canViewerConfigureCountdownTimer ? 1 : 0)) * 31) + (this.needSyncActiveTimer ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CountdownTimerFeatureModel{activeTimer=");
        sbA0k.append(this.activeTimer);
        sbA0k.append(",isCountdownTimerFeatureEnabled=");
        sbA0k.append(this.isCountdownTimerFeatureEnabled);
        sbA0k.append(",canViewerConfigureCountdownTimer=");
        sbA0k.append(this.canViewerConfigureCountdownTimer);
        sbA0k.append(",participantActionCapabilities=");
        sbA0k.append(this.participantActionCapabilities);
        sbA0k.append(",needSyncActiveTimer=");
        return AbstractC165647oU.A0c(sbA0k, this.needSyncActiveTimer);
    }
}
