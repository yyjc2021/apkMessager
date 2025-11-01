package p000X;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.RJe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54705RJe implements FilenameFilter {
    public static final C54705RJe A00 = new C54705RJe();

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        C24750yX.A0G(str, 1);
        return C24750yX.A0W("preview_audio_", 1, str) && AbstractC44810L6p.A1a(".wav", str);
    }
}
