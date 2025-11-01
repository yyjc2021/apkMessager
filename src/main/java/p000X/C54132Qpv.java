package p000X;

import android.os.Handler;
import android.os.Message;
import java.util.List;

/* renamed from: X.Qpv */
/* loaded from: classes10.dex */
public final class C54132Qpv implements Handler.Callback {
    public final /* synthetic */ C53911QiT A00;

    public C54132Qpv(C53911QiT c53911QiT) {
        this.A00 = c53911QiT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C8F9 c8f9 = this.A00.A07;
        if (!c8f9.A00.isEmpty()) {
            List list = c8f9.A00;
            int i = 0;
            switch (message.what) {
                case 0:
                    if (0 < list.size()) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onPhotoCaptureDelivered");
                    }
                    break;
                case 1:
                    if (0 < list.size()) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onSwitchCamera");
                    }
                    break;
                case 2:
                    while (i < list.size()) {
                        list.get(i);
                        i++;
                    }
                    break;
                case 3:
                    while (i < list.size()) {
                        list.get(i);
                        i++;
                    }
                    break;
                case 4:
                    if (0 < list.size()) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onFirstSurfaceTextureUpdate");
                    }
                    break;
                case 5:
                    if (0 < list.size()) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onFirstPreviewFrame");
                    }
                    break;
                case 6:
                    if (0 < list.size()) {
                        list.get(0);
                        throw AnonymousClass001.A0R("onPhotoCaptureCompleted");
                    }
                    break;
            }
        }
        return true;
    }
}
