package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC50866Og1;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C54144QqG;
import p000X.QZU;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class InspirationPreviewBounds implements Parcelable {
    public static volatile PersistableRect A03;
    public static volatile PersistableRect A04;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(77);
    public PersistableRect A00;
    public PersistableRect A01;
    public Set A02;

    public InspirationPreviewBounds(QZU qzu) {
        this.A00 = qzu.A00;
        this.A01 = qzu.A01;
        this.A02 = Collections.unmodifiableSet(qzu.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationPreviewBounds(PersistableRect persistableRect, PersistableRect persistableRect2, Set set) {
        this.A00 = persistableRect;
        this.A01 = persistableRect2;
        this.A02 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PersistableRect A00() {
        if (this.A02.contains("originalDisplayRect")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = AbstractC50866Og1.A0W();
                }
            }
        }
        return A03;
    }

    public PersistableRect A01() {
        if (this.A02.contains("preview")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = AbstractC50866Og1.A0W();
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPreviewBounds) {
                InspirationPreviewBounds inspirationPreviewBounds = (InspirationPreviewBounds) obj;
                if (!C24750yX.areEqual(A00(), inspirationPreviewBounds.A00()) || !C24750yX.areEqual(A01(), inspirationPreviewBounds.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A03(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A12(parcel, this.A00, i);
        AbstractC50866Og1.A12(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
