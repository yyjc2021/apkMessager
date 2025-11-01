package p000X;

import android.net.Uri;
import com.facebook.msys.mci.TranscodeVideoCompletionCallback;
import com.facebook.msys.mci.transcoder.DefaultMediaTranscoder;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import java.util.List;

/* loaded from: classes10.dex */
public final class RCR implements InterfaceC55944Rsv {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ int A05;
    public final /* synthetic */ Uri A06;
    public final /* synthetic */ TranscodeVideoCompletionCallback A07;
    public final /* synthetic */ DefaultMediaTranscoder A08;
    public final /* synthetic */ C53733QZw A09;

    public RCR(Uri uri, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, C53733QZw c53733QZw, int i, int i2, int i3, int i4, int i5, int i6) {
        this.A08 = defaultMediaTranscoder;
        this.A07 = transcodeVideoCompletionCallback;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = i3;
        this.A02 = i4;
        this.A06 = uri;
        this.A09 = c53733QZw;
        this.A05 = i5;
        this.A04 = i6;
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void BtM(Object obj) {
        Throwable th = (Throwable) obj;
        C24750yX.A0G(th, 0);
        DefaultMediaTranscoder.A05(this.A07, this.A08, th, 6, this.A01, this.A00, this.A03, this.A02);
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void C4a(Object obj) {
        Throwable th = (Throwable) obj;
        C24750yX.A0G(th, 0);
        DefaultMediaTranscoder.A05(this.A07, this.A08, th, 5, this.A01, this.A00, this.A03, this.A02);
    }

    @Override // p000X.InterfaceC55944Rsv
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC55944Rsv
    public void onStart() {
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        QPc qPc = (QPc) obj;
        C24750yX.A0G(qPc, 0);
        DefaultMediaTranscoder defaultMediaTranscoder = this.A08;
        QuickPerformanceLogger quickPerformanceLogger = defaultMediaTranscoder.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(this.A03, this.A02, "mci_video_uploader_result", qPc.toString());
        }
        List list = qPc.A02;
        if (!list.isEmpty()) {
            if (list.size() != 1) {
                C18960nH.A0N("DefaultMediaTranscoder", "transcodeVideoWithMediaUploader: onSuccess - Transcoding operation produced multiple output files (%s)", AnonymousClass001.A1Z(list.size()));
            }
            DefaultMediaTranscoder.A04(this.A07, defaultMediaTranscoder, (C53774Qan) AbstractC50864Ofz.A0z(list), this.A01, this.A00, this.A05, this.A04, this.A03, this.A02);
            return;
        }
        String path = this.A06.getPath();
        if (path == null) {
            throw AnonymousClass001.A0O();
        }
        File fileA0G = AnonymousClass001.A0G(path);
        C53733QZw c53733QZw = this.A09;
        long j = c53733QZw.A08;
        int i = this.A01;
        int i2 = this.A00;
        long j2 = c53733QZw.A06;
        long j3 = c53733QZw.A07 * 1000;
        DefaultMediaTranscoder.A04(this.A07, defaultMediaTranscoder, new C53774Qan(null, new C53926Qj3(), null, PfR.A04, fileA0G, null, 0.0d, i, i2, 0, j, j, j2, j3, -1L, true), i, i2, this.A05, this.A04, this.A03, this.A02);
    }
}
