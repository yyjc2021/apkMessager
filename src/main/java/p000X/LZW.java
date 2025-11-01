package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZW extends AbstractC877546r {
    public static final C275219w A00;
    public static final C275219w A01;
    public static final C4AK A02;
    public static final ImmutableList A03;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R("key", "TEXT");
        A00 = c275219wA0R;
        C275219w c275219wA0R2 = AbstractC93734aB.A0R("value", "TEXT");
        A01 = c275219wA0R2;
        A02 = AbstractC44811L6q.A06(c275219wA0R);
        A03 = ImmutableList.m412of((Object) c275219wA0R, (Object) c275219wA0R2);
    }

    public LZW() {
        super(A02, A03, "properties");
    }
}
