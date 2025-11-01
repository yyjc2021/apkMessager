package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.Either;
import com.facebook.push.fbns.ipc.FbnsAIDLRequest;

/* renamed from: X.17u */
/* loaded from: classes.dex */
public final class C271117u implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f60$t;

    public C271117u(int i) {
        this.f60$t = i;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable either;
        switch (this.f60$t) {
            case 0:
                either = new Either(parcel, null);
                break;
            case 1:
                C24750yX.A0G(parcel, 0);
                FbnsAIDLRequest fbnsAIDLRequest = new FbnsAIDLRequest(parcel);
                fbnsAIDLRequest.A00 = parcel.readInt();
                either = fbnsAIDLRequest;
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return either;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f60$t) {
            case 0:
                return new Either[i];
            case 1:
                return new FbnsAIDLRequest[i];
            default:
                return new Object[0];
        }
    }
}
