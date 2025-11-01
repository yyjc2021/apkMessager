package com.facebook.msys.mcp.advancedmediatranscoderplugin;

import android.net.Uri;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.MediaTranscoder;
import com.facebook.msys.mci.TranscodeGifCompletionCallback;
import com.facebook.msys.mci.TranscodeImageCompletionCallback;
import com.facebook.msys.mci.TranscodeVideoCompletionCallback;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.msys.mci.VideoSizeEstimatorCompletionCallback;
import java.util.Map;
import p000X.AbstractC52351Ple;
import p000X.AbstractC93754aD;

/* loaded from: classes10.dex */
public class MsysAdvancedMediaTranscoderPluginPostmailbox extends Postmailbox {
    public static final String TAG = "MsysAdvancedMediaTranscoderPluginPostmailbox";

    public MsysAdvancedMediaTranscoderPluginPostmailbox(AccountSession accountSession) {
        super(accountSession);
    }

    public static MsysError populateGenericError() {
        return new MsysError(TAG, 1, null);
    }

    @Override // com.facebook.msys.mcp.advancedmediatranscoderplugin.Postmailbox
    public byte[] MsysAdvancedMediaTranscoderImpl_MsysMediaCreateTranscodeImage(Uri uri, double d, double d2, String str, Map map) throws MsysError {
        MediaTranscoder mediaTranscoder = AbstractC52351Ple.A00;
        if (mediaTranscoder != null) {
            byte[] bArrTranscodeImage = mediaTranscoder.transcodeImage(uri != null ? uri.toString() : null, d, d2, str, map);
            if (bArrTranscodeImage != null) {
                return bArrTranscodeImage;
            }
        }
        throw populateGenericError();
    }

    @Override // com.facebook.msys.mcp.advancedmediatranscoderplugin.Postmailbox
    /* renamed from: MsysAdvancedMediaTranscoderImpl_MsysMediaCreateTranscodeImageAsync */
    public void mo283xef2955b6(Uri uri, double d, double d2, String str, Map map, TranscodeImageCompletionCallback transcodeImageCompletionCallback) {
        MediaTranscoder mediaTranscoder = AbstractC52351Ple.A00;
        if (mediaTranscoder != null) {
            mediaTranscoder.transcodeImageAsync(AbstractC93754aD.A0s(uri), d, d2, str, map, transcodeImageCompletionCallback);
        }
    }

    @Override // com.facebook.msys.mcp.advancedmediatranscoderplugin.Postmailbox
    public void MsysAdvancedMediaTranscoderImpl_MsysMediaTranscodeGif(Uri uri, TranscodeGifCompletionCallback transcodeGifCompletionCallback) {
        MediaTranscoder mediaTranscoder = AbstractC52351Ple.A00;
        if (mediaTranscoder != null) {
            mediaTranscoder.transcodeGif(uri.toString(), transcodeGifCompletionCallback);
        }
    }

    @Override // com.facebook.msys.mcp.advancedmediatranscoderplugin.Postmailbox
    public void MsysAdvancedMediaTranscoderImpl_MsysMediaTranscodeVideo(Uri uri, byte[] bArr, long j, long j2, Map map, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback) {
        MediaTranscoder mediaTranscoder = AbstractC52351Ple.A00;
        if (mediaTranscoder != null) {
            mediaTranscoder.transcodeVideo(uri.toString(), null, j, j2, map, transcodeVideoCompletionCallback);
        }
    }

    @Override // com.facebook.msys.mcp.advancedmediatranscoderplugin.Postmailbox
    public void MsysAdvancedMediaTranscoderImpl_MsysMediaTranscodeVideoV2(Uri uri, VideoEdits videoEdits, long j, long j2, Map map, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback) {
        MediaTranscoder mediaTranscoder = AbstractC52351Ple.A00;
        if (mediaTranscoder != null) {
            mediaTranscoder.transcodeVideo(uri.toString(), videoEdits, j, j2, map, transcodeVideoCompletionCallback);
        }
    }

    @Override // com.facebook.msys.mcp.advancedmediatranscoderplugin.Postmailbox
    /* renamed from: MsysAdvancedMediaTranscoderImpl_MsysMediaTranscoderVideoSizeEstimator */
    public void mo284xb66eada5(Uri uri, long j, Number number, Number number2, Map map, VideoSizeEstimatorCompletionCallback videoSizeEstimatorCompletionCallback) {
        Double dValueOf = number == null ? null : Double.valueOf(number.doubleValue());
        Double dValueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
        MediaTranscoder mediaTranscoder = AbstractC52351Ple.A00;
        if (mediaTranscoder != null) {
            mediaTranscoder.estimateVideoSize(uri.toString(), j, dValueOf, dValueOf2, map, videoSizeEstimatorCompletionCallback);
        }
    }
}
