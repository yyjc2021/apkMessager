package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.2up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63812up implements Parcelable.ClassLoaderCreator, Parcelable.Creator {

    /* renamed from: $t */
    public final int f249$t;

    public C63812up(int i) {
        this.f249$t = i;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable savedState;
        switch (this.f249$t) {
            case 0:
                savedState = new CoordinatorLayout.SavedState(parcel, null);
                break;
            case 1:
                RecyclerView.SavedState savedState2 = new RecyclerView.SavedState(parcel, null);
                savedState2.A00 = C18O.A07(parcel, AbstractC882949k.class);
                savedState = savedState2;
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f249$t) {
            case 0:
                return new CoordinatorLayout.SavedState[i];
            case 1:
                return new RecyclerView.SavedState[i];
            default:
                return C18N.A1Z();
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f249$t) {
            case 0:
                return new CoordinatorLayout.SavedState(parcel, classLoader);
            case 1:
                RecyclerView.SavedState savedState = new RecyclerView.SavedState(parcel, classLoader);
                if (classLoader == null) {
                    classLoader = AbstractC882949k.class.getClassLoader();
                }
                savedState.A00 = parcel.readParcelable(classLoader);
                return savedState;
            default:
                return null;
        }
    }
}
