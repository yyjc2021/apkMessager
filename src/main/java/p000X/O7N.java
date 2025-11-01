package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class O7N implements Runnable {
    public static final String __redex_internal_original_name = "RageShakeListenerFragment$1";
    public final /* synthetic */ LLP A00;

    public O7N(LLP llp) {
        this.A00 = llp;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IOException {
        LLA lla;
        Dialog dialog;
        HashMap mapA0w;
        BrowserLiteCallback browserLiteCallback;
        Intent intent;
        Uri uriFromFile;
        Uri data;
        LLP llp = this.A00;
        Fragment fragmentA0a = llp.getParentFragmentManager().A0a("BROWSER_LITE_FRAGMENT_TAG");
        String string = (!(fragmentA0a instanceof LLK) || (data = ((LLK) fragmentA0a).getIntent().getData()) == null) ? "Unknown URL" : data.toString();
        FragmentActivity activity = llp.getActivity();
        if (activity != null) {
            File fileAZT = AbstractC28831Gk.A00(activity).AZT(null, 1914163169);
            try {
                try {
                    C5P2.A00(fileAZT);
                    File fileA0F = AnonymousClass001.A0F(fileAZT, "bugreport");
                    try {
                        C5P2.A00(fileA0F);
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        boolean z = activity instanceof Activity;
                        if (z) {
                            Activity parent = activity;
                            if (activity.getParent() != null) {
                                parent = activity.getParent();
                            }
                            View viewA0B = AbstractC22355AkG.A0B(parent);
                            Bitmap bitmapCreateBitmap = null;
                            try {
                                bitmapCreateBitmap = Bitmap.createBitmap(viewA0B.getWidth(), viewA0B.getHeight(), Bitmap.Config.ARGB_8888);
                                viewA0B.draw(new Canvas(bitmapCreateBitmap));
                            } catch (Exception e) {
                                NBY.A01.A05("exception while taking screenshot: %s", e.getMessage());
                            }
                            if (bitmapCreateBitmap != null) {
                                File fileA0F2 = AnonymousClass001.A0F(fileA0F, "screenshot.png");
                                AbstractC44812L6r.A1T(fileA0F2);
                                FileOutputStream fileOutputStreamA0b = null;
                                try {
                                    try {
                                        fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F2);
                                        try {
                                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamA0b);
                                            uriFromFile = Uri.fromFile(fileA0F2);
                                            try {
                                                fileOutputStreamA0b.close();
                                            } catch (IOException e2) {
                                                C18960nH.A0J("BugReportFileUtil", "unable to close file output stream", e2);
                                            }
                                        } catch (IOException unused) {
                                            NBY.A01.A05("unable to write screenshot to %s", fileA0F2.getAbsolutePath());
                                            try {
                                                fileOutputStreamA0b.close();
                                            } catch (IOException e3) {
                                                C18960nH.A0J("BugReportFileUtil", "unable to close file output stream", e3);
                                            }
                                            uriFromFile = null;
                                            mapA0w2.put("screenshot_uri", uriFromFile);
                                            HashMap mapA0w3 = AnonymousClass001.A0w();
                                            mapA0w3.put("webview_url", string);
                                            mapA0w2.put("additional_misc_info", mapA0w3);
                                            mapA0w2.put("raw_view_description_file_uri", null);
                                            mapA0w = AnonymousClass001.A0w();
                                            if (z) {
                                                mapA0w.put(AbstractC76793hO.A00(72), intent.getExtras().toString());
                                            }
                                            mapA0w2.put("debug_info_map", mapA0w);
                                            browserLiteCallback = NOT.A00().A04;
                                            if (browserLiteCallback != null) {
                                            }
                                            lla = llp.A00;
                                            if (lla != null) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    } catch (IOException unused2) {
                                        fileOutputStreamA0b = null;
                                    }
                                    mapA0w2.put("screenshot_uri", uriFromFile);
                                } catch (Throwable th) {
                                    try {
                                        fileOutputStreamA0b.close();
                                        throw th;
                                    } catch (IOException e4) {
                                        C18960nH.A0J("BugReportFileUtil", "unable to close file output stream", e4);
                                        throw th;
                                    }
                                }
                            }
                        }
                        HashMap mapA0w32 = AnonymousClass001.A0w();
                        mapA0w32.put("webview_url", string);
                        mapA0w2.put("additional_misc_info", mapA0w32);
                        mapA0w2.put("raw_view_description_file_uri", null);
                        mapA0w = AnonymousClass001.A0w();
                        if (z && (intent = activity.getIntent()) != null && intent.getExtras() != null) {
                            mapA0w.put(AbstractC76793hO.A00(72), intent.getExtras().toString());
                        }
                        mapA0w2.put("debug_info_map", mapA0w);
                        browserLiteCallback = NOT.A00().A04;
                        if (browserLiteCallback != null) {
                            try {
                                browserLiteCallback.CNo(mapA0w2);
                            } catch (RemoteException e5) {
                                C18960nH.A0J("BrowserLiteCallbacker", "Error in handleRageShake", e5);
                            }
                        }
                    } catch (C155087Md unused3) {
                        NBY.A01.A05("unable to create directory: %s", fileA0F.getAbsolutePath());
                    }
                } catch (IOException unused4) {
                    NBY.A01.A05("unable to get canonical path for directory", fileAZT.getPath());
                }
            } catch (C155087Md unused5) {
                NBY.A01.A05("unable to create directory ", fileAZT.getCanonicalPath());
            }
        }
        lla = llp.A00;
        if (lla != null || (dialog = lla.mDialog) == null) {
            return;
        }
        dialog.dismiss();
    }
}
