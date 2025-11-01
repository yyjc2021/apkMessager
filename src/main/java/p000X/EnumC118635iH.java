package p000X;

import java.util.Map;

/* renamed from: X.5iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC118635iH {
    VERBOSE(0),
    INFO(1),
    WARNING(2),
    ERROR(3),
    /* JADX INFO: Fake field, exist only in values array */
    FATAL(4);

    public static final Map A00 = AnonymousClass001.A0w();
    public final int value;

    static {
        for (EnumC118635iH enumC118635iH : values()) {
            A00.put(Integer.valueOf(enumC118635iH.value), enumC118635iH);
        }
    }

    EnumC118635iH(int i) {
        this.value = i;
    }
}
