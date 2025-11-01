package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C18P;

/* loaded from: classes5.dex */
public class CoplayUpdateGameOrientationAction {
    public final String gameOrientation;

    public CoplayUpdateGameOrientationAction(String str) {
        this.gameOrientation = str;
    }

    public static native CoplayUpdateGameOrientationAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayUpdateGameOrientationAction) {
                String str = this.gameOrientation;
                String str2 = ((CoplayUpdateGameOrientationAction) obj).gameOrientation;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.gameOrientation);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("CoplayUpdateGameOrientationAction{gameOrientation=", this.gameOrientation, "}");
    }
}
