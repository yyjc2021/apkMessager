package p000X;

import android.os.Handler;
import android.os.Message;

/* renamed from: X.0bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13420bo extends AbstractC13350bh implements InterfaceC13270bZ {
    public Handler A00;

    @Override // p000X.InterfaceC13270bZ
    public void start() {
    }

    @Override // p000X.InterfaceC13270bZ
    public void Cj0(C13320be c13320be) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = c13320be;
        this.A00.sendMessage(messageObtain);
    }
}
