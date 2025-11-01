package p000X;

import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* renamed from: X.5Oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112485Oy implements InterfaceC164917my {
    public final int A00;
    public final InterfaceC89704Gj A01;
    public final InterfaceC90384Js A02;
    public final String A03;
    public volatile C5Oz A04 = new C5Oz(null, null);

    public C112485Oy(InterfaceC89704Gj interfaceC89704Gj, InterfaceC90384Js interfaceC90384Js, String str, int i) {
        this.A00 = i;
        this.A01 = interfaceC89704Gj;
        this.A02 = interfaceC90384Js;
        this.A03 = str;
    }

    private synchronized InterfaceC164917my A00() {
        InterfaceC164917my interfaceC164917my;
        File file;
        C5Oz c5Oz = this.A04;
        if (c5Oz.A00 == null || (file = c5Oz.A01) == null || !file.exists()) {
            if (this.A04.A00 != null && this.A04.A01 != null) {
                C0PT.A02(this.A04.A01);
            }
            File file2 = new File((File) this.A02.get(), this.A03);
            try {
                C5P2.A00(file2);
                file2.getAbsolutePath();
                this.A04 = new C5Oz(new C5P3(this.A01, file2, this.A00), file2);
            } catch (C155087Md e) {
                this.A01.Bfd(C112485Oy.class, C0RG.A02, "createRootDirectoryIfNecessary", e);
                throw e;
            }
        }
        interfaceC164917my = this.A04.A00;
        if (interfaceC164917my == null) {
            C0CO.A02(interfaceC164917my);
            throw C0RU.createAndThrow();
        }
        return interfaceC164917my;
    }

    @Override // p000X.InterfaceC164917my
    public void AFG() {
        A00().AFG();
    }

    @Override // p000X.InterfaceC164917my
    public boolean AI4(String str, Object obj) {
        return A00().AI4(str, obj);
    }

    @Override // p000X.InterfaceC164917my
    public Collection AmQ() {
        return A00().AmQ();
    }

    @Override // p000X.InterfaceC164917my
    public InterfaceC76133eY BAk(Object obj, String str) {
        return A00().BAk(obj, str);
    }

    @Override // p000X.InterfaceC164917my
    public InterfaceC164117lc BUF(Object obj, String str) {
        return A00().BUF(obj, str);
    }

    @Override // p000X.InterfaceC164917my
    public void Cjq() {
        try {
            A00().Cjq();
        } catch (IOException e) {
            InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
            if (interfaceC17310kC.BYv(6)) {
                interfaceC17310kC.mo2e(C112485Oy.class.getSimpleName(), "purgeUnexpectedResources", e);
            }
        }
    }

    @Override // p000X.InterfaceC164917my
    public long Cnv(InterfaceC164427m9 interfaceC164427m9) {
        return A00().Cnv(interfaceC164427m9);
    }

    @Override // p000X.InterfaceC164917my
    public long Cnw(String str) {
        return A00().Cnw(str);
    }

    @Override // p000X.InterfaceC164917my
    public boolean isExternal() {
        try {
            return A00().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }
}
