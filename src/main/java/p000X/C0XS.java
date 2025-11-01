package p000X;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.0XS, reason: invalid class name */
/* loaded from: classes.dex */
public enum C0XS {
    A08("ROOT_PATH", "root-path", false),
    A07("FILES_PATH", "files-path", true),
    A03("CACHE_PATH", "cache-path", true),
    A06("EXTERNAL_PATH", "external-path", false),
    A05("EXTERNAL_FILES_PATH", "external-files-path", false),
    A04("EXTERNAL_CACHE_PATH", "external-cache-path", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF99("EXTERNAL_MEDIA_PATH", "external-media-path", false);

    public final int mCaskConfigId;
    public final boolean mIsPrivate;
    public final String mTagName;
    public static final File A01 = AnonymousClass001.A0G("/");
    public static final HashMap A00 = AnonymousClass001.A0w();

    static {
        for (C0XS c0xs : values()) {
            A00.put(c0xs.mTagName, c0xs);
        }
    }

    C0XS(String str, String str2, boolean z) {
        this.mTagName = str2;
        this.mIsPrivate = z;
        this.mCaskConfigId = i;
    }

    public File A00(Context context) {
        switch (this) {
            case A08:
                return A01;
            case A07:
                return context.getFilesDir();
            case A03:
                return context.getCacheDir();
            case A06:
                return Environment.getExternalStorageDirectory();
            case A05:
                return context.getExternalFilesDir(null);
            case A04:
                return context.getExternalCacheDir();
            case EF99:
                File[] externalMediaDirs = context.getExternalMediaDirs();
                if (externalMediaDirs == null || externalMediaDirs.length < 1) {
                    throw AnonymousClass001.A0P("No external media directories found");
                }
                return externalMediaDirs[0];
            default:
                return null;
        }
    }
}
