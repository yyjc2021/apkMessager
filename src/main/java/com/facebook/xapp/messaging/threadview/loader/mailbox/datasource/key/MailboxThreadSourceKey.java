package com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class MailboxThreadSourceKey extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(25);
    public final ThreadKey A00;
    public final SurfaceKey A01;

    public MailboxThreadSourceKey(ThreadKey threadKey, SurfaceKey surfaceKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(surfaceKey, 2);
        this.A00 = threadKey;
        this.A01 = surfaceKey;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MailboxThreadSourceKey) {
                MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) obj;
                if (!C24750yX.areEqual(this.A00, mailboxThreadSourceKey.A00) || !C24750yX.areEqual(this.A01, mailboxThreadSourceKey.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
