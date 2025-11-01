package p000X;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import androidx.fragment.app.Fragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.0uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23070uU implements Parcelable.ClassLoaderCreator, Parcelable.Creator {

    /* renamed from: $t */
    public final int f17$t;

    public C23070uU(int i) {
        this.f17$t = i;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f17$t) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbsSavedState.A01;
                }
                throw AnonymousClass001.A0P("superState must be null");
            case 1:
                Fragment.SavedState savedState = new Fragment.SavedState();
                Bundle bundle = parcel.readBundle();
                savedState.A00 = bundle;
                if (classLoader != null && bundle != null) {
                    bundle.setClassLoader(classLoader);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return savedState;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f17$t) {
            case 0:
                return new AbsSavedState[i];
            case 1:
                return new Fragment.SavedState[i];
            default:
                return new Object[0];
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable parcelable;
        switch (this.f17$t) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    parcelable = AbsSavedState.A01;
                    break;
                } else {
                    throw AnonymousClass001.A0P("superState must be null");
                }
            case 1:
                Fragment.SavedState savedState = new Fragment.SavedState();
                savedState.A00 = parcel.readBundle();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelable = savedState;
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return parcelable;
    }
}
