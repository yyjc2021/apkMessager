package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* renamed from: X.5Wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114045Wp implements InterfaceC76133eY {
    public final File A00;

    public C114045Wp(File file) {
        this.A00 = file;
    }

    @Override // p000X.InterfaceC76133eY
    public InputStream Cg3() {
        return new FileInputStream(this.A00);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C114045Wp)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C114045Wp) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC76133eY
    public long size() {
        return this.A00.length();
    }
}
