package p000X;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* loaded from: classes9.dex */
public final class LIE extends RemoteCallbackList {
    public final /* synthetic */ MultiInstanceInvalidationService A00;

    public LIE(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.A00 = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public /* bridge */ /* synthetic */ void onCallbackDied(IInterface iInterface, Object obj) {
        C24750yX.A0G(obj, 1);
        this.A00.A02.remove(obj);
    }
}
