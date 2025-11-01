package com.facebook.messaging.threadview.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import java.util.Arrays;
import java.util.List;
import p000X.C141006ie;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EnumC28021Bz;
import p000X.FKV;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class ThreadViewParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(70);
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public ThreadKey A08;
    public NavigationTrigger A09;
    public MessageDeepLinkInfo A0A;
    public ThreadAndMaybeMessage A0B;
    public ThreadViewMessagesInitParams A0C;
    public FKV A0D;
    public EnumC28021Bz A0E;
    public ThreadPreviewParams A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public List A0T;
    public List A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;

    public ThreadViewParams(C141006ie c141006ie) {
        ThreadKey threadKey = c141006ie.A08;
        if (threadKey == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.A08 = threadKey;
        this.A0C = c141006ie.A0C;
        EnumC28021Bz enumC28021Bz = c141006ie.A0E;
        if (enumC28021Bz == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.A0E = enumC28021Bz;
        this.A09 = c141006ie.A09;
        this.A0A = c141006ie.A0A;
        this.A02 = c141006ie.A02;
        this.A0f = c141006ie.A0f;
        this.A0k = c141006ie.A0k;
        this.A04 = c141006ie.A04;
        this.A0Y = c141006ie.A0Y;
        this.A0X = c141006ie.A0X;
        this.A0Z = c141006ie.A0Z;
        this.A0a = c141006ie.A0a;
        this.A0d = c141006ie.A0d;
        this.A06 = c141006ie.A06;
        this.A0D = c141006ie.A0D;
        this.A0W = c141006ie.A0W;
        this.A0G = c141006ie.A0G;
        this.A0F = c141006ie.A0F;
        this.A0B = c141006ie.A0B;
        this.A0c = c141006ie.A0c;
        this.A0P = c141006ie.A0P;
        this.A0Q = c141006ie.A0Q;
        this.A07 = c141006ie.A07;
        this.A0b = c141006ie.A0b;
        this.A01 = c141006ie.A01;
        this.A0I = c141006ie.A0I;
        this.A0J = c141006ie.A0J;
        this.A0K = c141006ie.A0K;
        this.A0M = c141006ie.A0M;
        this.A0L = c141006ie.A0L;
        this.A0N = c141006ie.A0N;
        this.A0O = c141006ie.A0O;
        this.A0U = c141006ie.A0U;
        this.A0T = c141006ie.A0T;
        this.A0j = c141006ie.A0j;
        this.A0S = c141006ie.A0S;
        this.A0h = c141006ie.A0h;
        this.A0R = c141006ie.A0R;
        this.A00 = c141006ie.A00;
        this.A05 = c141006ie.A05;
        this.A03 = c141006ie.A03;
        this.A0e = c141006ie.A0e;
        this.A0i = c141006ie.A0i;
        this.A0H = c141006ie.A0H;
        this.A0g = c141006ie.A0g;
        this.A0V = c141006ie.A0V;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadViewParams) {
                ThreadViewParams threadViewParams = (ThreadViewParams) obj;
                if (!C24750yX.areEqual(this.A08, threadViewParams.A08) || !C24750yX.areEqual(this.A0C, threadViewParams.A0C) || this.A0E != threadViewParams.A0E || !C24750yX.areEqual(this.A09, threadViewParams.A09) || !C24750yX.areEqual(this.A0A, threadViewParams.A0A) || this.A02 != threadViewParams.A02 || this.A0f != threadViewParams.A0f || this.A0k != threadViewParams.A0k || this.A04 != threadViewParams.A04 || this.A0Y != threadViewParams.A0Y || this.A0X != threadViewParams.A0X || this.A0Z != threadViewParams.A0Z || this.A0a != threadViewParams.A0a || this.A0d != threadViewParams.A0d || this.A06 != threadViewParams.A06 || this.A0D != threadViewParams.A0D || this.A0W != threadViewParams.A0W || this.A0G != threadViewParams.A0G || !C24750yX.areEqual(this.A0F, threadViewParams.A0F) || !C24750yX.areEqual(this.A0B, threadViewParams.A0B) || this.A0c != threadViewParams.A0c || !C24750yX.areEqual(this.A0P, threadViewParams.A0P) || !C24750yX.areEqual(this.A0Q, threadViewParams.A0Q) || this.A07 != threadViewParams.A07 || this.A0b != threadViewParams.A0b || this.A01 != threadViewParams.A01 || !C24750yX.areEqual(this.A0I, threadViewParams.A0I) || !C24750yX.areEqual(this.A0J, threadViewParams.A0J) || !C24750yX.areEqual(this.A0K, threadViewParams.A0K) || !C24750yX.areEqual(this.A0M, threadViewParams.A0M) || !C24750yX.areEqual(this.A0L, threadViewParams.A0L) || !C24750yX.areEqual(this.A0N, threadViewParams.A0N) || !C24750yX.areEqual(this.A0O, threadViewParams.A0O) || !C24750yX.areEqual(this.A0U, threadViewParams.A0U) || !C24750yX.areEqual(this.A0T, threadViewParams.A0T) || this.A0j != threadViewParams.A0j || !C24750yX.areEqual(this.A0S, threadViewParams.A0S) || this.A0h != threadViewParams.A0h || !C24750yX.areEqual(this.A0R, threadViewParams.A0R) || this.A00 != threadViewParams.A00 || this.A05 != threadViewParams.A05 || this.A03 != threadViewParams.A03 || this.A0e != threadViewParams.A0e || this.A0i != threadViewParams.A0i || !C24750yX.areEqual(this.A0H, threadViewParams.A0H) || this.A0g != threadViewParams.A0g || this.A0V != threadViewParams.A0V) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = new Object[45];
        System.arraycopy(new Object[]{this.A0K, this.A0M, this.A0L, this.A0N, this.A0O, this.A0U, this.A0T, Boolean.valueOf(this.A0j), this.A0S, Boolean.valueOf(this.A0h), this.A0R, Long.valueOf(this.A05), Long.valueOf(this.A03), Boolean.valueOf(this.A0e), Boolean.valueOf(this.A0i), this.A0H, Boolean.valueOf(this.A0g), Boolean.valueOf(this.A0V)}, C18O.A1X(new Object[]{this.A08, this.A0C, this.A0E, this.A09, this.A0A, Integer.valueOf(this.A02), Boolean.valueOf(this.A0f), Boolean.valueOf(this.A0k), Long.valueOf(this.A04), Boolean.valueOf(this.A0Y), Boolean.valueOf(this.A0X), Boolean.valueOf(this.A0Z), Boolean.valueOf(this.A0a), Boolean.valueOf(this.A0d), Long.valueOf(this.A06), this.A0D, Boolean.valueOf(this.A0W), this.A0G, this.A0F, this.A0B, Boolean.valueOf(this.A0c), this.A0P, this.A0Q, Long.valueOf(this.A07), Integer.valueOf(this.A01), this.A0I, this.A0J}, objArr) ? 1 : 0, objArr, 27, 18);
        return Arrays.hashCode(objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A08, i);
        parcel.writeParcelable(this.A0C, i);
        parcel.writeSerializable(this.A0E);
        parcel.writeParcelable(this.A09, i);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A0f ? 1 : 0);
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeLong(this.A04);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeLong(this.A06);
        parcel.writeSerializable(this.A0D);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeString(this.A0G);
        parcel.writeParcelable(this.A0F, i);
        parcel.writeParcelable(this.A0B, i);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeString(this.A0P);
        parcel.writeString(this.A0Q);
        parcel.writeLong(this.A07);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0O);
        parcel.writeList(this.A0U);
        parcel.writeList(this.A0T);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeString(this.A0S);
        parcel.writeInt(this.A0h ? 1 : 0);
        parcel.writeString(this.A0R);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0i ? 1 : 0);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
    }
}
