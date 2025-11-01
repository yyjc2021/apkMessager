package com.facebook.common.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Objects;
import com.google.common.base.Supplier;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C271117u;
import p000X.C51T;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class Either implements Supplier, Parcelable {
    public static final Parcelable.Creator CREATOR = new C271117u(0);
    public Object A00;
    public Object A01;
    public boolean A02;

    @NeverInline
    public static Either A00(Object obj) {
        Either either = new Either();
        either.A00 = obj;
        either.A01 = null;
        either.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return either;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Either) {
            return Objects.equal(get(), ((Either) obj).get());
        }
        return false;
    }

    @Override // com.google.common.base.Supplier
    @NeverInline
    public Object get() {
        return this.A02 ? this.A00 : this.A01;
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("Either.%s(%s)", this.A02 ? "left" : "right", String.valueOf(get()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.A00);
        parcel.writeValue(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
    }

    public /* synthetic */ Either(Parcel parcel, C271117u c271117u) {
        this(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{get()});
    }

    public Either(Parcel parcel) {
        Object objA08 = C51T.A08(parcel);
        Object objA082 = C51T.A08(parcel);
        boolean zA0L = C51T.A0L(parcel);
        this.A00 = objA08;
        this.A01 = objA082;
        this.A02 = zA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
