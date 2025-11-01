package p000X;

import java.io.Serializable;

/* renamed from: X.1m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38861m7 implements Serializable {
    public static final long serialVersionUID = 1;
    public final String arrayEmptySeparator;
    public final char arrayValueSeparator;
    public final EnumC38871m8 arrayValueSpacing;
    public final String objectEmptySeparator;
    public final char objectEntrySeparator;
    public final EnumC38871m8 objectEntrySpacing;
    public final char objectFieldValueSeparator;
    public final EnumC38871m8 objectFieldValueSpacing;
    public final String rootSeparator;

    public C38861m7(EnumC38871m8 enumC38871m8, EnumC38871m8 enumC38871m82, EnumC38871m8 enumC38871m83, String str, String str2, String str3, char c, char c2, char c3) {
        this.rootSeparator = str;
        this.objectFieldValueSeparator = c;
        this.objectFieldValueSpacing = enumC38871m8;
        this.objectEntrySeparator = c2;
        this.objectEntrySpacing = enumC38871m82;
        this.objectEmptySeparator = str2;
        this.arrayValueSeparator = c3;
        this.arrayValueSpacing = enumC38871m83;
        this.arrayEmptySeparator = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C38861m7() {
        EnumC38871m8 enumC38871m8 = EnumC38871m8.BOTH;
        EnumC38871m8 enumC38871m82 = EnumC38871m8.NONE;
        this(enumC38871m8, enumC38871m82, enumC38871m82, " ", " ", " ", ':', ',', ',');
    }
}
