package com.facebook.messaging.attachments.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC29281Ij;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.HVy;
import p000X.InterfaceC162317iX;

/* loaded from: classes5.dex */
public final class ImageAttachmentDataList extends C0JW implements Parcelable, InterfaceC162317iX {
    public static final Parcelable.Creator CREATOR = new HVy(45);
    public final List A00;

    public ImageAttachmentDataList(List list) {
        this.A00 = list;
    }

    public final boolean A00() {
        List list = this.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaResource mediaResource = ((ImageAttachmentData) it.next()).A09;
                if (mediaResource != null && mediaResource.A03()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC162317iX
    public boolean BWY() {
        List list = this.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(!AbstractC29281Ij.A0A(((ImageAttachmentData) it.next()).A0C))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        List list = this.A00;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) it.next(), i);
        }
    }
}
