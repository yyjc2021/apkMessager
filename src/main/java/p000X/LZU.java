package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZU extends AbstractC877546r {
    public static final C275219w A00;
    public static final C4AK A01;
    public static final ImmutableList A02;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R("credential_id", "STRING");
        A00 = c275219wA0R;
        A01 = AbstractC44811L6q.A06(c275219wA0R);
        A02 = ImmutableList.m411of((Object) c275219wA0R);
    }

    public LZU() {
        super(A01, A02, "payment_card_ids");
    }
}
