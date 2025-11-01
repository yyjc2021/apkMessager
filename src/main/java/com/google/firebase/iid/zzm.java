package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzm implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(90);
    public Messenger A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Messenger messenger = this.A00;
            if (messenger == null) {
                throw AnonymousClass001.A0R("asBinder");
            }
            IBinder binder = messenger.getBinder();
            Messenger messenger2 = ((zzm) obj).A00;
            if (messenger2 != null) {
                return binder.equals(messenger2.getBinder());
            }
            throw AnonymousClass001.A0R("asBinder");
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        Messenger messenger = this.A00;
        if (messenger != null) {
            return messenger.getBinder().hashCode();
        }
        throw AnonymousClass001.A0R("asBinder");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Messenger messenger = this.A00;
        if (messenger == null) {
            throw AnonymousClass001.A0R("asBinder");
        }
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
