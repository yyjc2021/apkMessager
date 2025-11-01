package p000X;

import android.content.Intent;
import com.facebook.messaging.media.folder.Folder;

/* loaded from: classes8.dex */
public final class KC4 implements InterfaceC44522Ky4 {
    public final /* synthetic */ C42552KBy A00;

    public KC4(C42552KBy c42552KBy) {
        this.A00 = c42552KBy;
    }

    @Override // p000X.InterfaceC44522Ky4
    public void Box() {
        C42552KBy c42552KBy = this.A00;
        InterfaceC44574Kyu interfaceC44574Kyu = c42552KBy.A07;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.C6X(null);
        }
        C42552KBy.A01(c42552KBy);
    }

    @Override // p000X.InterfaceC44522Ky4
    public void C49(Intent intent) {
        C42552KBy c42552KBy = this.A00;
        InterfaceC44574Kyu interfaceC44574Kyu = c42552KBy.A07;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.C49(intent);
        }
        C42552KBy.A01(c42552KBy);
    }

    @Override // p000X.InterfaceC44522Ky4
    public void C6X(Folder folder) {
        C42552KBy c42552KBy = this.A00;
        InterfaceC44574Kyu interfaceC44574Kyu = c42552KBy.A07;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.C6X(folder);
        }
        C42552KBy.A01(c42552KBy);
    }
}
