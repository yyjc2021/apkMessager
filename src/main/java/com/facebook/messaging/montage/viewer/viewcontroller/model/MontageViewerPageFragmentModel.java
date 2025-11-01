package com.facebook.messaging.montage.viewer.viewcontroller.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.forked.model.viewer.StoryViewerOverlayTracker;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECI;
import p000X.EHX;
import p000X.EIV;
import p000X.EnumC30324EIf;

/* loaded from: classes7.dex */
public final class MontageViewerPageFragmentModel implements Parcelable {
    public static volatile StoryViewerOverlayTracker A0E;
    public static final Parcelable.Creator CREATOR = EIV.A00(22);
    public final StoryViewerOverlayTracker A00;
    public final String A01;
    public final Set A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public MontageViewerPageFragmentModel(Parcel parcel) {
        this.A01 = ECI.A0x(parcel, this);
        int iA02 = 0;
        this.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A04 = C18P.A1T(parcel);
        this.A05 = C18P.A1T(parcel);
        this.A06 = C18P.A1T(parcel);
        this.A07 = C18P.A1T(parcel);
        this.A08 = C18P.A1T(parcel);
        this.A09 = C18P.A1T(parcel);
        this.A0A = C18P.A1T(parcel);
        this.A0B = C18P.A1T(parcel);
        this.A0C = C18P.A1T(parcel);
        this.A0D = ECI.A1Y(parcel);
        this.A00 = parcel.readInt() == 0 ? null : (StoryViewerOverlayTracker) StoryViewerOverlayTracker.CREATOR.createFromParcel(parcel);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A02 = Collections.unmodifiableSet(hashSetA0x);
    }

    private StoryViewerOverlayTracker A00() {
        if (this.A02.contains("overlayTracker")) {
            return this.A00;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC30324EIf.class);
                    C24750yX.A0G(enumSetNoneOf, 0);
                    A0E = new StoryViewerOverlayTracker(enumSetNoneOf);
                }
            }
        }
        return A0E;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageViewerPageFragmentModel) {
                MontageViewerPageFragmentModel montageViewerPageFragmentModel = (MontageViewerPageFragmentModel) obj;
                if (!C24750yX.areEqual(this.A01, montageViewerPageFragmentModel.A01) || this.A03 != montageViewerPageFragmentModel.A03 || this.A04 != montageViewerPageFragmentModel.A04 || this.A05 != montageViewerPageFragmentModel.A05 || this.A06 != montageViewerPageFragmentModel.A06 || this.A07 != montageViewerPageFragmentModel.A07 || this.A08 != montageViewerPageFragmentModel.A08 || this.A09 != montageViewerPageFragmentModel.A09 || this.A0A != montageViewerPageFragmentModel.A0A || this.A0B != montageViewerPageFragmentModel.A0B || this.A0C != montageViewerPageFragmentModel.A0C || this.A0D != montageViewerPageFragmentModel.A0D || !C24750yX.areEqual(A00(), montageViewerPageFragmentModel.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A01), this.A03), this.A04), this.A05), this.A06), this.A07), this.A08), this.A09), this.A0A), this.A0B), this.A0C), this.A0D));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        StoryViewerOverlayTracker storyViewerOverlayTracker = this.A00;
        if (storyViewerOverlayTracker == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storyViewerOverlayTracker.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public MontageViewerPageFragmentModel(EHX ehx) {
        String str = ehx.A01;
        if (str != null) {
            this.A01 = str;
            this.A03 = ehx.A03;
            this.A04 = ehx.A04;
            this.A05 = ehx.A05;
            this.A06 = ehx.A06;
            this.A07 = ehx.A07;
            this.A08 = ehx.A08;
            this.A09 = ehx.A09;
            this.A0A = ehx.A0A;
            this.A0B = ehx.A0B;
            this.A0C = ehx.A0C;
            this.A0D = ehx.A0D;
            this.A00 = ehx.A00;
            this.A02 = Collections.unmodifiableSet(ehx.A02);
            return;
        }
        C2N6.A07(str, "emojiReaction");
        throw C0RU.createAndThrow();
    }
}
