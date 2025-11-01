package p000X;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.FileUriExposedException;
import android.os.TransactionTooLargeException;

/* renamed from: X.0lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18000lS {
    public static final ClipData A00(Context context) {
        ClipData.Item itemAt;
        C24750yX.A0G(context, 0);
        Object systemService = context.getSystemService("clipboard");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null) {
                return null;
            }
            try {
                clipboardManager.setPrimaryClip(ClipData.newPlainText(null, itemAt.coerceToText(context).toString()));
                return primaryClip;
            } catch (RuntimeException e) {
                if (!(e.getCause() instanceof TransactionTooLargeException)) {
                    throw e;
                }
                C18960nH.A0H("ClipboardUtil", "ClipText is too long", e);
                return null;
            }
        } catch (SecurityException e2) {
            C18960nH.A0H("ClipboardUtil", "Failed to retrieve clipboard contents", e2);
            return null;
        }
    }

    public static final void A01(ClipData clipData, Context context) {
        C24750yX.A0G(context, 0);
        if (clipData != null) {
            Object systemService = context.getSystemService("clipboard");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            try {
                ((ClipboardManager) systemService).setPrimaryClip(clipData);
            } catch (SecurityException e) {
                C18960nH.A0H("ClipboardUtil", "Failed to restore clipboard", e);
            } catch (Exception e2) {
                if (!(e2 instanceof FileUriExposedException)) {
                    throw e2;
                }
                C18960nH.A0H("ClipboardUtil", "Failed to restore clipboard with data ", e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: SecurityException -> 0x0044, TryCatch #0 {SecurityException -> 0x0044, blocks: (B:5:0x0006, B:14:0x002f, B:7:0x000c, B:9:0x0013, B:11:0x001f, B:13:0x002b, B:12:0x0024), top: B:24:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c A[Catch: SecurityException -> 0x0044, TryCatch #0 {SecurityException -> 0x0044, blocks: (B:5:0x0006, B:14:0x002f, B:7:0x000c, B:9:0x0013, B:11:0x001f, B:13:0x002b, B:12:0x0024), top: B:24:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(Context context, String str, String str2) {
        ApplicationInfo applicationInfo;
        if (context == null || str == null) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.length() == 0) {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager != null) {
                        try {
                            applicationInfo = packageManager.getApplicationInfo(((PackageItemInfo) context.getApplicationInfo()).packageName, 0);
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        CharSequence applicationLabel = applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : context.getString(R.string.untitled);
                        str2 = applicationLabel.toString();
                    }
                }
            } catch (SecurityException e) {
                if (Build.VERSION.SDK_INT != 29) {
                    throw e;
                }
                C18960nH.A0H("ClipboardUtil", "Failed to copy to clipboard", e);
                return;
            }
        }
        ClipData clipDataNewPlainText = ClipData.newPlainText(str2, str);
        Object systemService = context.getSystemService("clipboard");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
    }
}
