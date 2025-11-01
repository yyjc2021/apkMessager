package com.facebook.iabeventlogging.model;

import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class IABFirstContentfulPaintEvent extends IABEvent {
    public long A00;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABFirstContentfulPaintEvent{");
        sbA0o.append(", iabSessionId='");
        AbstractC50866Og1.A1T(sbA0o, this.A03);
        sbA0o.append(", eventTs=");
        sbA0o.append(this.A01);
        sbA0o.append(", createdAtTs=");
        sbA0o.append(this.A00);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }
}
