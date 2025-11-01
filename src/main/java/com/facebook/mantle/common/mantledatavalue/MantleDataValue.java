package com.facebook.mantle.common.mantledatavalue;

import p000X.C123965sZ;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.EnumC123975sa;

/* loaded from: classes4.dex */
public final class MantleDataValue {
    public static final C123965sZ Companion = new C123965sZ();
    public final EnumC123975sa type;
    public final Object value;

    static {
        C20050pB.loadLibrary("mantle-common-mantleDataValue");
    }

    public MantleDataValue(int i, Object obj) {
        this.type = EnumC123975sa.values()[i];
        this.value = obj;
    }

    private final int getTypeCode() {
        return this.type.value;
    }

    public final EnumC123975sa getType() {
        return this.type;
    }

    public final Object getValue() {
        return this.value;
    }

    public MantleDataValue(EnumC123975sa enumC123975sa, Object obj) {
        C24750yX.A0G(enumC123975sa, 1);
        this.type = enumC123975sa;
        this.value = obj;
    }
}
