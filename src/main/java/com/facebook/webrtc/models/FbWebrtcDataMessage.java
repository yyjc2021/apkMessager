package com.facebook.webrtc.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import p000X.AnonymousClass001;
import p000X.C186168pY;
import p000X.C2L6;
import p000X.C2R8;
import p000X.C38941mF;
import p000X.C77173i9;
import p000X.EnumC198179Xx;

/* loaded from: classes5.dex */
public final class FbWebrtcDataMessage implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(3);
    public final FbWebrtcDataMessageHeader A00;
    public final FbWebrtcGenericDataMessage A01;

    public FbWebrtcDataMessage(Parcel parcel) {
        this.A00 = (FbWebrtcDataMessageHeader) FbWebrtcDataMessageHeader.CREATOR.createFromParcel(parcel);
        this.A01 = (FbWebrtcGenericDataMessage) FbWebrtcGenericDataMessage.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toJSONString() {
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6 = new C2L6(c38941mF);
        FbWebrtcDataMessageHeader fbWebrtcDataMessageHeader = this.A00;
        C2L6 c2l62 = new C2L6(c38941mF);
        String str = fbWebrtcDataMessageHeader.A00;
        if (str != null) {
            c2l62.A0r("sender", str);
        }
        Collection collection = fbWebrtcDataMessageHeader.A02;
        if (collection != null) {
            C77173i9 c77173i9 = new C77173i9(c38941mF);
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                c77173i9.A0i(AnonymousClass001.A0h(it));
            }
            c2l62.A0i(c77173i9, "recipients");
        }
        Collection collection2 = fbWebrtcDataMessageHeader.A01;
        if (collection2 != null) {
            C77173i9 c77173i92 = new C77173i9(c38941mF);
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                c77173i92._children.add(C2R8.A00(((EnumC198179Xx) it2.next()).ordinal()));
            }
            c2l62.A0i(c77173i92, "serviceRecipients");
        }
        c2l6.A0i(c2l62, "header");
        FbWebrtcGenericDataMessage fbWebrtcGenericDataMessage = this.A01;
        C2L6 c2l63 = new C2L6(c38941mF);
        C2L6 c2l64 = new C2L6(c38941mF);
        c2l64.A0r("topic", fbWebrtcGenericDataMessage.A00);
        c2l64.A0r("body64", Base64.encodeToString(fbWebrtcGenericDataMessage.A01, 2));
        c2l63.A0i(c2l64, "genericMessage");
        c2l6.A0i(c2l63, "body");
        return c2l6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.A00.writeToParcel(parcel, i);
        this.A01.writeToParcel(parcel, i);
    }

    public FbWebrtcDataMessage(FbWebrtcDataMessageHeader fbWebrtcDataMessageHeader, FbWebrtcGenericDataMessage fbWebrtcGenericDataMessage) {
        this.A00 = fbWebrtcDataMessageHeader;
        this.A01 = fbWebrtcGenericDataMessage;
    }
}
