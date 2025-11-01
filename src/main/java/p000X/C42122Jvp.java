package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.Jvp */
/* loaded from: classes8.dex */
public final class C42122Jvp implements Parcelable.ClassLoaderCreator, Parcelable.Creator {

    /* renamed from: $t */
    public final int f2300$t;

    public C42122Jvp(int i) {
        this.f2300$t = i;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f2300$t) {
            case 0:
                SearchView.SavedState savedState = new SearchView.SavedState(parcel, classLoader);
                savedState.A00 = AnonymousClass001.A1U(parcel.readValue(null));
                return savedState;
            case 1:
                Toolbar.SavedState savedState2 = new Toolbar.SavedState(parcel, classLoader);
                savedState2.A00 = parcel.readInt();
                savedState2.A01 = C18P.A1S(parcel);
                return savedState2;
            case 2:
                ViewPager2.SavedState savedState3 = new ViewPager2.SavedState(parcel, classLoader);
                savedState3.A01 = parcel.readInt();
                savedState3.A00 = parcel.readInt();
                savedState3.A02 = parcel.readParcelable(classLoader);
                return savedState3;
            case 3:
                C24750yX.A0I(parcel, classLoader);
                return new DrawerBehavior.SavedState(parcel, classLoader);
            case 4:
                return new BottomSheetBehavior.SavedState(parcel, classLoader);
            case 5:
                MaterialButton.SavedState savedState4 = new MaterialButton.SavedState(parcel, classLoader);
                if (classLoader == null) {
                    AbstractC22353AkE.A1T(savedState4);
                }
                savedState4.A00 = ECI.A1X(parcel);
                return savedState4;
            case 6:
                CheckableImageButton.SavedState savedState5 = new CheckableImageButton.SavedState(parcel, classLoader);
                savedState5.A00 = ECI.A1X(parcel);
                return savedState5;
            case 7:
                return new TextInputLayout.SavedState(parcel, classLoader);
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2300$t) {
            case 0:
                return new SearchView.SavedState[i];
            case 1:
                return new Toolbar.SavedState[i];
            case 2:
                return new ViewPager2.SavedState[i];
            case 3:
                return new DrawerBehavior.SavedState[i];
            case 4:
                return new BottomSheetBehavior.SavedState[i];
            case 5:
                return new MaterialButton.SavedState[i];
            case 6:
                return new CheckableImageButton.SavedState[i];
            case 7:
                return new TextInputLayout.SavedState[i];
            default:
                return C18N.A1Z();
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable savedState;
        switch (this.f2300$t) {
            case 0:
                SearchView.SavedState savedState2 = new SearchView.SavedState(parcel, null);
                savedState2.A00 = AnonymousClass001.A1U(parcel.readValue(null));
                savedState = savedState2;
                break;
            case 1:
                Toolbar.SavedState savedState3 = new Toolbar.SavedState(parcel, null);
                savedState3.A00 = parcel.readInt();
                savedState3.A01 = C18P.A1S(parcel);
                savedState = savedState3;
                break;
            case 2:
                ViewPager2.SavedState savedState4 = new ViewPager2.SavedState(parcel, null);
                savedState4.A01 = parcel.readInt();
                savedState4.A00 = parcel.readInt();
                savedState4.A02 = parcel.readParcelable(null);
                savedState = savedState4;
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                savedState = new DrawerBehavior.SavedState(parcel, null);
                break;
            case 4:
                savedState = new BottomSheetBehavior.SavedState(parcel, null);
                break;
            case 5:
                MaterialButton.SavedState savedState5 = new MaterialButton.SavedState(parcel, null);
                AbstractC22353AkE.A1T(savedState5);
                savedState5.A00 = ECI.A1X(parcel);
                savedState = savedState5;
                break;
            case 6:
                CheckableImageButton.SavedState savedState6 = new CheckableImageButton.SavedState(parcel, null);
                savedState6.A00 = ECI.A1X(parcel);
                savedState = savedState6;
                break;
            case 7:
                savedState = new TextInputLayout.SavedState(parcel, null);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return savedState;
    }
}
