package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.media.editing.trimmer.DraweeStripView;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class K4R implements CallerContextable {
    public static final String __redex_internal_original_name = "VideoStripController";
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public Uri A05;
    public C4KU A06;
    public HTL A07;
    public DraweeStripView A08;
    public C40693JOk A09;
    public Op0 A0A;
    public ListenableFuture A0B;
    public AnonymousClass469 A0C;
    public File A0D;
    public Executor A0E;

    public static void A00(K4R k4r) {
        ListenableFuture listenableFuture = k4r.A0B;
        if (listenableFuture != null) {
            if (!listenableFuture.isDone() && !k4r.A0B.isCancelled()) {
                k4r.A0B.cancel(true);
            }
            k4r.A0B = null;
        }
    }
}
