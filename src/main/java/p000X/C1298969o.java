package p000X;

import android.content.Context;

/* renamed from: X.69o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1298969o implements C68G {
    public final Context A00;
    public final InterfaceC21907AcR A02 = C1299069p.A00;
    public final C0K4 A01 = AnonymousClass016.A01(new C186528qB(this, 4));

    public C1298969o(Context context) {
        this.A00 = context;
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return this.A02;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC163177k1, 5);
        InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
        C7FR c7frApg = interfaceC113135SiB8s != null ? interfaceC113135SiB8s.Apg() : null;
        String strApe = interfaceC165077nI.Ape(i);
        if (strApe == null && (c7frApg == null || (strApe = c7frApg.A0A("forwarded_from_thread_name")) == null)) {
            strApe = "";
        }
        String strApf = interfaceC165077nI.Apf(i);
        if (strApf == null && (c7frApg == null || (strApf = c7frApg.A0A("forwarded_from_thread_url")) == null)) {
            strApf = "";
        }
        return new C130736Db((String) this.A01.getValue(), interfaceC165077nI.Apd(i), strApe, strApf, interfaceC165077nI.BXo(i) || (strApe.length() > 0 && strApf.length() > 0), false);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
