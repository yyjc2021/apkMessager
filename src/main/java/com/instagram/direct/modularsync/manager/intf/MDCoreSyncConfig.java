package com.instagram.direct.modularsync.manager.intf;

import kotlinx.serialization.Serializable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C2WV;
import p000X.C47R;
import p000X.C50249OIl;

@Serializable
/* loaded from: classes9.dex */
public final class MDCoreSyncConfig extends C0JW {
    public MDCoreSyncEngineTarget A00;
    public SyncParams A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public static final Companion Companion = new Companion();
    public static final C47R[] A06 = {null, null, null, C2WV.A00("com.instagram.direct.modularsync.manager.intf.MDCoreSyncEngineTarget", MDCoreSyncEngineTarget.values()), null, null};

    public final class Companion {
        public final C47R serializer() {
            return C50249OIl.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MDCoreSyncConfig) {
                MDCoreSyncConfig mDCoreSyncConfig = (MDCoreSyncConfig) obj;
                if (!C24750yX.areEqual(this.A01, mDCoreSyncConfig.A01) || this.A04 != mDCoreSyncConfig.A04 || this.A05 != mDCoreSyncConfig.A05 || this.A00 != mDCoreSyncConfig.A00 || this.A03 != mDCoreSyncConfig.A03 || this.A02 != mDCoreSyncConfig.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A00(this.A01) * 31, this.A04), this.A05)), this.A03), this.A02);
    }
}
