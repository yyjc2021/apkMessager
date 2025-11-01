package com.facebook.messaging.notify.type;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.push.constants.PushProperty;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C4MI;
import p000X.C51T;
import p000X.EnumC83273tb;

/* loaded from: classes7.dex */
public abstract class MessagingNotification implements Parcelable {
    public boolean A00;
    public boolean A01;
    public final EnumC83273tb A02;
    public final PushProperty A03;
    public final C0M4 A04 = AbstractC93744aC.A0G();

    public MessagingNotification(Parcel parcel) {
        PushProperty pushProperty;
        try {
            pushProperty = (PushProperty) C18O.A07(parcel, PushProperty.class);
        } catch (BadParcelableException e) {
            C18960nH.A0H("MessagingNotification", "BadParcelableException when read PushProperty.", e);
            C18N.A0I(this.A04).softReport("MessagingNotification", e);
            pushProperty = null;
        }
        this.A03 = pushProperty;
        this.A02 = EnumC83273tb.A00(parcel.readString());
        this.A00 = C51T.A0L(parcel);
        this.A01 = C51T.A0L(parcel);
    }

    public static void A00(AbstractCollection abstractCollection, AbstractMap abstractMap, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        abstractCollection.add(abstractMap.put(entry.getKey(), entry.getValue()));
    }

    public C4MI A02() {
        return null;
    }

    public HashMap A03() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("client_notif_type", this.A02.toString());
        PushProperty pushProperty = this.A03;
        if (pushProperty != null) {
            mapA0w.putAll(pushProperty.A00());
        }
        return mapA0w;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A02.stringValue);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
    }

    public MessagingNotification(EnumC83273tb enumC83273tb, PushProperty pushProperty) {
        this.A03 = pushProperty;
        this.A02 = enumC83273tb;
    }
}
