package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZV extends AbstractC877546r {
    public static final C275219w A00;
    public static final C4AK A01;
    public static final ImmutableList A02;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R("credential_id", "STRING");
        A00 = c275219wA0R;
        A01 = new C112875Qx(ImmutableList.m411of((Object) c275219wA0R), ImmutableList.m411of((Object) LZU.A00), "payment_card_ids", null);
        A02 = ImmutableList.m411of((Object) c275219wA0R);
    }

    public LZV() {
        super(A01, A02, "primary_payment_card_id");
    }
}
