package p000X;

import android.os.Parcel;
import com.facebook.common.util.TriState;
import com.facebook.messaging.contacts.picker.common.ContactPickerListItem$SavedState;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* renamed from: X.GbG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34543GbG implements InterfaceC11320Tv {
    @Override // p000X.InterfaceC11320Tv
    public /* bridge */ /* synthetic */ Object AKR(Parcel parcel) {
        ContactPickerListItem$SavedState contactPickerListItem$SavedState = new ContactPickerListItem$SavedState(parcel);
        contactPickerListItem$SavedState.A00 = TriState.UNSET;
        Serializable serializable = parcel.readSerializable();
        Preconditions.checkNotNull(serializable);
        contactPickerListItem$SavedState.A00 = (TriState) serializable;
        return contactPickerListItem$SavedState;
    }

    @Override // p000X.InterfaceC11320Tv
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return new ContactPickerListItem$SavedState[i];
    }
}
