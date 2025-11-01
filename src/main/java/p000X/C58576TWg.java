package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* renamed from: X.TWg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58576TWg implements Parcelable.ClassLoaderCreator {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.Parcelable.ClassLoaderCreator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public ParcelableSnapshotMutableState createFromParcel(Parcel parcel, ClassLoader classLoader) {
        U7U u7u;
        String strA00;
        if (classLoader == null) {
            classLoader = C18O.A0Q(this);
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            u7u = C58614TZn.A00;
            strA00 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>";
        } else {
            if (i == 1) {
                u7u = C58616TZp.A00;
                C24750yX.A0K(u7u, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
                return new ParcelableSnapshotMutableState(u7u, value);
            }
            if (i != 2) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Unsupported MutableState policy ", " was restored", i));
            }
            u7u = C58615TZo.A00;
            strA00 = AnonymousClass000.A00(30);
        }
        C24750yX.A0K(u7u, strA00);
        return new ParcelableSnapshotMutableState(u7u, value);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateCreateFromParcel = createFromParcel(parcel, null);
        synchronized (AnonymousClass085.A00) {
        }
        return parcelableSnapshotMutableStateCreateFromParcel;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return new ParcelableSnapshotMutableState[i];
    }
}
