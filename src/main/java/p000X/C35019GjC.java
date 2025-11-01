package p000X;

import android.os.Parcel;
import com.facebook.messaging.business.common.calltoaction.model.CallToActionSimpleTarget;
import redex.C$StoreFenceHelper;

/* renamed from: X.GjC */
/* loaded from: classes7.dex */
public final class C35019GjC implements HRp {
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        CallToActionSimpleTarget callToActionSimpleTarget = new CallToActionSimpleTarget();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        callToActionSimpleTarget.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return callToActionSimpleTarget;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return new CallToActionSimpleTarget[i];
    }
}
