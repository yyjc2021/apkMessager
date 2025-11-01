package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC57230SjH;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ST7;
import p000X.ST8;
import p000X.STM;

/* loaded from: classes8.dex */
public final class AppLinksDeviceStatus extends C0JW {
    public final AbstractC57230SjH hinge;
    public final AbstractC57230SjH power;
    public final AbstractC57230SjH powerThrottling;
    public final UUID uuid;

    public AppLinksDeviceStatus(UUID uuid, AbstractC57230SjH abstractC57230SjH, AbstractC57230SjH abstractC57230SjH2, AbstractC57230SjH abstractC57230SjH3) {
        C24750yX.A0G(uuid, 1);
        this.uuid = uuid;
        this.hinge = abstractC57230SjH;
        this.power = abstractC57230SjH2;
        this.powerThrottling = abstractC57230SjH3;
    }

    public static /* synthetic */ AppLinksDeviceStatus copy$default(AppLinksDeviceStatus appLinksDeviceStatus, UUID uuid, AbstractC57230SjH abstractC57230SjH, AbstractC57230SjH abstractC57230SjH2, AbstractC57230SjH abstractC57230SjH3, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = appLinksDeviceStatus.uuid;
        }
        if ((i & 2) != 0) {
            abstractC57230SjH = appLinksDeviceStatus.hinge;
        }
        if ((i & 4) != 0) {
            abstractC57230SjH2 = appLinksDeviceStatus.power;
        }
        if ((i & 8) != 0) {
            abstractC57230SjH3 = appLinksDeviceStatus.powerThrottling;
        }
        C24750yX.A0G(uuid, 0);
        return new AppLinksDeviceStatus(uuid, abstractC57230SjH, abstractC57230SjH2, abstractC57230SjH3);
    }

    public final boolean allowSwitchToBTC() {
        return C24750yX.areEqual(this.hinge, ST7.A00);
    }

    public final boolean allowSwitchToWifiDirect() {
        return C24750yX.areEqual(this.power, ST8.A00) || C24750yX.areEqual(this.powerThrottling, STM.A00);
    }

    public final UUID component1() {
        return this.uuid;
    }

    public final AbstractC57230SjH component2() {
        return this.hinge;
    }

    public final AbstractC57230SjH component3() {
        return this.power;
    }

    public final AbstractC57230SjH component4() {
        return this.powerThrottling;
    }

    public final AppLinksDeviceStatus copy(UUID uuid, AbstractC57230SjH abstractC57230SjH, AbstractC57230SjH abstractC57230SjH2, AbstractC57230SjH abstractC57230SjH3) {
        C24750yX.A0G(uuid, 0);
        return new AppLinksDeviceStatus(uuid, abstractC57230SjH, abstractC57230SjH2, abstractC57230SjH3);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AppLinksDeviceStatus) {
                AppLinksDeviceStatus appLinksDeviceStatus = (AppLinksDeviceStatus) obj;
                if (!C24750yX.areEqual(this.uuid, appLinksDeviceStatus.uuid) || !C24750yX.areEqual(this.hinge, appLinksDeviceStatus.hinge) || !C24750yX.areEqual(this.power, appLinksDeviceStatus.power) || !C24750yX.areEqual(this.powerThrottling, appLinksDeviceStatus.powerThrottling)) {
                }
            }
            return false;
        }
        return true;
    }

    public final AbstractC57230SjH getHinge() {
        return this.hinge;
    }

    public final AbstractC57230SjH getPower() {
        return this.power;
    }

    public final AbstractC57230SjH getPowerThrottling() {
        return this.powerThrottling;
    }

    public final UUID getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return ((((C18N.A06(this.uuid) + AnonymousClass001.A00(this.hinge)) * 31) + AnonymousClass001.A00(this.power)) * 31) + AbstractC93734aB.A02(this.powerThrottling);
    }

    public String toString() {
        AbstractC57230SjH abstractC57230SjH = this.hinge;
        String displayName = StrictModeDI.empty;
        String displayName2 = abstractC57230SjH != null ? AppLinksDeviceStatusKt.getDisplayName(abstractC57230SjH) : StrictModeDI.empty;
        AbstractC57230SjH abstractC57230SjH2 = this.power;
        String displayName3 = abstractC57230SjH2 != null ? AppLinksDeviceStatusKt.getDisplayName(abstractC57230SjH2) : StrictModeDI.empty;
        AbstractC57230SjH abstractC57230SjH3 = this.powerThrottling;
        if (abstractC57230SjH3 != null) {
            displayName = AppLinksDeviceStatusKt.getDisplayName(abstractC57230SjH3);
        }
        return AbstractC10760Rg.A14("AppLinksDeviceStatus(hinge=", displayName2, ", power=", displayName3, ", powerThrottling=", displayName, ')');
    }

    public /* synthetic */ AppLinksDeviceStatus(UUID uuid, AbstractC57230SjH abstractC57230SjH, AbstractC57230SjH abstractC57230SjH2, AbstractC57230SjH abstractC57230SjH3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, (i & 2) != 0 ? null : abstractC57230SjH, (i & 4) != 0 ? null : abstractC57230SjH2, (i & 8) != 0 ? null : abstractC57230SjH3);
    }
}
