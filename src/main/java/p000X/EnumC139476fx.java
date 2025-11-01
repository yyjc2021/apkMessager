package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.6fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC139476fx {
    NONE,
    HIGH,
    LOW,
    URGENT;

    public static final List A00;

    static {
        EnumC139476fx enumC139476fx = NONE;
        EnumC139476fx enumC139476fx2 = HIGH;
        EnumC139476fx enumC139476fx3 = LOW;
        A00 = Collections.unmodifiableList(Arrays.asList(URGENT, enumC139476fx2, enumC139476fx3, enumC139476fx));
    }
}
