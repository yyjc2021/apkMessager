package p000X;

import androidx.lifecycle.MediatorLiveData;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.1jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37691jz extends MediatorLiveData {
    public static final C37711k3 A01 = new C37711k3(ServiceException.A00, C0RG.A00);
    public C29R A00;

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        setValue(A01);
    }
}
