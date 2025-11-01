package com.facebook.distribgw.client;

import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes2.dex */
public class DGWPersonalizationProperty {
    public final int DEFAULT;
    public final int HIGH;
    public final int LOW;
    public final int MID;

    public DGWPersonalizationProperty(int i, int i2, int i3, int i4) {
        this.HIGH = i;
        this.MID = i2;
        this.LOW = i3;
        this.DEFAULT = i4;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{");
        sbA0k.append("HIGH:");
        sbA0k.append(this.HIGH);
        sbA0k.append(",MID:");
        sbA0k.append(this.MID);
        sbA0k.append(",LOW:");
        sbA0k.append(this.LOW);
        sbA0k.append(",DEFAULT:");
        sbA0k.append(this.DEFAULT);
        return C18O.A0n(sbA0k);
    }
}
