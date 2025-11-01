package p000X;

import com.google.common.collect.ImmutableSet;

/* renamed from: X.3G5 */
/* loaded from: classes2.dex */
public abstract class C3G5 {
    public static final ImmutableSet A02;
    public static final ImmutableSet A03;
    public static final ImmutableSet A01 = ImmutableSet.A07("zh", "ja", "ko", "vi", "hu", "ro", new String[0]);
    public static final ImmutableSet A00 = ImmutableSet.A03("zh", "ja");
    public static final ImmutableSet A04 = ImmutableSet.A04("zh", "ja", "ko");

    static {
        C1F6 c1f6 = new C1F6();
        c1f6.A09("zh", "ja", "ko");
        A02 = c1f6.build();
        A03 = ImmutableSet.A04("zh", "ja", "ko");
    }
}
