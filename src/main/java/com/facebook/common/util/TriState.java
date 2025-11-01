package com.facebook.common.util;

import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public enum TriState {
    YES,
    NO,
    UNSET;

    public static TriState fromDbValue(int i) {
        return i != 1 ? i != 2 ? UNSET : NO : YES;
    }

    public static TriState valueOf(Boolean bool) {
        return bool != null ? valueOf(bool.booleanValue()) : UNSET;
    }

    public boolean isSet() {
        return this != UNSET;
    }

    public boolean asBoolean(boolean z) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return z;
        }
        throw AnonymousClass001.A0P(AnonymousClass001.A0Z(this, "Unrecognized TriState value: ", AnonymousClass001.A0k()));
    }

    public Boolean asBooleanObject() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return Boolean.TRUE;
        }
        if (iOrdinal == 1) {
            return Boolean.FALSE;
        }
        if (iOrdinal == 2) {
            return null;
        }
        throw AnonymousClass001.A0P(AnonymousClass001.A0Z(this, "Unrecognized TriState value: ", AnonymousClass001.A0k()));
    }

    public int getDbValue() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? 3 : 2;
        }
        return 1;
    }

    public boolean asBoolean() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(this, "Unrecognized TriState value: ", AnonymousClass001.A0k()));
            }
            throw AnonymousClass001.A0P("No boolean equivalent for UNSET");
        }
        return false;
    }

    public static TriState valueOf(boolean z) {
        if (z) {
            return YES;
        }
        return NO;
    }
}
