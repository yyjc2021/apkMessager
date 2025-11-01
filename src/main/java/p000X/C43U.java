package p000X;

import org.apache.http.client.HttpResponseException;

/* renamed from: X.43U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C43U implements C4ZC {
    @Override // p000X.C4ZC
    public C871843s BQo(C30631Ou c30631Ou, C43S c43s, AbstractC78133k5 abstractC78133k5) throws C79183m8, HttpResponseException, C79333mP {
        if (abstractC78133k5.A19() == EnumC39391nP.A09) {
            return C871843s.A02;
        }
        abstractC78133k5.A22();
        if (!"code".equals(abstractC78133k5.A1q())) {
            C83703uc c83703ucA1h = abstractC78133k5.A1h();
            C79333mP c79333mP = new C79333mP("Invalid format. 'code' node not found.", (Throwable) null);
            c79333mP._location = c83703ucA1h;
            throw c79333mP;
        }
        int iA15 = abstractC78133k5.A15();
        if (iA15 == -1) {
            C83703uc c83703ucA1h2 = abstractC78133k5.A1h();
            C79333mP c79333mP2 = new C79333mP("Invalid format. 'code' value not found.", (Throwable) null);
            c79333mP2._location = c83703ucA1h2;
            throw c79333mP2;
        }
        abstractC78133k5.A22();
        abstractC78133k5.A22();
        abstractC78133k5.A22();
        if (!"body".equals(abstractC78133k5.A1q())) {
            C83703uc c83703ucA1h3 = abstractC78133k5.A1h();
            C79333mP c79333mP3 = new C79333mP("Invalid format. 'body' node not found.", (Throwable) null);
            c79333mP3._location = c83703ucA1h3;
            throw c79333mP3;
        }
        abstractC78133k5.A22();
        C871643q c871643q = new C871643q();
        ((AbstractC91864Qo) c871643q).A00 = abstractC78133k5;
        ((C4NF) c871643q).A00 = 0;
        c30631Ou.A06(c871643q, iA15);
        return new C871843s(c871643q, iA15);
    }

    @Override // p000X.C4ZC
    public void CjE(C06T c06t) {
    }
}
