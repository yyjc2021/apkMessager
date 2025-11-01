package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.5Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC113185Sp {
    DEFAULT(0),
    NON_COLLAPSIBLE_ADMIN_MESSAGE(1),
    /* JADX INFO: Fake field, exist only in values array */
    HIDDEN(2);

    public static final ImmutableMap A00;
    public final int dbKeyValue;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (EnumC113185Sp enumC113185Sp : values()) {
            builder.put(Integer.valueOf(enumC113185Sp.dbKeyValue), enumC113185Sp);
        }
        A00 = builder.build();
    }

    EnumC113185Sp(int i) {
        this.dbKeyValue = i;
    }
}
