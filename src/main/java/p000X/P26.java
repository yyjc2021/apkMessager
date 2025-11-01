package p000X;

import android.net.Uri;
import com.facebook.msys.mci.TranscodeVideoCompletionCallback;
import com.facebook.msys.mci.transcoder.DefaultMediaTranscoder;

/* loaded from: classes10.dex */
public final class P26 extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DefaultMediaTranscoder$transcodeVideoWithMediaUploader$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ int A05;
    public final /* synthetic */ Uri A06;
    public final /* synthetic */ Uri A07;
    public final /* synthetic */ InterfaceC56076RvQ A08;
    public final /* synthetic */ TranscodeVideoCompletionCallback A09;
    public final /* synthetic */ DefaultMediaTranscoder A0A;
    public final /* synthetic */ C52666PrJ A0B;
    public final /* synthetic */ C53733QZw A0C;
    public final /* synthetic */ C53734QZx A0D;
    public final /* synthetic */ boolean A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P26(Uri uri, Uri uri2, InterfaceC56076RvQ interfaceC56076RvQ, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, C52666PrJ c52666PrJ, C53733QZw c53733QZw, C53734QZx c53734QZx, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super("mediaUploaderImpl");
        this.A0A = defaultMediaTranscoder;
        this.A09 = transcodeVideoCompletionCallback;
        this.A06 = uri;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = i3;
        this.A04 = i4;
        this.A0B = c52666PrJ;
        this.A0D = c53734QZx;
        this.A0C = c53733QZw;
        this.A08 = interfaceC56076RvQ;
        this.A03 = i5;
        this.A02 = i6;
        this.A0E = z;
        this.A07 = uri2;
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultMediaTranscoder defaultMediaTranscoder = this.A0A;
        TranscodeVideoCompletionCallback transcodeVideoCompletionCallback = this.A09;
        Uri uri = this.A06;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A05;
        int i4 = this.A04;
        C52666PrJ c52666PrJ = this.A0B;
        C53734QZx c53734QZx = this.A0D;
        C53733QZw c53733QZw = this.A0C;
        DefaultMediaTranscoder.A03(uri, this.A07, this.A08, transcodeVideoCompletionCallback, defaultMediaTranscoder, c52666PrJ, c53733QZw, c53734QZx, i, i2, i3, i4, this.A03, this.A02, this.A0E);
    }
}
