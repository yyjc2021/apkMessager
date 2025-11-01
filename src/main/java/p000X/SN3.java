package p000X;

/* loaded from: classes11.dex */
public abstract class SN3 extends SN4 {
    public static C59331TmP A00(String str) {
        return new C59331TmP(new C56667SNy(str));
    }

    public final C59331TmP A09(Sfh sfh) {
        SNV snv = new SNV();
        snv.A00 = sfh;
        snv.A02 = true;
        snv.A01 = null;
        return C59331TmP.A00(snv);
    }

    public final C59331TmP A0A(Sfh sfh, C1O1 c1o1, String str) {
        SNU snu = new SNU();
        snu.A00 = sfh;
        snu.A02 = str;
        snu.A01 = c1o1;
        return C59331TmP.A00(snu);
    }

    public final C59331TmP A0B(Sfh sfh, String str) {
        SNU snu = new SNU();
        snu.A00 = sfh;
        snu.A02 = str;
        snu.A01 = null;
        return C59331TmP.A00(snu);
    }

    public final C59331TmP A0C(Sfh sfh, String str) {
        SNV snv = new SNV();
        snv.A00 = sfh;
        snv.A02 = false;
        snv.A01 = str;
        return C59331TmP.A00(snv);
    }
}
