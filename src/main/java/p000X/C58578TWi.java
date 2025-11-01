package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messagemetadata.types.businesspurchase.BusinessPurchaseMetadata;
import com.facebook.messaging.model.messagemetadata.types.p2ppayments.P2PPaymentMetadata;
import com.facebook.messaging.model.messagemetadata.types.timestamp.TimestampMetadata;
import com.facebook.messaging.model.messagemetadata.types.watchmovie.WatchMovieMetadata;
import redex.C$StoreFenceHelper;

/* renamed from: X.TWi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58578TWi implements Parcelable.Creator, InterfaceC60155UBk {

    /* renamed from: $t */
    public final int f3338$t;

    public C58578TWi(int i) {
        this.f3338$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        WatchMovieMetadata watchMovieMetadata;
        switch (this.f3338$t) {
            case 0:
                BusinessPurchaseMetadata businessPurchaseMetadata = new BusinessPurchaseMetadata();
                businessPurchaseMetadata.A04 = parcel.readString();
                businessPurchaseMetadata.A00 = parcel.readFloat();
                businessPurchaseMetadata.A01 = parcel.readLong();
                businessPurchaseMetadata.A05 = parcel.readString();
                businessPurchaseMetadata.A02 = parcel.readLong();
                businessPurchaseMetadata.A03 = parcel.readString();
                watchMovieMetadata = businessPurchaseMetadata;
                break;
            case 1:
                P2PPaymentMetadata p2PPaymentMetadata = new P2PPaymentMetadata();
                p2PPaymentMetadata.A03 = parcel.readString();
                p2PPaymentMetadata.A00 = parcel.readFloat();
                p2PPaymentMetadata.A01 = parcel.readLong();
                p2PPaymentMetadata.A02 = parcel.readString();
                p2PPaymentMetadata.A04 = parcel.readString();
                watchMovieMetadata = p2PPaymentMetadata;
                break;
            case 2:
                TimestampMetadata timestampMetadata = new TimestampMetadata();
                timestampMetadata.A00 = parcel.readLong();
                timestampMetadata.A01 = parcel.readString();
                watchMovieMetadata = timestampMetadata;
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                WatchMovieMetadata watchMovieMetadata2 = new WatchMovieMetadata();
                watchMovieMetadata2.A00 = parcel.readInt();
                watchMovieMetadata = watchMovieMetadata2;
                break;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return watchMovieMetadata;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3338$t) {
            case 0:
                return new BusinessPurchaseMetadata[i];
            case 1:
                return new P2PPaymentMetadata[i];
            case 2:
                return new TimestampMetadata[i];
            case 3:
                return new WatchMovieMetadata[i];
            default:
                return C18N.A1Z();
        }
    }
}
