package p000X;

import androidx.lifecycle.AndroidViewModel;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;

/* renamed from: X.Awp */
/* loaded from: classes6.dex */
public final class C23084Awp extends AndroidViewModel {
    public GoogleAuthController A00;
    public GoogleDriveViewData A01;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A01.A0E();
    }
}
