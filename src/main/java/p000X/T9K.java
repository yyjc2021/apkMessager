package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes11.dex */
public abstract class T9K {
    public static final ImmutableMap A00;
    public static final ImmutableSet A01;
    public static final ImmutableSet A02;
    public static final ImmutableSet A03;

    static {
        SXZ sxz = SXZ.A01;
        SXZ sxz2 = SXZ.A02;
        SXZ sxz3 = SXZ.A03;
        SXZ sxz4 = SXZ.A06;
        SXZ sxz5 = SXZ.A05;
        SXZ sxz6 = SXZ.A08;
        SXZ sxz7 = SXZ.A09;
        SXZ sxz8 = SXZ.A0A;
        SXZ sxz9 = SXZ.A0B;
        SXZ sxz10 = SXZ.A0C;
        SXZ sxz11 = SXZ.A0L;
        SXZ sxz12 = SXZ.A0M;
        SXZ sxz13 = SXZ.A0O;
        SXZ sxz14 = SXZ.A0U;
        SXZ sxz15 = SXZ.A0V;
        SXZ sxz16 = SXZ.A0P;
        SXZ sxz17 = SXZ.A0S;
        SXZ sxz18 = SXZ.A0W;
        A02 = ImmutableSet.A07(sxz, sxz2, sxz3, sxz4, sxz5, sxz6, sxz7, sxz8, sxz9, sxz10, sxz11, sxz12, sxz13, sxz14, sxz15, sxz16, sxz17, sxz18);
        A03 = ImmutableSet.A07(sxz, sxz2, sxz3, sxz4, sxz5, sxz6, sxz7, sxz8, sxz10, sxz11, sxz12, sxz13, sxz14, sxz15, sxz16, sxz17, sxz18);
        A01 = new SingletonImmutableSet(sxz9);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put(sxz, 2132023437);
        builder.put(sxz2, 2132023437);
        builder.put(sxz3, 2132023438);
        builder.put(sxz11, 2132023441);
        builder.put(sxz12, 2132023442);
        builder.put(sxz13, 2132023440);
        builder.put(sxz14, 2132023440);
        builder.put(sxz15, 2132023440);
        builder.put(sxz16, 2132023440);
        builder.put(sxz17, 2132023440);
        A00 = ECF.A16(builder, sxz18, 2132023443);
    }
}
