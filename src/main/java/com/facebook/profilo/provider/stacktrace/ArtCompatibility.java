package com.facebook.profilo.provider.stacktrace;

import android.content.Context;
import android.os.Build;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import com.facebook.common.dextricks.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class ArtCompatibility {
    public static final AtomicReference sIsCompatible;

    public static native boolean nativeCheck(int i);

    static {
        C20050pB.loadLibrary("profilo_stacktrace");
        sIsCompatible = new AtomicReference(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x013c  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, java.util.concurrent.atomic.AtomicReference] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isCompatible(Context context) {
        boolean zNativeCheck;
        if (Build.VERSION.SDK_INT > 28) {
            return false;
        }
        ?? r2 = sIsCompatible;
        Boolean bool = (Boolean) r2.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            File filesDir = context.getFilesDir();
            String str = Build.VERSION.RELEASE;
            File file = new File(filesDir, AbstractC10760Rg.A0Z("ProfiloArtUnwindcCompat_", str));
            try {
                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        zNativeCheck = AnonymousClass001.A1P(fileInputStream.read(), 49);
                        fileInputStream.close();
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                } else {
                    switch (str.hashCode()) {
                        case 57:
                            if (!str.equals("9")) {
                                zNativeCheck = false;
                                break;
                            } else {
                                zNativeCheck = nativeCheck(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                                break;
                            }
                        case 52407:
                            if (str.equals("5.0")) {
                                zNativeCheck = nativeCheck(1024);
                                break;
                            }
                            break;
                        case 52408:
                            if (str.equals("5.1")) {
                                zNativeCheck = nativeCheck(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                break;
                            }
                            break;
                        case 53368:
                            if (str.equals("6.0")) {
                                zNativeCheck = nativeCheck(16);
                                break;
                            }
                            break;
                        case 54329:
                            if (str.equals("7.0")) {
                                zNativeCheck = nativeCheck(32);
                                break;
                            }
                            break;
                        case 54330:
                            if (str.equals("7.1")) {
                                zNativeCheck = nativeCheck(64);
                                break;
                            }
                            break;
                        case 56251:
                            if (str.equals("9.0")) {
                                zNativeCheck = nativeCheck(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 50364602:
                            if (str.equals("5.0.1")) {
                                zNativeCheck = nativeCheck(1024);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 50364603:
                            if (str.equals("5.0.2")) {
                                zNativeCheck = nativeCheck(1024);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 50365562:
                            if (str.equals("5.1.0")) {
                                zNativeCheck = nativeCheck(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 50365563:
                            if (str.equals("5.1.1")) {
                                zNativeCheck = nativeCheck(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 51288123:
                            if (str.equals("6.0.1")) {
                                zNativeCheck = nativeCheck(16);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 52211643:
                            if (str.equals("7.0.0")) {
                                zNativeCheck = nativeCheck(32);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 52212604:
                            if (str.equals("7.1.0")) {
                                zNativeCheck = nativeCheck(64);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        case 52212605:
                            if (str.equals("7.1.1")) {
                                zNativeCheck = nativeCheck(128);
                                break;
                            }
                            break;
                        case 52212606:
                            if (str.equals("7.1.2")) {
                                zNativeCheck = nativeCheck(256);
                                break;
                            }
                            break;
                        case 53135164:
                            if (str.equals("8.0.0")) {
                                zNativeCheck = nativeCheck(4096);
                                break;
                            }
                            break;
                        case 53136125:
                            if (str.equals("8.1.0")) {
                                zNativeCheck = nativeCheck(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                break;
                            }
                            break;
                        case 54058685:
                            if (str.equals("9.0.0")) {
                                zNativeCheck = nativeCheck(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                                break;
                            }
                            zNativeCheck = false;
                            break;
                        default:
                            zNativeCheck = false;
                            break;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(zNativeCheck ? 49 : 48);
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        fileOutputStream.close();
                        throw th2;
                    }
                }
                return !AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(r2, null, Boolean.valueOf(zNativeCheck)) ? ((Boolean) r2.get()).booleanValue() : zNativeCheck;
            } catch (Throwable th3) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(r2, th3);
                throw r2;
            }
        } catch (IOException unused) {
            return false;
        }
    }
}
