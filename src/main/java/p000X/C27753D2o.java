package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;

/* renamed from: X.D2o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27753D2o {
    public D5Q A00;

    public static final void A00(FbUserSession fbUserSession, Note note, BS3 bs3, int i, boolean z) {
        C81433qH c81433qH = (C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211);
        EnumC131656Hr enumC131656Hr = bs3.A02;
        EnumC56827SXp enumC56827SXp = bs3.A03;
        boolean z2 = bs3.A0A;
        long j = note.A05;
        long jA00 = BS3.A00(bs3);
        long j2 = note.A07;
        EnumC53342Zk enumC53342ZkA01 = bs3.A01();
        boolean z3 = bs3.A09;
        C24750yX.A0G(enumC131656Hr, 1);
        C2KN c2knA05 = AbstractC22354AkF.A05(z2 ? 1 : 0);
        C2KO c2ko = C2KO.A08;
        C2KS c2ks = C2KS.A06;
        C81433qH.A02(z ? EnumC81693qi.A17 : EnumC81693qi.A0f, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, c81433qH.A07(enumC53342ZkA01, false), c2ks, c81433qH, Integer.valueOf(i), Long.valueOf(j), jA00, j2, z3);
    }
}
