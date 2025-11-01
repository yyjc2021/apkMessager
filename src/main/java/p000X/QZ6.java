package p000X;

import android.graphics.RectF;
import com.google.common.base.MoreObjects;
import java.io.File;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QZ6 {
    public InterfaceC55723RnO A00;
    public Pf9 A01;
    public Map A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final RectF A08;
    public final QSS A09;
    public final C53734QZx A0A;
    public final InterfaceC55970RtT A0B;
    public final C54044Qmv A0C;
    public final C52400Pmg A0D;
    public final QSX A0E;
    public final C53862QhZ A0F;
    public final File A0G;
    public final String A0H;
    public final String A0I;
    public final HashSet A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;

    /* JADX WARN: Removed duplicated region for block: B:27:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QZ6(C53692QXa c53692QXa) {
        boolean z;
        this.A0G = c53692QXa.A0F;
        this.A0H = c53692QXa.A0H;
        this.A0C = c53692QXa.A0A;
        this.A08 = c53692QXa.A05;
        this.A06 = c53692QXa.A04;
        this.A03 = c53692QXa.A00;
        this.A0A = c53692QXa.A08;
        C53862QhZ c53862QhZ = c53692QXa.A0E;
        this.A0F = c53862QhZ == null ? new C53862QhZ(128000, 2, 44100) : c53862QhZ;
        this.A0B = c53692QXa.A09;
        boolean z2 = c53692QXa.A0K;
        if (z2) {
            z = c53692QXa.A0L ? false : true;
        }
        AbstractC54086QoK.A09(z, "Cannot skip both Audio and VideoTrack");
        this.A0K = z2;
        this.A0L = c53692QXa.A0L;
        this.A0O = c53692QXa.A0O;
        this.A0N = c53692QXa.A0N;
        this.A0M = c53692QXa.A0M;
        QSX qsx = c53692QXa.A0D;
        this.A0E = qsx == null ? new QSX() : qsx;
        QSS qss = c53692QXa.A07;
        this.A09 = qss == null ? new QSS() : qss;
        this.A0T = c53692QXa.A0U;
        this.A0Q = c53692QXa.A0S;
        this.A0P = c53692QXa.A0P;
        this.A05 = c53692QXa.A02;
        this.A0D = c53692QXa.A0C;
        this.A07 = c53692QXa.A03;
        this.A04 = c53692QXa.A01;
        this.A0S = c53692QXa.A0Q;
        this.A0U = c53692QXa.A0R;
        this.A0J = c53692QXa.A0I;
        this.A0I = c53692QXa.A0G;
        this.A0R = c53692QXa.A0T;
        this.A01 = c53692QXa.A0B;
        this.A02 = c53692QXa.A0J;
        this.A00 = c53692QXa.A06;
    }

    public static QZ6 A00(C54044Qmv c54044Qmv, QZ6 qz6) {
        C53692QXa c53692QXa = new C53692QXa(qz6);
        c53692QXa.A0A = c54044Qmv;
        return new QZ6(c53692QXa);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("inputFile", this.A0G);
        stringHelper.add("outputFilePath", this.A0H);
        stringHelper.add("mMediaComposition", this.A0C);
        stringHelper.add("cropRect", this.A08);
        stringHelper.add("startTimeMs", this.A06);
        stringHelper.add("endTimeMs", this.A03);
        stringHelper.add("isSkipAudioTrack", this.A0K);
        stringHelper.add("isSkipVideoTrack", this.A0L);
        stringHelper.add("mMediaTranscodeParams", this.A0A);
        stringHelper.add("audioTranscodeParams", this.A0F);
        stringHelper.add("progressListener", this.A0B);
        stringHelper.add("isTrimStartTimeToPreviousSyncPoint", this.A0O);
        stringHelper.add("isTrimEndTimeToPreviousSyncPoint", this.A0N);
        stringHelper.add("isStreamingTranscode", this.A0M);
        stringHelper.add("videoTranscodeExperiment", this.A0E);
        stringHelper.add("mediaAccuracyExperiment", this.A09);
        stringHelper.add("shouldAddAudioTrackFirst", this.A0Q);
        stringHelper.add("shouldTranscodeAudio", this.A0T);
        stringHelper.add("isVideoSegmentedMode", this.A0P);
        stringHelper.add("resumePtsUs", this.A05);
        stringHelper.add("mMultiOutputParams", this.A0D);
        stringHelper.add("mTargetSegmentDurationUs", this.A07);
        stringHelper.add("mMinSegmentDurationUs", this.A04);
        stringHelper.add("mShouldReverseFullFileInNormalization", this.A0S);
        stringHelper.add("useMultiTrackCoordinatorForMultipleSegments", this.A0U);
        stringHelper.add("trackIndicesForWarmup", this.A0J);
        stringHelper.add("mMediaAccuracyCapturerFactory", (Object) null);
        stringHelper.add("enableAVSynchronizedTranscoding", false);
        stringHelper.add("shouldOverrideFPS", this.A0R);
        stringHelper.add("mColorSpaceOverride", this.A01);
        stringHelper.add("mUseCaseCode", this.A0I);
        stringHelper.add("extraMediaMetadataParams", this.A02);
        stringHelper.add("logViewReporter", this.A00);
        return C24750yX.A03(stringHelper);
    }
}
