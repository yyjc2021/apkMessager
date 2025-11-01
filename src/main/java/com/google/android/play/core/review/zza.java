package com.google.android.play.core.review;

import android.app.PendingIntent;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class zza extends ReviewInfo {
    public PendingIntent A00;
    public boolean A01;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ReviewInfo) {
                zza zzaVar = (zza) ((ReviewInfo) obj);
                if (!this.A00.equals(zzaVar.A00) || this.A01 != zzaVar.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.A00.hashCode() ^ 1000003) * 1000003) ^ (true != this.A01 ? 1237 : 1231);
    }

    public final String toString() {
        String string = this.A00.toString();
        boolean z = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ReviewInfo{pendingIntent=");
        sbA0k.append(string);
        sbA0k.append(", isNoOp=");
        return AbstractC165647oU.A0c(sbA0k, z);
    }
}
