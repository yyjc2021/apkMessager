package com.facebook.payments.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.p093ui.MediaGridTextLayoutParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC93744aC;
import p000X.C48759NRt;
import p000X.ML6;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ItemFormData implements PaymentsFormData {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(10);
    public int A00;
    public int A01;
    public Parcelable A02;
    public MediaGridTextLayoutParams A03;
    public ImmutableMap A04;

    public ItemFormData(Parcelable parcelable, MediaGridTextLayoutParams mediaGridTextLayoutParams, ImmutableMap immutableMap, int i, int i2) {
        this.A01 = i2;
        this.A00 = i;
        this.A03 = mediaGridTextLayoutParams;
        this.A02 = parcelable;
        this.A04 = immutableMap;
        boolean z = true;
        Preconditions.checkArgument(i <= i2);
        ImmutableMap immutableMap2 = this.A04;
        if (!immutableMap2.containsKey(ML6.TITLE) && this.A03 == null) {
            z = false;
        }
        Preconditions.checkArgument(z);
        FormFieldAttributes formFieldAttributes = (FormFieldAttributes) immutableMap2.get(ML6.PRICE);
        if (formFieldAttributes != null) {
            Preconditions.checkArgument(AbstractC93744aC.A1X(formFieldAttributes.A03, FormFieldProperty.HIDDEN));
        }
        FormFieldAttributes formFieldAttributes2 = (FormFieldAttributes) immutableMap2.get(ML6.SUBTITLE);
        if (formFieldAttributes2 != null) {
            Preconditions.checkArgument(AbstractC93744aC.A1X(formFieldAttributes2.A03, FormFieldProperty.HIDDEN));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeMap(this.A04);
    }
}
