package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6Ru */
/* loaded from: classes4.dex */
public final class C134206Ru {
    public final InterfaceC165047nF A00;
    public final C0K4 A01 = AnonymousClass016.A01(C134216Rv.A00);

    public C134206Ru(InterfaceC165047nF interfaceC165047nF) {
        this.A00 = interfaceC165047nF;
    }

    private final C186418px A00(C6DJ c6dj, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17) {
        String str;
        String str2 = (String) function1.invoke(c6dj);
        if (str2 == null || (str = (String) function12.invoke(c6dj)) == null) {
            return null;
        }
        Integer num = (Integer) function13.invoke(c6dj);
        String str3 = (String) function14.invoke(c6dj);
        String str4 = (String) function15.invoke(c6dj);
        Number number = (Number) function16.invoke(c6dj);
        EnumC78663l7 enumC78663l7 = null;
        if (number != null) {
            int iIntValue = number.intValue();
            if (iIntValue == 1) {
                enumC78663l7 = EnumC78663l7.A02;
            } else if (iIntValue == 3) {
                enumC78663l7 = EnumC78663l7.A0Q;
            } else {
                C18960nH.A0F("XmaIconResolver", AnonymousClass001.A0Z(number, "No mapping for xma icon ", AnonymousClass001.A0k()));
            }
        }
        return new C186418px(enumC78663l7, A01(num, (Long) function17.invoke(c6dj), str, str3, str4), str2);
    }

