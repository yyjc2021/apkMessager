package com.facebook.messaging.publicchats.notify;

import android.os.Parcelable;
import com.facebook.messaging.notify.type.MessagingNotification;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.ECH;

/* loaded from: classes7.dex */
public abstract class BaseMessengerChannelsNotification extends MessagingNotification implements Parcelable {
    public Map A00;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        Map map = this.A00;
        if (map != null) {
            ArrayList arrayListA11 = ECH.A11(map);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                MessagingNotification.A00(arrayListA11, mapA03, itA12);
            }
        }
        return mapA03;
    }

    public final void A04(Map map) {
        Map mapA10 = this.A00;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            this.A00 = mapA10;
        }
        ArrayList arrayListA11 = ECH.A11(map);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            arrayListA11.add(mapA10.put(entryA13.getKey(), entryA13.getValue()));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
