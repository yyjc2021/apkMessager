package com.facebook.privacy.e2ee;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class SizeUnit {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SizeUnit[] $VALUES;
    public static final Companion Companion;
    public static final SizeUnit KILOBYTE = new SizeUnit("KILOBYTE", 0);

    public static final /* synthetic */ SizeUnit[] $values() {
        return new SizeUnit[]{KILOBYTE};
    }

    static {
        SizeUnit[] sizeUnitArr$values = $values();
        $VALUES = sizeUnitArr$values;
        $ENTRIES = AbstractC269016z.A00(sizeUnitArr$values);
        Companion = new Companion();
    }

    public SizeUnit(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SizeUnit valueOf(String str) {
        return (SizeUnit) Enum.valueOf(SizeUnit.class, str);
    }

    public static SizeUnit[] values() {
        return (SizeUnit[]) $VALUES.clone();
    }

    public final int toBytes(int i) {
        return Companion.checkedMultiply(i, 1024);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int checkedMultiply(int i, int i2) {
            long j = i * i2;
            int i3 = (int) j;
            if (i3 == j) {
                return i3;
            }
            throw new ArithmeticException("integer overflow");
        }

        public Companion() {
        }
    }
}
