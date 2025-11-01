package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.picker.MediaPickerPopupVideoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;

/* renamed from: X.Kaz */
/* loaded from: classes8.dex */
public final class CallableC43217Kaz implements Callable {

    /* renamed from: $t */
    public final int f2465$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public CallableC43217Kaz(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2465$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj4;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        switch (this.f2465$t) {
            case 0:
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A08((MediaResource) this.A02);
                c5vsA00.A0K = (ThreadKey) this.A03;
                MediaPickerPopupVideoView mediaPickerPopupVideoView = (MediaPickerPopupVideoView) this.A00;
                CallerContext callerContext = MediaPickerPopupVideoView.A0A;
                mediaPickerPopupVideoView.A09.A0C((FbUserSession) this.A01, c5vsA00);
                return AbstractC93734aB.A0p(c5vsA00);
            case 1:
                try {
                    C41873Jqt.A00((Context) this.A01, (Uri) this.A03, (File) this.A02);
                    return null;
                } catch (IOException e) {
                    throw AnonymousClass001.A0U(e);
                }
            default:
                try {
                    Context context = (Context) this.A01;
                    Uri uri = (Uri) this.A03;
                    File file = (File) this.A02;
                    C41873Jqt.A00(context, uri, file);
                    return file;
                } catch (IOException e2) {
                    throw AnonymousClass001.A0U(e2);
                }
        }
    }
}
