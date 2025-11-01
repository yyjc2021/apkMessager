package p000X;

import com.facebook.storage.cask.fbapps.FBCask;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.3Tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72203Tm implements InterfaceC884049y {
    public C273418w A00;
    public C4DH A01;
    public C2OR A02;
    public C32471a2 A03;

    private final C2OR A00(C2OR c2or) {
        if (c2or == null) {
            return this.A02;
        }
        if (c2or.A00 != null) {
            return c2or;
        }
        C2OQ c2oq = new C2OQ();
        c2oq.A01 = c2or.A01;
        Iterator itA12 = AnonymousClass001.A12(c2or.A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2oq.A02(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        C32471a2 c32471a2 = this.A03;
        C24750yX.A0G(c32471a2, 0);
        c2oq.A02("__scope__", c32471a2.A01);
        c2oq.A00 = c32471a2;
        return new C2OR(c2oq);
    }

    @Override // p000X.InterfaceC89024Dd
    public InterfaceC883849v AII(C4KT c4kt) {
        C24750yX.A0G(c4kt, 0);
        return ((FBCask) C273418w.A0D(this.A00)).AII(c4kt);
    }

    @Override // p000X.C46H
    public File AWZ(C2OR c2or, C32471a2 c32471a2, int i) {
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).AWZ(A00(c2or), c32471a2, i);
    }

    @Override // p000X.C46H
    public File AWa(C54872cV c54872cV) {
        C24750yX.A0G(c54872cV, 0);
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).AZT(this.A02, c54872cV.A00);
    }

    @Override // p000X.C46H
    @NeverInline
    public File AZS(int i) {
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).AZT(this.A02, i);
    }

    @Override // p000X.C46H
    public File AZT(C2OR c2or, int i) {
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).AZT(A00(c2or), i);
    }

    @Override // p000X.InterfaceC884049y
    public C4DH Aw0() {
        return this.A01;
    }

    @Override // p000X.C46H
    public String BC0() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C46H
    public File BOn(C2OR c2or, C32471a2 c32471a2, int i) {
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).BOn(A00(c2or), c32471a2, i);
    }

    @Override // p000X.C46H
    public File BOo(int i) {
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).BOp(this.A02, i);
    }

    @Override // p000X.C46H
    public File BOp(C2OR c2or, int i) {
        return ((AbstractC89554Fs) C273418w.A0D(this.A00)).BOp(A00(c2or), i);
    }

    @Override // p000X.InterfaceC89024Dd
    public void Cc2(C1S5 c1s5, C4KT c4kt) {
    }
}