    private final C130906Du A01(Integer num, Long l, String str, String str2, String str3) {
        return new C130906Du((str2 == null || str2.length() == 0) ? null : C0C4.A01((C83953vD) this.A01.getValue(), str2), (str3 == null || str3.length() == 0) ? null : C0C4.A01((C83953vD) this.A01.getValue(), str3), null, num, l, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C6FQ A02(FbUserSession fbUserSession, C6DJ c6dj) {
        Integer nullableInteger;
        String string;
        C134206Ru c134206Ru;
        C6DJ c6dj2;
        Function1 c186588qH;
        Function1 c186588qH2;
        Function1 c186588qH3;
        Function1 c186588qH4;
        Function1 c186588qH5;
        Function1 c186588qH6;
        Function1 c186588qH7;
        String string2;
        C24750yX.A0G(fbUserSession, 0);
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (C18N.A04(ecs) != 0 && c6dj.AZp(0) == 7) {
                C6FQ c6fq = new C6FQ();
                InterfaceC165047nF interfaceC165047nF = this.A00;
                String strBK8 = interfaceC165047nF.BK8(c6dj);
                if (strBK8 == null || strBK8.length() == 0) {
                    strBK8 = null;
                }
                String str = "";
                if (strBK8 == null && (strBK8 = ecs.mResultSet.getString(0, 190)) == null) {
                    strBK8 = "";
                }
                c6fq.A0E = strBK8;
                c6fq.A08 = ecs.mResultSet.getNullableInteger(0, 155);
                Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 37);
                c6fq.A0D = (((nullableInteger2 == null || !nullableInteger2.equals(2013)) && (((nullableInteger = ecs.mResultSet.getNullableInteger(0, 37)) == null || !nullableInteger.equals(2016)) && (string = ecs.mResultSet.getString(0, 79)) != null)) || (string = ecs.mResultSet.getString(0, 78)) != null) ? string : "";
                c6fq.A07 = ecs.mResultSet.getNullableInteger(0, 156);
                String string3 = ecs.mResultSet.getString(0, 151);
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = ecs.mResultSet.getString(0, 152);
                if (string4 == null) {
                    string4 = "";
                }
                Uri uriArE = interfaceC165047nF.ArE(c6dj);
                c6fq.A05 = (string3.length() > 0 || string4.length() > 0 || uriArE != null) ? new C139816gW(uriArE, interfaceC165047nF.ArG(c6dj), C0RG.A00, string3, string4) : null;
                String strAzq = interfaceC165047nF.Azq(c6dj);
                if (strAzq == null) {
                    strAzq = "";
                }
                c6fq.A0C = strAzq;
                String strAe7 = interfaceC165047nF.Ae7(c6dj);
                if (strAe7 == null) {
                    strAe7 = "";
                }
                c6fq.A0B = strAe7;
                c6fq.A00 = interfaceC165047nF.Ae6(c6dj);
                c6fq.A06 = C6SC.A00.A00(c6dj, interfaceC165047nF);
                c6fq.A01 = interfaceC165047nF.Anx(c6dj);
                String string5 = ecs.mResultSet.getString(0, 42);
                InterfaceC1519178w interfaceC1519178wA01 = string5 == null ? C6FS.A1W : A01(ecs.mResultSet.getNullableInteger(0, 40), ecs.mResultSet.getNullableLong(0, 100), string5, c6dj.AjB(), ecs.mResultSet.getString(0, 97));
                C24750yX.A0G(interfaceC1519178wA01, 0);
                c6fq.A04 = interfaceC1519178wA01;
                C186418px[] c186418pxArr = new C186418px[3];
                if (C18N.A1X(C1CO.A08(), 36322181940071036L)) {
                    c134206Ru = this;
                    c6dj2 = c6dj;
                    c186418pxArr[0] = c134206Ru.A00(c6dj2, new C186588qH(this, 43), new C186588qH(this, 46), new C186588qH(this, 47), new C186588qH(this, 48), new C186588qH(this, 49), new C186558qE(this, 0), new C186558qE(this, 1));
                    c186418pxArr[1] = c134206Ru.A00(c6dj2, new C186558qE(this, 2), new C186558qE(this, 3), new C186588qH(this, 33), new C186588qH(this, 34), new C186588qH(this, 35), new C186588qH(this, 36), new C186588qH(this, 37));
                    c186588qH = new C186588qH(this, 38);
                    c186588qH2 = new C186588qH(this, 39);
                    c186588qH3 = new C186588qH(this, 40);
                    c186588qH4 = new C186588qH(this, 41);
                    c186588qH5 = new C186588qH(this, 42);
                    c186588qH6 = new C186588qH(this, 44);
                    c186588qH7 = new C186588qH(this, 45);
                } else {
                    c134206Ru = this;
                    c6dj2 = c6dj;
                    c186418pxArr[0] = c134206Ru.A00(c6dj2, C160727fy.A00, C160737fz.A00, C160747g0.A00, C160757g1.A00, C160767g2.A00, C160777g3.A00, C160787g4.A00);
                    c186418pxArr[1] = c134206Ru.A00(c6dj2, C160797g5.A00, C160807g6.A00, C160817g7.A00, C160827g8.A00, C160837g9.A00, C160847gA.A00, C160857gB.A00);
                    c186588qH = C160867gC.A00;
                    c186588qH2 = C160877gD.A00;
                    c186588qH3 = C160887gE.A00;
                    c186588qH4 = C160897gF.A00;
                    c186588qH5 = C160907gG.A00;
                    c186588qH6 = C160917gH.A00;
                    c186588qH7 = C160927gI.A00;
                }
                c186418pxArr[2] = c134206Ru.A00(c6dj2, c186588qH, c186588qH2, c186588qH3, c186588qH4, c186588qH5, c186588qH6, c186588qH7);
                c6fq.A05(AbstractC93734aB.A1E(c186418pxArr));
                c6fq.A03 = interfaceC165047nF.BPS(c6dj);
                c6fq.A09 = interfaceC165047nF.BPV(c6dj);
                c6fq.A0A = ecs.mResultSet.getString(0, 163);
                c6fq.A02 = interfaceC165047nF.CwL(c6dj);
                Long nullableLong = ecs.mResultSet.getNullableLong(0, 157);
                if (nullableLong != null && (string2 = nullableLong.toString()) != null) {
                    str = string2;
                }
                c6fq.A0F = str;
                return c6fq;
            }
        }
        return null;
    }
}
