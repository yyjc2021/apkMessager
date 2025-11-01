package p000X;

import android.os.Handler;
import android.os.Message;

/* renamed from: X.Qpz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54136Qpz implements Handler.Callback {
    public static final C54136Qpz A00 = new C54136Qpz();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        if (message.what == 1) {
            Object obj = message.obj;
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            Object[] objArr = (Object[]) obj;
            Object obj2 = objArr[0];
            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.videolite.transcoder.resizer.PlaybackPositionListener");
            C24750yX.A0K(objArr[1], AbstractC76793hO.A00(0));
            C24750yX.A0K(objArr[2], AbstractC44809L6o.A00(0));
            ((InterfaceC55733RnY) obj2).CKf();
        }
        return false;
    }
}
