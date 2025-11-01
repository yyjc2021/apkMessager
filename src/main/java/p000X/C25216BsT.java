package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25216BsT extends C1H4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC30144EAe A02;
    public final C122265pH A03;
    public final InterfaceC30066E7d A04;
    public final MigColorScheme A05;
    public final Integer A06;

    public C25216BsT(FbUserSession fbUserSession, InterfaceC30144EAe interfaceC30144EAe, C122265pH c122265pH, InterfaceC30066E7d interfaceC30066E7d, MigColorScheme migColorScheme, Integer num) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(c122265pH, migColorScheme, interfaceC30144EAe, interfaceC30066E7d, num);
        this.A00 = fbUserSession;
        this.A03 = c122265pH;
        this.A05 = migColorScheme;
        this.A02 = interfaceC30144EAe;
        this.A04 = interfaceC30066E7d;
        this.A06 = num;
        this.A01 = AbstractC165607oQ.A0M();
    }

    private final C109795Cw A05(InterfaceC881248q interfaceC881248q) {
        String str = this.A03.A04;
        if (str != null && str.length() != 0) {
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132022891);
                    return AbstractC157497a8.A01(uriA04, AbstractC53282Ze.A0A, EnumC53302Zg.CIRCULAR, this.A05, strA08, 0);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ImmutableList A06(InterfaceC881248q interfaceC881248q) {
        ImmutableList immutableListM411of;
        C109255Au c109255AuA01;
        int iIntValue = this.A06.intValue();
        if (iIntValue == 0) {
            String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132022899);
            immutableListM411of = ImmutableList.m411of((Object) AbstractC22770ArN.A00(new DS3(interfaceC881248q, this, 24), this.A05, strA08, AbstractC480029j.A08(interfaceC881248q, 2132022889)));
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            Integer num = this.A03.A02;
            if (num == C0RG.A00) {
                String strA082 = AbstractC480029j.A08(interfaceC881248q, 2132022912);
                MigColorScheme migColorScheme = this.A05;
                immutableListM411of = ImmutableList.m412of((Object) AbstractC22363AkO.A0T(new DS3(interfaceC881248q, this, 22), migColorScheme, strA082, null), (Object) C109255Au.A01(AbstractC165617oR.A0D(this.A01).A0A(EnumC34131dQ.A2M, migColorScheme.CsG(EnumC45781zm.A0K)), new DSM(interfaceC881248q, this, 0), "", migColorScheme.B7P()));
            } else {
                if (num == C0RG.A01) {
                    String strA083 = AbstractC480029j.A08(interfaceC881248q, 2132022878);
                    MigColorScheme migColorScheme2 = this.A05;
                    String strA084 = AbstractC480029j.A08(interfaceC881248q, 2132022879);
                    DS3 ds3 = new DS3(interfaceC881248q, this, 23);
                    C24750yX.A0G(migColorScheme2, 1);
                    C5B5 c5b5 = new C5B5();
                    c5b5.A02 = strA083;
                    c5b5.A04 = true;
                    c5b5.A01 = migColorScheme2;
                    c5b5.A03 = strA084;
                    c5b5.A00 = ds3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c109255AuA01 = c5b5;
                } else if (num == C0RG.A0C) {
                    MigColorScheme migColorScheme3 = this.A05;
                    Drawable drawableA08 = AbstractC165617oR.A0D(this.A01).A08(EnumC34141dR.A1K, C2JK.SIZE_32, migColorScheme3.CsG(EnumC45781zm.A0K));
                    int iBCP = migColorScheme3.BCP();
                    c109255AuA01 = C109255Au.A01(drawableA08, new DSL(this, 0), AbstractC480029j.A08(interfaceC881248q, 2132022881), iBCP);
                } else {
                    immutableListM411of = ImmutableList.m410of();
                }
                immutableListM411of = ImmutableList.m411of((Object) c109255AuA01);
            }
        }
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC163557ke interfaceC163557keA00;
        String strA0r;
        C109835Da c109835Da;
        int i;
        int i2;
        C24750yX.A0G(c479229a, 0);
        if (this.A06 == C0RG.A01) {
            C27650CzL c27650CzL = new C27650CzL();
            C122265pH c122265pH = this.A03;
            c27650CzL.A00 = Long.parseLong(c122265pH.A06);
            C1083956z c1083956zA00 = AbstractC1083856y.A00(c122265pH.A03);
            if (c1083956zA00 == null) {
                throw AnonymousClass001.A0O();
            }
            c27650CzL.A01 = c1083956zA00;
            MigColorScheme migColorScheme = this.A05;
            c27650CzL.A03(migColorScheme);
            c27650CzL.A05 = DRS.A00(this, 103);
            c27650CzL.A09 = A06(c479229a);
            E7D e7dA05 = A05(c479229a);
            if (e7dA05 == null) {
                e7dA05 = AbstractC27822D5y.A02(EnumC34131dQ.A5w, migColorScheme, AbstractC480029j.A08(c479229a, 2132022888), 0);
            }
            c27650CzL.A01(e7dA05);
            int iIntValue = c122265pH.A02.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    i2 = 2132022897;
                } else {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    i2 = 2132022900;
                }
                c27650CzL.A05(AbstractC480029j.A08(c479229a, i2));
            } else {
                Context contextA00 = C41681s6.A00(c479229a.A06);
                List list = c122265pH.A08;
                if (list.isEmpty()) {
                    c109835Da = null;
                } else {
                    if (!c122265pH.A09 || (i = c122265pH.A00) <= 0) {
                        strA0r = " ";
                    } else {
                        strA0r = AbstractC22360AkL.A0r(contextA00.getResources(), i, R.plurals._name_removed__res_0x7f1200e5);
                        C24750yX.A0F(strA0r);
                    }
                    c109835Da = new C109835Da(strA0r, list);
                }
                c27650CzL.A03 = c109835Da;
            }
            interfaceC163557keA00 = c27650CzL.A00();
        } else {
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            C122265pH c122265pH2 = this.A03;
            c1083656wA0c.A00 = Long.parseLong(c122265pH2.A06);
            c1083656wA0c.A03 = A05(c479229a);
            C1083956z c1083956zA002 = AbstractC1083856y.A00(c122265pH2.A03);
            if (c1083956zA002 == null) {
                throw AnonymousClass001.A0O();
            }
            c1083656wA0c.A03(c1083956zA002);
            c1083656wA0c.A05(this.A05);
            DRS.A02(c1083656wA0c, this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
            c1083656wA0c.A06(A06(c479229a));
            c1083656wA0c.A07(D98.A00.A02(C41681s6.A00(c479229a.A06), c122265pH2));
            interfaceC163557keA00 = c1083656wA0c.A00();
        }
        C24750yX.A0F(interfaceC163557keA00);
        C58H c58hA05 = C58G.A05(c479229a.A06);
        c58hA05.A2P(interfaceC163557keA00);
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(c58hA05, null, C0RG.A0C, E3Z.A00(this, 25));
        return c58hA05.A2N();
    }
}
