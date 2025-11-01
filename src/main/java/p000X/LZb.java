package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZb extends AbstractC877546r {
    public static final C275219w A00;
    public static final C275219w A01;
    public static final C275219w A02;
    public static final C275219w A03;
    public static final C275219w A04;
    public static final C275219w A05;
    public static final C275219w A06;
    public static final C275219w A07;
    public static final C275219w A08;
    public static final C275219w A09;
    public static final C275219w A0A;
    public static final C275219w A0B;
    public static final C275219w A0C;
    public static final C275219w A0D;
    public static final C275219w A0E;
    public static final C275219w A0F;
    public static final C4AK A0G;
    public static final ImmutableList A0H;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R("transaction_id", "INTEGER");
        A0D = c275219wA0R;
        C275219w c275219wA0R2 = AbstractC93734aB.A0R("sender_id", "INTEGER");
        A0B = c275219wA0R2;
        C275219w c275219wA0R3 = AbstractC93734aB.A0R("receiver_id", "INTEGER");
        A0A = c275219wA0R3;
        C275219w c275219wA0R4 = AbstractC93734aB.A0R("transfer_status", "TEXT");
        A0E = c275219wA0R4;
        C275219w c275219wA0R5 = AbstractC93734aB.A0R("creation_time", "TEXT");
        A03 = c275219wA0R5;
        C275219w c275219wA0R6 = AbstractC93734aB.A0R("updated_time", "TEXT");
        A0F = c275219wA0R6;
        C275219w c275219wA0R7 = AbstractC93734aB.A0R("completed_time", "TEXT");
        A02 = c275219wA0R7;
        C275219w c275219wA0R8 = AbstractC93734aB.A0R("raw_amount", "INTEGER");
        A08 = c275219wA0R8;
        C275219w c275219wA0R9 = AbstractC93734aB.A0R("amount_offset", "INTEGER");
        A00 = c275219wA0R9;
        C275219w c275219wA0R10 = AbstractC93734aB.A0R("currency", "TEXT");
        A04 = c275219wA0R10;
        C275219w c275219wA0R11 = AbstractC93734aB.A0R("raw_amount_fb_discount", "INTEGER");
        A09 = c275219wA0R11;
        C275219w c275219wA0R12 = AbstractC93734aB.A0R("memo_text", "TEXT");
        A06 = c275219wA0R12;
        C275219w c275219wA0R13 = AbstractC93734aB.A0R("memo_image_list", "IMAGELIST");
        A05 = c275219wA0R13;
        C275219w c275219wA0R14 = AbstractC93734aB.A0R("theme", "THEME");
        A0C = c275219wA0R14;
        C275219w c275219wA0R15 = AbstractC93734aB.A0R("platform_item", "TEXT");
        A07 = c275219wA0R15;
        C275219w c275219wA0R16 = AbstractC93734aB.A0R("commerce_order", "TEXT");
        A01 = c275219wA0R16;
        A0G = AbstractC44811L6q.A06(c275219wA0R);
        A0H = ImmutableList.m422of(c275219wA0R, c275219wA0R2, c275219wA0R3, c275219wA0R4, c275219wA0R5, c275219wA0R6, c275219wA0R7, c275219wA0R8, c275219wA0R9, c275219wA0R10, c275219wA0R11, c275219wA0R12, c275219wA0R13, c275219wA0R14, c275219wA0R15, c275219wA0R16);
    }

    public LZb() {
        super(A0G, A0H, "transactions");
    }
}
