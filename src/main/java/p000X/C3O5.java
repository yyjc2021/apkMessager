package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.3O5 */
/* loaded from: classes2.dex */
public final class C3O5 implements InterfaceC164427m9 {
    public final File A00;
    public final /* synthetic */ C5KE A01;

    public C3O5(C5KE c5ke, File file) {
        C24750yX.A0G(file, 2);
        this.A01 = c5ke;
        this.A00 = file;
    }

    @Override // p000X.InterfaceC164427m9
    public C114045Wp BAi() {
        return new C114045Wp(this.A00);
    }

    @Override // p000X.InterfaceC164427m9
    public long BEF() {
        return this.A00.length();
    }

    @Override // p000X.InterfaceC164427m9
    public String getId() throws IOException {
        String canonicalPath = this.A00.getCanonicalPath();
        C24750yX.A0C(canonicalPath);
        return canonicalPath;
    }

    @Override // p000X.InterfaceC164427m9
    public long getTimestamp() {
        return this.A00.lastModified();
    }
}
