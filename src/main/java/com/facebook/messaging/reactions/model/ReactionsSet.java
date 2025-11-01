package com.facebook.messaging.reactions.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import kotlinx.serialization.Serializable;
import p000X.AbstractC53297QAy;
import p000X.AbstractC93754aD;
import p000X.C0JW;
import p000X.C18170lm;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C55423Rhd;
import p000X.C5IV;
import p000X.EGL;
import p000X.HHW;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class ReactionsSet extends C0JW implements Parcelable {
    public static final C47R[] A02;
    public Set A00;
    public Set A01;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = EGL.A00(42);

    public final class Companion {
        public final C47R serializer() {
            return HHW.A00;
        }
    }

    static {
        C5IV c5iv = C5IV.A01;
        A02 = new C47R[]{new C55423Rhd(c5iv), new C55423Rhd(AbstractC53297QAy.A00(c5iv))};
    }

    public ReactionsSet(Set set, Set set2) {
        this.A00 = set;
        this.A01 = set2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final boolean A00() {
        return this.A00.isEmpty() && this.A01.isEmpty();
    }

    public final boolean A01(String str) {
        C24750yX.A0G(str, 0);
        return this.A00.contains(str) || this.A01.contains(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReactionsSet) {
                ReactionsSet reactionsSet = (ReactionsSet) obj;
                if (!C24750yX.areEqual(this.A00, reactionsSet.A00) || !C24750yX.areEqual(this.A01, reactionsSet.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A00);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
        Iterator itA0v2 = AbstractC93754aD.A0v(parcel, this.A01);
        while (itA0v2.hasNext()) {
            C18O.A0z(parcel, itA0v2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReactionsSet() {
        C18170lm c18170lm = C18170lm.A00;
        this(c18170lm, c18170lm);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
