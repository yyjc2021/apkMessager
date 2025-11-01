package p000X;

import java.io.File;
import java.util.regex.Pattern;

/* renamed from: X.40b */
/* loaded from: classes3.dex */
public final class C863040b extends AbstractC91024Mt {
    public final C44P A00;
    public final C40X A01;
    public final File A02;
    public final String A03;
    public final Pattern A04;
    public final boolean A05;

    public C863040b(C44P c44p, C40F c40f, C40X c40x, File file, String str, boolean z) {
        super(c40f, file);
        this.A04 = Pattern.compile("<falco_acs_placeholder_claim>");
        this.A02 = file;
        this.A01 = c40x;
        this.A00 = c44p;
        this.A03 = str;
        this.A05 = z;
    }

    @Override // p000X.C4ZX
    public String Ani() {
        return this.A03;
    }

    @Override // p000X.C4ZX
    public boolean D8S() {
        return this.A05;
    }
}
