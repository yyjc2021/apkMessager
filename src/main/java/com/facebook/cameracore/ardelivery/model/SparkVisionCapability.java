package com.facebook.cameracore.ardelivery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC863840k;
import p000X.AnonymousClass001;
import p000X.L85;

/* loaded from: classes9.dex */
public final class SparkVisionCapability implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = L85.A00(82);
    public static final long serialVersionUID = 0;
    public List mIdentifiers;

    public SparkVisionCapability() {
        this.mIdentifiers = null;
        this.mIdentifiers = AnonymousClass001.A0t();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return Objects.equal(AbstractC44812L6r.A0s(this), AbstractC44812L6r.A0s((SparkVisionCapability) obj));
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(AbstractC44812L6r.A0s(this));
    }

    public String toString() {
        return AbstractC44812L6r.A0s(this) == null ? "" : AbstractC863840k.A00("", AbstractC44812L6r.A0s(this));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List list = this.mIdentifiers;
        parcel.writeStringList((list == null || ImmutableList.copyOf((Collection) list) == null) ? null : AbstractC44812L6r.A0s(this));
    }
}
