package com.facebook.msys.mci;

import android.content.Context;
import com.facebook.common.dextricks.Constants;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import p000X.C18960nH;
import p000X.C42151sz;

/* loaded from: classes2.dex */
public class DatabaseUtils {
    public static final DatabaseUtils $redex_init_class = null;

    static {
        C42151sz.A00();
    }

    public static boolean copyAssetToFile(Context context, String str, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str, 2);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            fileOutputStream.close();
                            inputStreamOpen.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0S("com.facebook.msys.mci.DatabaseUtils", e, "Unable to copy asset to a file.");
            return false;
        }
    }

    public static native int restoreFromExistingDatabase(SqliteHolder sqliteHolder, String str);
}
