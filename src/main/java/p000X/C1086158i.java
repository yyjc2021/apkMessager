package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.58i */
/* loaded from: classes4.dex */
public final class C1086158i implements InterfaceC163577kg {
    public static C113415Tr A00(C41681s6 c41681s6, C1086258j c1086258j) {
        C18P.A1I(c41681s6, c1086258j);
        C113425Ts c113425TsA05 = C113415Tr.A05(c41681s6);
        c113425TsA05.A2S(c1086258j.A09);
        String str = c1086258j.A06;
        C113415Tr c113415Tr = c113425TsA05.A01;
        c113415Tr.A05 = str;
        c113415Tr.A08 = c1086258j.A0A;
        c113415Tr.A01 = c1086258j.A01;
        c113415Tr.A02 = c1086258j.A02;
        c113415Tr.A06 = c1086258j.A07;
        c113425TsA05.A2R(c1086258j.A05);
        c113415Tr.A03 = c1086258j.A03;
        c113415Tr.A00 = c1086258j.A00;
        c113425TsA05.A0w(c1086258j.A04 != null ? r0.A00() : 0);
        String str2 = c1086258j.A08;
        if (str2 != null && str2.length() != 0) {
            c113425TsA05.A2L(str2);
        }
        C113415Tr c113415TrA2N = c113425TsA05.A2N();
        C24750yX.A0C(c113415TrA2N);
        return c113415TrA2N;
    }

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        return A00(c41681s6, (C1086258j) interfaceC163557ke);
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1086258j.class;
    }
}
