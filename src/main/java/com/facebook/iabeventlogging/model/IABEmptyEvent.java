package com.facebook.iabeventlogging.model;

import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.MJe;

/* loaded from: classes9.dex */
public final class IABEmptyEvent extends IABEvent {
    public IABEmptyEvent() {
        super(MJe.A02, "", -1L, -1L);
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABEmptyEvent{");
        IABEvent.A02(this, "type=", sbA0o);
        return AnonymousClass002.A09(sbA0o, this.A00);
    }
}
