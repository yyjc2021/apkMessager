package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Writer;

/* renamed from: X.7Dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C153067Dr extends AbstractC91024Mt {
    public ByteArrayOutputStream A00;

    @Override // p000X.AbstractC91024Mt
    public C42L A00() {
        return C40Y.A01().A02(this.A00);
    }

    @Override // p000X.AbstractC91024Mt
    public void A01() {
    }

    @Override // p000X.AbstractC91024Mt
    public void A02() {
        this.A00.reset();
    }

    @Override // p000X.AbstractC91024Mt
    public void A04(Writer writer) throws IOException {
        writer.write(this.A00.toString());
    }

    @Override // p000X.C4ZX
    public String Ani() {
        return "";
    }

    @Override // p000X.C4ZX
    public boolean D8S() {
        return false;
    }
}
