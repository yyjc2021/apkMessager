package p000X;

import java.io.File;
import java.io.FileFilter;

/* renamed from: X.RJb */
/* loaded from: classes10.dex */
public final class C54702RJb implements FileFilter {
    public static final C54702RJb A00 = new C54702RJb();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        String name = file.getName();
        C24750yX.A0C(name);
        return AbstractC22352AkD.A0y("cpu[0-9]+").A08(name);
    }
}
