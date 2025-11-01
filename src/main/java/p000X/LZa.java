package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZa extends AbstractC877546r {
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
    public static final C4AK A0E;
    public static final ImmutableList A0F;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R(TraceFieldType.RequestID, "INTEGER");
        A09 = c275219wA0R;
        C275219w c275219wA0R2 = AbstractC93734aB.A0R("requester_id", "INTEGER");
        A08 = c275219wA0R2;
        C275219w c275219wA0R3 = AbstractC93734aB.A0R("requestee_id", "INTEGER");
        A07 = c275219wA0R3;
        C275219w c275219wA0R4 = AbstractC93734aB.A0R("request_status", "TEXT");
        A0A = c275219wA0R4;
        C275219w c275219wA0R5 = AbstractC93734aB.A0R("creation_time", "TEXT");
        A01 = c275219wA0R5;
        C275219w c275219wA0R6 = AbstractC93734aB.A0R("updated_time", "TEXT");
        A0D = c275219wA0R6;
        C275219w c275219wA0R7 = AbstractC93734aB.A0R("raw_amount", "INTEGER");
        A06 = c275219wA0R7;
        C275219w c275219wA0R8 = AbstractC93734aB.A0R("amount_offset", "INTEGER");
        A00 = c275219wA0R8;
        C275219w c275219wA0R9 = AbstractC93734aB.A0R("currency", "TEXT");
        A02 = c275219wA0R9;
        C275219w c275219wA0R10 = AbstractC93734aB.A0R("memo_text", "TEXT");
        A05 = c275219wA0R10;
        C275219w c275219wA0R11 = AbstractC93734aB.A0R("memo_image_list", "IMAGELIST");
        A04 = c275219wA0R11;
        C275219w c275219wA0R12 = AbstractC93734aB.A0R("theme", "THEME");
        A0B = c275219wA0R12;
        C275219w c275219wA0R13 = AbstractC93734aB.A0R("group_thread_id", "INTEGER");
        A03 = c275219wA0R13;
        C275219w c275219wA0R14 = AbstractC93734aB.A0R("transaction_id", "INTEGER");
        A0C = c275219wA0R14;
        A0E = AbstractC44811L6q.A06(c275219wA0R);
        A0F = ImmutableList.m422of(c275219wA0R, c275219wA0R2, c275219wA0R3, c275219wA0R4, c275219wA0R5, c275219wA0R6, c275219wA0R7, c275219wA0R8, c275219wA0R9, c275219wA0R10, c275219wA0R11, c275219wA0R12, c275219wA0R13, c275219wA0R14);
    }

    public LZa() {
        super(A0E, A0F, "requests");
    }
}
