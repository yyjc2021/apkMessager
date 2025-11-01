package com.facebook.papaya.store;

import p000X.C24750yX;
import p000X.EnumC52204Pfr;

/* loaded from: classes10.dex */
public final class Property {

    /* renamed from: id */
    public final long f3802id;
    public final EnumC52204Pfr type;
    public final Object value;

    public Property(long j, Object obj, int i) {
        this.f3802id = j;
        this.type = EnumC52204Pfr.values()[i];
        this.value = obj;
    }

    private final int getTypeCode() {
        return this.type.value;
    }

    public final long getId() {
        return this.f3802id;
    }

    public final EnumC52204Pfr getType() {
        return this.type;
    }

    public final Object getValue() {
        return this.value;
    }

    public Property(long j, Object obj, EnumC52204Pfr enumC52204Pfr) {
        C24750yX.A0G(enumC52204Pfr, 3);
        this.f3802id = j;
        this.type = enumC52204Pfr;
        this.value = obj;
    }
}
