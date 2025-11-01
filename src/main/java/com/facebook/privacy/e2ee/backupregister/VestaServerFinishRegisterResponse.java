package com.facebook.privacy.e2ee.backupregister;

import p000X.AbstractC56782gY;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class VestaServerFinishRegisterResponse {
    public final boolean registerSuccess;

    public VestaServerFinishRegisterResponse(boolean z) {
        this.registerSuccess = z;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && this.registerSuccess == ((VestaServerFinishRegisterResponse) obj).registerSuccess);
    }

    public final boolean getRegisterSuccess() {
        return this.registerSuccess;
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.registerSuccess);
    }
}
