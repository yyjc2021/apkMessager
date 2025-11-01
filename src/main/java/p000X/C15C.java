package p000X;

import android.content.pm.ApplicationInfo;
import android.os.StrictMode;
import java.io.File;

/* renamed from: X.15C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15C extends C15G implements C15E {
    public AnonymousClass144 A00;

    @Override // p000X.C15G
    public String[] A02(String str) {
        return this.A00.A02(str);
    }

    @Override // p000X.C15G
    public int A04(StrictMode.ThreadPolicy threadPolicy, String str, int i) {
        return this.A00.A04(threadPolicy, str, i);
    }

    @Override // p000X.C15G
    public File A05(String str) {
        return this.A00.A09(str);
    }

    @Override // p000X.C15G
    public String A06() {
        return "ApplicationSoSource";
    }

    @Override // p000X.C15G
    public String A07(String str) {
        return this.A00.A07(str);
    }

    @Override // p000X.C15G
    public void A08(int i) {
        this.A00.A08(i);
    }

    @Override // p000X.C15E
    public C15G Clc(ApplicationInfo applicationInfo) {
        this.A00 = new AnonymousClass144(AnonymousClass001.A0G(applicationInfo.nativeLibraryDir), 1);
        return this;
    }

    @Override // p000X.C15G
    public String toString() {
        return AbstractC10760Rg.A0x("ApplicationSoSource", "[", this.A00.toString(), "]");
    }
}
