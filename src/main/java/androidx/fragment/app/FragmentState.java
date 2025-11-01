package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;
import p000X.AbstractC11970Wn;
import p000X.AnonymousClass001;
import p000X.C271017t;

/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271017t(5);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final String mClassName;
    public final String mWho;

    public Fragment A00(AbstractC11970Wn abstractC11970Wn, ClassLoader classLoader) {
        Fragment fragmentA02 = abstractC11970Wn.A02(classLoader, this.mClassName);
        fragmentA02.mWho = this.mWho;
        fragmentA02.mFromLayout = this.A07;
        fragmentA02.mInDynamicContainer = this.A09;
        fragmentA02.mRestored = true;
        fragmentA02.mFragmentId = this.A01;
        fragmentA02.mContainerId = this.A00;
        fragmentA02.mTag = this.A04;
        fragmentA02.mRetainInstance = this.A0B;
        fragmentA02.mRemoving = this.A0A;
        fragmentA02.mDetached = this.A06;
        fragmentA02.mHidden = this.A08;
        fragmentA02.mMaxState = Lifecycle.State.values()[this.A02];
        fragmentA02.mTargetWho = this.A05;
        fragmentA02.mTargetRequestCode = this.A03;
        fragmentA02.mUserVisibleHint = this.A0C;
        return fragmentA02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(128);
        sbA0l.append("FragmentState{");
        sbA0l.append(this.mClassName);
        sbA0l.append(" (");
        sbA0l.append(this.mWho);
        sbA0l.append(")}:");
        if (this.A07) {
            sbA0l.append(" fromLayout");
        }
        if (this.A09) {
            sbA0l.append(" dynamicContainer");
        }
        int i = this.A00;
        if (i != 0) {
            sbA0l.append(" id=0x");
            sbA0l.append(Integer.toHexString(i));
        }
        String str = this.A04;
        if (str != null && !str.isEmpty()) {
            sbA0l.append(" tag=");
            sbA0l.append(str);
        }
        if (this.A0B) {
            sbA0l.append(" retainInstance");
        }
        if (this.A0A) {
            sbA0l.append(" removing");
        }
        if (this.A06) {
            sbA0l.append(" detached");
        }
        if (this.A08) {
            sbA0l.append(" hidden");
        }
        String str2 = this.A05;
        if (str2 != null) {
            sbA0l.append(" targetWho=");
            sbA0l.append(str2);
            sbA0l.append(" targetRequestCode=");
            sbA0l.append(this.A03);
        }
        if (this.A0C) {
            sbA0l.append(" userVisibleHint");
        }
        return sbA0l.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mClassName);
        parcel.writeString(this.mWho);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A0C ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.mClassName = parcel.readString();
        this.mWho = parcel.readString();
        this.A07 = parcel.readInt() != 0;
        this.A09 = parcel.readInt() != 0;
        this.A01 = parcel.readInt();
        this.A00 = parcel.readInt();
        this.A04 = parcel.readString();
        this.A0B = parcel.readInt() != 0;
        this.A0A = parcel.readInt() != 0;
        this.A06 = parcel.readInt() != 0;
        this.A08 = parcel.readInt() != 0;
        this.A02 = parcel.readInt();
        this.A05 = parcel.readString();
        this.A03 = parcel.readInt();
        this.A0C = parcel.readInt() != 0;
    }

    public FragmentState(Fragment fragment) {
        this.mClassName = fragment.getClass().getName();
        this.mWho = fragment.mWho;
        this.A07 = fragment.mFromLayout;
        this.A09 = fragment.mInDynamicContainer;
        this.A01 = fragment.mFragmentId;
        this.A00 = fragment.mContainerId;
        this.A04 = fragment.mTag;
        this.A0B = fragment.mRetainInstance;
        this.A0A = fragment.mRemoving;
        this.A06 = fragment.mDetached;
        this.A08 = fragment.mHidden;
        this.A02 = fragment.mMaxState.ordinal();
        this.A05 = fragment.mTargetWho;
        this.A03 = fragment.mTargetRequestCode;
        this.A0C = fragment.mUserVisibleHint;
    }
}
