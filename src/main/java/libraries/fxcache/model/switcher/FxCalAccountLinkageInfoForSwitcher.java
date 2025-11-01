package libraries.fxcache.model.switcher;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C2WR;
import p000X.C47R;
import p000X.C52622Wb;
import p000X.OJI;

@Serializable
/* loaded from: classes2.dex */
public final class FxCalAccountLinkageInfoForSwitcher implements Parcelable {
    public long A00;
    public List A01;
    public C2WR A02;
    public static final Companion Companion = new Companion();
    public static final C47R[] A03 = {new C2WP(C52622Wb.A01), null, (C47R) C2WR.A00.getValue()};

    public final class Companion {
        public static final FxCalAccountLinkageInfoForSwitcher A00() {
            C17700kr c17700kr = C17700kr.A00;
            C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
            return new FxCalAccountLinkageInfoForSwitcher(c17700kr, C2WR.A0D, 0L);
        }

        public final C47R serializer() {
            return OJI.A01;
        }
    }

    public FxCalAccountLinkageInfoForSwitcher(List list, C2WR c2wr, long j) {
        C24750yX.A0G(list, 1);
        C24750yX.A0G(c2wr, 3);
        this.A01 = list;
        this.A00 = j;
        this.A02 = c2wr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelableArray((Parcelable[]) this.A01.toArray(new FxCalAccountWithSwitcherInfo[0]), i);
        parcel.writeLong(this.A00);
        C18N.A1D(parcel, this.A02);
    }

    public FxCalAccountLinkageInfoForSwitcher() {
        this(C17700kr.A00, C2WR.A0D, System.currentTimeMillis());
    }
}
