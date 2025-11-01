package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class PollPermissionsModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(26);
    public static long sMcfTypeId;
    public final boolean canRemove;

    public PollPermissionsModel(boolean z) {
        AbstractC165607oQ.A1W(z);
        this.canRemove = z;
    }

    public static native PollPermissionsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof PollPermissionsModel) && this.canRemove == ((PollPermissionsModel) obj).canRemove);
    }

    public int hashCode() {
        return 527 + (this.canRemove ? 1 : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A19("PollPermissionsModel{canRemove=", "}", this.canRemove);
    }
}
