package p000X;

/* loaded from: classes9.dex */
public final class N3R {
    public final InterfaceC50553OYf A00 = AbstractC44815L6u.A0Y();

    public synchronized boolean A00(String str) {
        return this.A00.AsH(str) == EnumC46556MFh.CANCELED;
    }

    public synchronized boolean A01(String str) {
        EnumC46556MFh enumC46556MFh;
        InterfaceC50553OYf interfaceC50553OYf = this.A00;
        EnumC46556MFh enumC46556MFh2 = (EnumC46556MFh) interfaceC50553OYf.AsH(str);
        if (enumC46556MFh2 == EnumC46556MFh.FINISHED || enumC46556MFh2 == (enumC46556MFh = EnumC46556MFh.CANCELED)) {
            return false;
        }
        interfaceC50553OYf.Cju(str, enumC46556MFh);
        return true;
    }

    public synchronized boolean A02(String str) {
        if (A00(str)) {
            return false;
        }
        this.A00.Cju(str, EnumC46556MFh.FINISHED);
        return true;
    }

    public synchronized boolean A03(String str) {
        if (A00(str)) {
            return false;
        }
        this.A00.Cju(str, EnumC46556MFh.RUNNING);
        return true;
    }
}
