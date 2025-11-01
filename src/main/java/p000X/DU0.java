package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DU0 implements EAN {

    /* renamed from: $t */
    public final int f1356$t;
    public final Object A00;

    public DU0(Object obj, int i) {
        this.f1356$t = i;
        this.A00 = obj;
    }

    public static Object A00(DU0 du0, Object obj) {
        C24750yX.A0G(obj, 1);
        return du0.A00;
    }

    public static void A01(C273418w c273418w, String str, String str2) {
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) c273418w.A00.get()).ACl(str, 817899599);
        COX cox = new COX(str2);
        cox.message = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC09250JqACl.CxF(cox);
        interfaceC09250JqACl.report();
    }

    @Override // p000X.EAN
    public void DBI(String str, String str2) {
        switch (this.f1356$t) {
            case 0:
                A01(((B3a) A00(this, str2)).A02, str, str2);
                break;
            case 1:
                A01(((CD4) A00(this, str2)).A01, str, str2);
                break;
            case 2:
                A01(((CDA) A00(this, str2)).A01, str, str2);
                break;
            default:
                A01(((C39642IsW) A00(this, str2)).A01, str, str2);
                break;
        }
    }

    @Override // p000X.EAN
    public void DBM(String str, Throwable th) {
        String str2;
        String str3;
        C273418w c273418w;
        switch (this.f1356$t) {
            case 1:
                str2 = "OxygenInstallSDK_UnexpectedException";
                str3 = "message";
                c273418w = ((CD4) A00(this, str)).A01;
                break;
            case 2:
                str2 = "OxygenInstallSDK_UnexpectedException";
                str3 = "message";
                c273418w = ((CDA) A00(this, str)).A01;
                break;
            default:
                throw C0RU.createAndThrow();
        }
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c273418w)).ACl(str2, 817899599);
        interfaceC09250JqACl.A8c(str3, str);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.report();
    }

    @Override // p000X.EAN
    public void softReport(String str, Throwable th) {
        C273418w c273418w;
        switch (this.f1356$t) {
            case 0:
                c273418w = ((B3a) A00(this, th)).A02;
                break;
            case 1:
                c273418w = ((CD4) A00(this, th)).A01;
                break;
            case 2:
                c273418w = ((CDA) A00(this, th)).A01;
                break;
            default:
                c273418w = ((C39642IsW) A00(this, th)).A01;
                break;
        }
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c273418w)).ACl(str, 817899599);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.report();
    }
}
