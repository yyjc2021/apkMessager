package p000X;

import android.os.Parcelable;
import com.facebook.messaging.business.ads.adcontext.MessengerAdsContextExtensionInputParams;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;

/* renamed from: X.Gko */
/* loaded from: classes7.dex */
public final class C35114Gko implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        Preconditions.checkNotNull(parcelable);
        C37787HxT c37787HxT = new C37787HxT();
        c37787HxT.A03 = (MessengerAdsContextExtensionInputParams) parcelable;
        return c37787HxT;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A02;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
