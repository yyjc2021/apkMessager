package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NmN implements C4G3 {
    public static final C47146Md9 A02 = new C47146Md9();
    public static volatile C4G3 A03;
    public C28841Gl A00;
    public File A01;

    public NmN() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4G3
    public File BAj(String str) {
        C24750yX.A0G(str, 0);
        File fileAWa = this.A01;
        if (fileAWa == null) {
            C28841Gl c28841Gl = this.A00;
            C54872cV c54872cV = AbstractC47496Mj5.A00;
            C24750yX.A0D(c54872cV);
            fileAWa = c28841Gl.AWa(c54872cV);
            this.A01 = fileAWa;
        }
        C24750yX.A0F(fileAWa);
        return AnonymousClass001.A0F(fileAWa, str);
    }

    @Override // p000X.C4G3
    public File BUH(String str) {
        C24750yX.A0G(str, 0);
        return BAj(str);
    }

    @Override // p000X.C4G3
    public void Co3(String str) {
        C24750yX.A0G(str, 0);
        File fileBAj = BAj(str);
        if (fileBAj.exists()) {
            fileBAj.delete();
        }
    }
}
