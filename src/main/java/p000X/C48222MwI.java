package p000X;

import java.io.File;

@Deprecated
/* renamed from: X.MwI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48222MwI {
    public boolean A00(File file) {
        String[] list;
        if (!file.exists()) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.canWrite()) {
            return false;
        }
        if (file.isDirectory() && (list = file.list()) != null && list.length > 0) {
            return false;
        }
        try {
            return file.delete();
        } catch (SecurityException e) {
            AbstractC19000nL.A04("FileWrapper", "Security exception occurred during file deletion", e);
            return false;
        }
    }
}
