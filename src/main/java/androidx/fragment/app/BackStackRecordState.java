package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C08050Dk;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C271017t;

/* loaded from: classes.dex */
public final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271017t(1);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final String A06;
    public final ArrayList A07;
    public final ArrayList A08;
    public final ArrayList A09;
    public final boolean A0A;
    public final int[] A0B;
    public final int[] A0C;
    public final int[] A0D;

    private void A00(C0A7 c0a7) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.A0D;
            boolean z = true;
            if (i >= iArr.length) {
                c0a7.A06 = this.A03;
                c0a7.A0A = this.A06;
                c0a7.A0F = true;
                c0a7.A01 = this.A01;
                c0a7.A09 = this.A05;
                c0a7.A00 = this.A00;
                c0a7.A08 = this.A04;
                c0a7.A0D = this.A08;
                c0a7.A0E = this.A09;
                c0a7.A0G = this.A0A;
                return;
            }
            C08050Dk c08050Dk = new C08050Dk();
            int i3 = i + 1;
            c08050Dk.A00 = iArr[i];
            c08050Dk.A07 = Lifecycle.State.values()[this.A0C[i2]];
            c08050Dk.A06 = Lifecycle.State.values()[this.A0B[i2]];
            int i4 = i3 + 1;
            if (iArr[i3] == 0) {
                z = false;
            }
            c08050Dk.A08 = z;
            int i5 = i4 + 1;
            int i6 = iArr[i4];
            c08050Dk.A01 = i6;
            int i7 = i5 + 1;
            int i8 = iArr[i5];
            c08050Dk.A02 = i8;
            int i9 = i7 + 1;
            int i10 = iArr[i7];
            c08050Dk.A03 = i10;
            i = i9 + 1;
            int i11 = iArr[i9];
            c08050Dk.A04 = i11;
            c0a7.A02 = i6;
            c0a7.A03 = i8;
            c0a7.A04 = i10;
            c0a7.A05 = i11;
            c0a7.A0V(c08050Dk);
            i2++;
        }
    }

    public C0A7 A01(C0X0 c0x0) {
        C0A7 c0a7 = new C0A7(c0x0);
        A00(c0a7);
        c0a7.A07 = this.A02;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A07;
            if (i >= arrayList.size()) {
                c0a7.A0D(1);
                return c0a7;
            }
            String str = (String) arrayList.get(i);
            if (str != null) {
                ((C08050Dk) c0a7.A0C.get(i)).A05 = c0x0.A0Z(str);
            }
            i++;
        }
    }

    public C0A7 A02(C0X0 c0x0, Map map) {
        C0A7 c0a7 = new C0A7(c0x0);
        A00(c0a7);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A07;
            if (i >= arrayList.size()) {
                return c0a7;
            }
            String str = (String) arrayList.get(i);
            if (str != null) {
                Fragment fragment = (Fragment) map.get(str);
                if (fragment == null) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A12("Restoring FragmentTransaction ", this.A06, " failed due to missing saved state for Fragment (", str, ")"));
                }
                ((C08050Dk) c0a7.A0C.get(i)).A05 = fragment;
            }
            i++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.A0D);
        parcel.writeStringList(this.A07);
        parcel.writeIntArray(this.A0C);
        parcel.writeIntArray(this.A0B);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        TextUtils.writeToParcel(this.A05, parcel, 0);
        parcel.writeInt(this.A00);
        TextUtils.writeToParcel(this.A04, parcel, 0);
        parcel.writeStringList(this.A08);
        parcel.writeStringList(this.A09);
        parcel.writeInt(this.A0A ? 1 : 0);
    }

    public BackStackRecordState(C0A7 c0a7) {
        ArrayList arrayList = c0a7.A0C;
        int size = arrayList.size();
        int[] iArr = new int[size * 6];
        this.A0D = iArr;
        if (!c0a7.A0F) {
            throw AnonymousClass001.A0P("Not on back stack");
        }
        ArrayList arrayList2 = new ArrayList(size);
        this.A07 = arrayList2;
        int[] iArr2 = new int[size];
        this.A0C = iArr2;
        int[] iArr3 = new int[size];
        this.A0B = iArr3;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C08050Dk c08050Dk = (C08050Dk) arrayList.get(i2);
            int i3 = i + 1;
            iArr[i] = c08050Dk.A00;
            Fragment fragment = c08050Dk.A05;
            arrayList2.add(fragment != null ? fragment.mWho : null);
            int i4 = i3 + 1;
            iArr[i3] = c08050Dk.A08 ? 1 : 0;
            int i5 = i4 + 1;
            iArr[i4] = c08050Dk.A01;
            int i6 = i5 + 1;
            iArr[i5] = c08050Dk.A02;
            int i7 = i6 + 1;
            iArr[i6] = c08050Dk.A03;
            i = i7 + 1;
            iArr[i7] = c08050Dk.A04;
            iArr2[i2] = c08050Dk.A07.ordinal();
            iArr3[i2] = c08050Dk.A06.ordinal();
        }
        this.A03 = c0a7.A06;
        this.A06 = c0a7.A0A;
        this.A02 = c0a7.A07;
        this.A01 = c0a7.A01;
        this.A05 = c0a7.A09;
        this.A00 = c0a7.A00;
        this.A04 = c0a7.A08;
        this.A08 = c0a7.A0D;
        this.A09 = c0a7.A0E;
        this.A0A = c0a7.A0G;
    }

    public BackStackRecordState(Parcel parcel) {
        this.A0D = parcel.createIntArray();
        this.A07 = parcel.createStringArrayList();
        this.A0C = parcel.createIntArray();
        this.A0B = parcel.createIntArray();
        this.A03 = parcel.readInt();
        this.A06 = parcel.readString();
        this.A02 = parcel.readInt();
        this.A01 = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.A05 = (CharSequence) creator.createFromParcel(parcel);
        this.A00 = parcel.readInt();
        this.A04 = (CharSequence) creator.createFromParcel(parcel);
        this.A08 = parcel.createStringArrayList();
        this.A09 = parcel.createStringArrayList();
        this.A0A = AnonymousClass001.A1N(parcel.readInt());
    }
}
