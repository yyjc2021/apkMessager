package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.IOException;

/* renamed from: X.GIu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34338GIu {
    public final AnonymousClass469 A04 = (AnonymousClass469) C272118f.A01(16397);
    public final InterfaceC55713RnE A03 = (InterfaceC55713RnE) C272118f.A01(114781);
    public final C5fG A01 = (C5fG) AbstractC272018e.A05(132624);
    public final C34314GHu A02 = (C34314GHu) C272118f.A01(132645);
    public final C0M4 A00 = C271818c.A00(100991);
    public final Context A05 = FbInjector.A00();

    public static long A00(C34338GIu c34338GIu, MediaResource mediaResource, boolean z) throws IOException {
        c34338GIu.A00.get();
        QJ4 qj4A00 = GF3.A00();
        try {
            Uri uri = mediaResource.A0G;
            Context context = c34338GIu.A05;
            Double dValueOf = Double.valueOf(mediaResource.A02 / 1000.0d);
            Double dValueOf2 = Double.valueOf(mediaResource.A01 / 1000.0d);
            C24750yX.A0H(uri, 0, context);
            C53733QZw c53733QZwA03 = AbstractC54083QoE.A03(context, uri, false);
            if (c53733QZwA03 != null) {
                return AbstractC53950Qjh.A00(c53733QZwA03, qj4A00, dValueOf, dValueOf2, z);
            }
            IOException iOException = new IOException("Extract media metadata is null");
            C18960nH.A0H("VideoEstimator", "estimateVideoSize: input video file not found", iOException);
            throw iOException;
        } catch (IOException e) {
            C18960nH.A05(C34338GIu.class, AbstractC93724aA.A00(613), e);
            return -3L;
        }
    }
}
