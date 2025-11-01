package com.mapbox.mapboxsdk.http;

import android.content.res.AssetManager;
import android.os.AsyncTask;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.log.Logger;
import java.io.IOException;
import java.io.InputStream;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public class LocalRequestTask extends AsyncTask {
    public static final String TAG = "Mbgl-LocalRequestTask";
    public OnLocalRequestResponse requestResponse;

    public interface OnLocalRequestResponse {
        void onResponse(byte[] bArr);
    }

    public LocalRequestTask(OnLocalRequestResponse onLocalRequestResponse) {
        this.requestResponse = onLocalRequestResponse;
    }

    public static byte[] loadFile(AssetManager assetManager, String str) throws Throwable {
        byte[] bArr;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = assetManager.open(str);
                try {
                    bArr2 = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr2);
                    try {
                        inputStreamOpen.close();
                        return bArr2;
                    } catch (IOException e) {
                        logFileError(e);
                        return bArr2;
                    }
                } catch (IOException e2) {
                    e = e2;
                    bArr = bArr2;
                    inputStream = inputStreamOpen;
                    logFileError(e);
                    if (inputStream == null) {
                        return bArr;
                    }
                    try {
                        inputStream.close();
                        return bArr;
                    } catch (IOException e3) {
                        logFileError(e3);
                        return bArr;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            throw th;
                        } catch (IOException e4) {
                            logFileError(e4);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                bArr = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void logFileError(Exception exc) {
        Logger.m432e(TAG, "Load file failed", exc);
        MapStrictMode.strictModeViolation("Load file failed", exc);
    }

    @Override // android.os.AsyncTask
    public byte[] doInBackground(String... strArr) {
        return loadFile(AbstractC50865Og0.A0M().getAssets(), AbstractC10760Rg.A0Z("integration/", strArr[0].substring(8).replaceAll("%20", " ").replaceAll("%2c", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)));
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(byte[] bArr) {
        OnLocalRequestResponse onLocalRequestResponse;
        super.onPostExecute((LocalRequestTask) bArr);
        if (bArr == null || (onLocalRequestResponse = this.requestResponse) == null) {
            return;
        }
        onLocalRequestResponse.onResponse(bArr);
    }
}
