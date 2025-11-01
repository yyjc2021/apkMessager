package com.facebook.messaging.montage.forked.model.viewer;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;
import p000X.EnumC30324EIf;

/* loaded from: classes7.dex */
public final class StoryviewerModel implements Parcelable {
    public static volatile StoryViewerOverlayTracker A07;
    public static final Parcelable.Creator CREATOR = EDQ.A00(66);
    public int A00;
    public StoryViewerOverlayTracker A01;
    public StoryviewerReply A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;

    private StoryViewerOverlayTracker A00() {
        if (this.A04.contains("overlayTracker")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC30324EIf.class);
                    C24750yX.A0G(enumSetNoneOf, 0);
                    A07 = new StoryViewerOverlayTracker(enumSetNoneOf);
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryviewerModel) {
                StoryviewerModel storyviewerModel = (StoryviewerModel) obj;
                if (!C24750yX.areEqual(this.A02, storyviewerModel.A02) || this.A05 != storyviewerModel.A05 || this.A06 != storyviewerModel.A06 || !C24750yX.areEqual(A00(), storyviewerModel.A00()) || this.A00 != storyviewerModel.A00 || !C24750yX.areEqual(this.A03, storyviewerModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (C2N6.A04(A00(), C2N6.A02(C2N6.A02(C2N6.A03(this.A02), this.A05), this.A06)) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        StoryViewerOverlayTracker storyViewerOverlayTracker = this.A01;
        if (storyViewerOverlayTracker == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storyViewerOverlayTracker.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
