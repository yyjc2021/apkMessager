package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZY extends AbstractC877546r {
    public static final C275219w A00;
    public static final C275219w A01;
    public static final C4AK A02;
    public static final ImmutableList A03;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R("transaction_id", "INTEGER");
        A01 = c275219wA0R;
        C275219w c275219wA0R2 = AbstractC93734aB.A0R("credential_id", "STRING");
        A00 = c275219wA0R2;
        A02 = AbstractC44811L6q.A06(c275219wA0R);
        A03 = ImmutableList.m412of((Object) c275219wA0R, (Object) c275219wA0R2);
    }

    public LZY() {
        super(A02, A03, "transaction_payment_card_id");
    }
}
