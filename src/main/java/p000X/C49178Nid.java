package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.Nid */
/* loaded from: classes9.dex */
public final class C49178Nid implements InterfaceC55792Rpi {
    public final /* synthetic */ C47888Mpy A00;

    public C49178Nid(C47888Mpy c47888Mpy) {
        this.A00 = c47888Mpy;
    }

    @Override // p000X.InterfaceC55792Rpi
    public void C5a(Exception exc) {
        C47888Mpy c47888Mpy = this.A00;
        C118825ig c118825ig = c47888Mpy.A01;
        C49307Nlm.A00(c47888Mpy.A00, c118825ig, new C44871L9k(AbstractC16250gj.A1H(c118825ig, null, "Error in capturing photo")));
    }

    @Override // p000X.InterfaceC55792Rpi
    public void C5b(File file) throws IOException {
        C24750yX.A0G(file, 0);
        file.getCanonicalFile();
        C47888Mpy c47888Mpy = this.A00;
        String strA0e = AbstractC44811L6q.A0e(file);
        C118825ig c118825ig = c47888Mpy.A01;
        C49307Nlm.A00(c47888Mpy.A00, c118825ig, new C44871L9k(AbstractC16250gj.A1H(c118825ig, strA0e, null)));
    }
}
