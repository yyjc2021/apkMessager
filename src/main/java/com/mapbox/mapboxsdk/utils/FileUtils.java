package com.mapbox.mapboxsdk.utils;

import android.os.AsyncTask;
import com.mapbox.mapboxsdk.log.Logger;
import java.io.File;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class FileUtils {
    public static final String TAG = "Mbgl-FileUtils";

    public class CheckFileReadPermissionTask extends AsyncTask {
        public final OnCheckFileReadPermissionListener listener;

        public CheckFileReadPermissionTask(OnCheckFileReadPermissionListener onCheckFileReadPermissionListener) {
            this.listener = onCheckFileReadPermissionListener;
        }

        @Override // android.os.AsyncTask
        public Boolean doInBackground(File... fileArr) {
            try {
                return Boolean.valueOf(fileArr[0].canRead());
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            this.listener.onError();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            OnCheckFileReadPermissionListener onCheckFileReadPermissionListener = this.listener;
            if (zBooleanValue) {
                onCheckFileReadPermissionListener.onReadPermissionGranted();
            } else {
                onCheckFileReadPermissionListener.onError();
            }
        }
    }

    public class CheckFileWritePermissionTask extends AsyncTask {
        public final OnCheckFileWritePermissionListener listener;

        public CheckFileWritePermissionTask(OnCheckFileWritePermissionListener onCheckFileWritePermissionListener) {
            this.listener = onCheckFileWritePermissionListener;
        }

        @Override // android.os.AsyncTask
        public Boolean doInBackground(File... fileArr) {
            try {
                return Boolean.valueOf(fileArr[0].canWrite());
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            this.listener.onError();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            OnCheckFileWritePermissionListener onCheckFileWritePermissionListener = this.listener;
            if (zBooleanValue) {
                onCheckFileWritePermissionListener.onWritePermissionGranted();
            } else {
                onCheckFileWritePermissionListener.onError();
            }
        }
    }

    public interface OnCheckFileReadPermissionListener {
        void onError();

        void onReadPermissionGranted();
    }

    public interface OnCheckFileWritePermissionListener {
        void onError();

        void onWritePermissionGranted();
    }

    public static void deleteFile(final String str) {
        new Thread(new Runnable() { // from class: com.mapbox.mapboxsdk.utils.FileUtils.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    File fileA0G = AnonymousClass001.A0G(str);
                    if (fileA0G.exists()) {
                        if (fileA0G.delete()) {
                            Logger.m429d(FileUtils.TAG, AbstractC10760Rg.A0Z("File deleted to save space: ", str));
                        } else {
                            Logger.m431e(FileUtils.TAG, AbstractC10760Rg.A0Z("Failed to delete file: ", str));
                        }
                    }
                } catch (Exception e) {
                    Logger.m432e(FileUtils.TAG, "Failed to delete file: ", e);
                }
            }
        }).start();
    }
}
