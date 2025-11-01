package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HGt */
/* loaded from: classes7.dex */
public final class C36155HGt implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2072$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C36155HGt(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2072$t = i2;
        this.A01 = obj4;
        this.A02 = obj;
        this.A00 = i;
        this.A04 = obj2;
        this.A03 = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QMI qmi;
        if (this.f2072$t != 0) {
            EMP emp = (EMP) this.A01;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A03;
            int i = this.A00;
            G3O g3o = (G3O) this.A04;
            C22795Arn c22795Arn = (C22795Arn) obj;
            C44811xz c44811xz = emp.A05;
            if (c44811xz == null) {
                return null;
            }
            String str = c22795Arn.A06;
            C51b c51b = C51b.A03;
            ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0L;
            int i2 = c22795Arn.A01;
            int iA00 = AbstractC33282Fmw.A00(g3o.A01);
            C24750yX.A0H(str, 0, interfaceC36423HSd);
            c44811xz.A02(fbUserSession, new EFT(null, null, clientDataSourceIdentifier, c51b, interfaceC36423HSd, C18N.A0c(), null, null, str, str, i2, i, iA00, false, false));
            return null;
        }
        TUX[] tuxArr = (TUX[]) this.A01;
        C58702TbE c58702TbE = (C58702TbE) this.A02;
        int i3 = this.A00;
        InterfaceC60176UCg interfaceC60176UCg = (InterfaceC60176UCg) this.A04;
        int[] iArr = (int[]) this.A03;
        AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
        int length = tuxArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            TUX tux = tuxArr[i4];
            int i6 = i5 + 1;
            C24750yX.A0F(tux);
            Object objB4Q = tux.B4Q();
            C58448TGh c58448TGh = objB4Q instanceof C58448TGh ? (C58448TGh) objB4Q : null;
            EnumC56738STv enumC56738STvAvp = interfaceC60176UCg.Avp();
            abstractC58758TcA.A06(tux, 0.0f, (c58448TGh == null || (qmi = c58448TGh.A01) == null) ? c58702TbE.A01.A87(enumC56738STvAvp, 0, i3 - tux.A01) : qmi.A00(enumC56738STvAvp, i3 - tux.A01), iArr[i5]);
            i4++;
            i5 = i6;
        }
        return C0Es.A00;
    }
}
