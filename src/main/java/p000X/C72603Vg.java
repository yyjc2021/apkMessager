package p000X;

import java.io.File;
import java.io.FileFilter;

/* renamed from: X.3Vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C72603Vg implements FileFilter {
    public static final /* synthetic */ C72603Vg A00 = new C72603Vg();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return file.getName().endsWith(".apk");
    }
}
