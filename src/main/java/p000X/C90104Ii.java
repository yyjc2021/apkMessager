package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4Ii */
/* loaded from: classes3.dex */
public final class C90104Ii {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public static C4A1 A00(C89764Gp c89764Gp, C4KG c4kg, C90104Ii c90104Ii, String str) {
        c90104Ii.A01(c4kg, str);
        return (C4A1) c89764Gp.A0K.A00.get();
    }

    public final void A01(C4KG c4kg, String str) {
        C24750yX.A0G(str, 2);
        Long l = c4kg.A05;
        String str2 = c4kg.A0A;
        C82913sv.A02((C82913sv) C273418w.A0D(this.A02), null, C0RG.A0H, Long.valueOf(((C2R1) C273418w.A0D(this.A01)).A00()), l != null ? l.toString() : null, str2, null, str, c4kg.A0B);
    }

    public final void A02(C32268F8t c32268F8t, int i) {
        C82913sv c82913sv;
        String string;
        long jA00;
        Integer num;
        int integer = c32268F8t.mResultSet.getInteger(i, 0);
        String string2 = c32268F8t.mResultSet.getString(i, 2);
        C24750yX.A0C(string2);
        if (integer == 15) {
            c82913sv = (C82913sv) C273418w.A0D(this.A02);
            string = c32268F8t.mResultSet.getString(i, 4);
            jA00 = ((C2R1) C273418w.A0D(this.A01)).A00();
            num = C0RG.A07;
        } else {
            if (integer != 16) {
                return;
            }
            c82913sv = (C82913sv) C273418w.A0D(this.A02);
            string = c32268F8t.mResultSet.getString(i, 4);
            jA00 = ((C2R1) C273418w.A0D(this.A01)).A00();
            num = C0RG.A08;
        }
        C82913sv.A02(c82913sv, null, num, Long.valueOf(jA00), string2, null, null, null, string);
    }
}
