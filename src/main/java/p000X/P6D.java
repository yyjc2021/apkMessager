package p000X;

import android.net.Uri;
import com.facebook.msys.mci.TranscodeVideoCompletionCallback;
import com.facebook.msys.mci.transcoder.DefaultMediaTranscoder;
import java.util.List;

/* loaded from: classes10.dex */
public final class P6D extends AbstractC54560RAv {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ int A05;
    public final /* synthetic */ Uri A06;
    public final /* synthetic */ TranscodeVideoCompletionCallback A07;
    public final /* synthetic */ DefaultMediaTranscoder A08;

    public P6D(Uri uri, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, int i, int i2, int i3, int i4, int i5, int i6) {
        this.A08 = defaultMediaTranscoder;
        this.A07 = transcodeVideoCompletionCallback;
        this.A06 = uri;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A02 = i6;
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        C24750yX.A0G(list, 0);
        if (list.size() != 1) {
            C18960nH.A0N("DefaultMediaTranscoder", "transcodeVideo: onCompleted - Transcoding operation produced multiple output files (%s)", AnonymousClass001.A1Z(list.size()));
        }
        C53774Qan c53774Qan = (C53774Qan) list.get(0);
        DefaultMediaTranscoder.A04(this.A07, this.A08, c53774Qan, this.A01, this.A00, this.A05, this.A04, this.A03, this.A02);
    }

    @Override // p000X.InterfaceC55970RtT
    public /* bridge */ /* synthetic */ void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H("DefaultMediaTranscoder", "transcodeVideo onException - TranscodeUtil.transcode() failed", th);
        DefaultMediaTranscoder.A05(this.A07, this.A08, th, 9, this.A01, this.A00, this.A03, this.A02);
    }
}
