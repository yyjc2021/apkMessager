package fxcache.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.Serializable;
import p000X.AbstractC29281Ij;
import p000X.AnonymousClass001;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WN;
import p000X.C2WP;
import p000X.C2WR;
import p000X.C47R;
import p000X.OJH;

@Serializable
/* loaded from: classes2.dex */
public final class FxCalAccountLinkageInfo implements Parcelable {
    public long A00;
    public List A01;
    public C2WR A02;
    public static final Companion Companion = new Companion();
    public static final C47R[] A03 = {new C2WP(C2WN.A00), null, (C47R) C2WR.A00.getValue()};

    public final class Companion {
        @NeverInline
        public static final FxCalAccountLinkageInfo A00() {
            C17700kr c17700kr = C17700kr.A00;
            C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
            return new FxCalAccountLinkageInfo(c17700kr, C2WR.A0D, 0L);
        }

        public static final FxCalAccountLinkageInfo A01(List list, C2WR c2wr) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                String str = (String) map.get("account_id");
                String str2 = (String) map.get("instagram_id");
                String str3 = (String) map.get("account_type");
                String str4 = (String) map.get("account_name");
                String str5 = (String) map.get("profile_picture_url");
                String str6 = (String) map.get("username");
                String str7 = (String) map.get("obfuscated_id");
                if (!AbstractC29281Ij.A09(str) && !AbstractC29281Ij.A09(str3)) {
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (str3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    arrayList.add(new FxCalAccountInternalOnlyDONOTUSE(str, str2, str3, str4, str5, str6, str7));
                }
            }
            C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
            return new FxCalAccountLinkageInfo(arrayList, c2wr, System.currentTimeMillis());
        }

        public final C47R serializer() {
            return OJH.A00;
        }
    }

    public FxCalAccountLinkageInfo(List list, C2WR c2wr, long j) {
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
        parcel.writeParcelableArray((Parcelable[]) this.A01.toArray(new FxCalAccountInternalOnlyDONOTUSE[0]), i);
        parcel.writeLong(this.A00);
        C18N.A1D(parcel, this.A02);
    }

    public FxCalAccountLinkageInfo() {
        this(C17700kr.A00, C2WR.A0D, System.currentTimeMillis());
    }
}
