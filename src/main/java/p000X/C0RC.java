package p000X;

import android.os.Environment;
import java.io.File;

/* renamed from: X.0RC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0RC {
    public static File A00(String str) {
        synchronized (C0RC.class) {
        }
        return str == null ? Environment.getExternalStorageDirectory() : Environment.getExternalStoragePublicDirectory(str);
    }
}
