package com.facebook.messaging.presence.unifiedpresence;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.presence.api.model.Note;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class UnifiedPresenceViewLoggerItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(54);
    public final Note A00;
    public final ImmutableMap A01;
    public final Long A02;
    public final Long A03;
    public final String A04;
    public final boolean A05;

    public UnifiedPresenceViewLoggerItem(Parcel parcel) {
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.Boolean");
        this.A05 = AnonymousClass001.A1U(value);
        Class cls = Long.TYPE;
        this.A03 = (Long) parcel.readValue(cls.getClassLoader());
        this.A02 = (Long) parcel.readValue(cls.getClassLoader());
        this.A04 = (String) parcel.readValue(String.class.getClassLoader());
        this.A01 = C51T.A04(parcel);
        this.A00 = (Note) C18O.A07(parcel, Note.class);
    }

    public UnifiedPresenceViewLoggerItem(Note note, ImmutableMap immutableMap, Long l, Long l2, String str, boolean z) {
        this.A05 = z;
        this.A03 = l2;
        this.A02 = l;
        this.A04 = str;
        this.A01 = immutableMap;
        this.A00 = note;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof UnifiedPresenceViewLoggerItem)) {
            return false;
        }
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = (UnifiedPresenceViewLoggerItem) obj;
        return this.A05 == unifiedPresenceViewLoggerItem.A05 && C24750yX.areEqual(this.A03, unifiedPresenceViewLoggerItem.A03) && C24750yX.areEqual(this.A02, unifiedPresenceViewLoggerItem.A02) && C24750yX.areEqual(this.A04, unifiedPresenceViewLoggerItem.A04) && C24750yX.areEqual(this.A01, unifiedPresenceViewLoggerItem.A01) && C24750yX.areEqual(this.A00, unifiedPresenceViewLoggerItem.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A05), this.A02, this.A04, this.A01, this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(Boolean.valueOf(this.A05));
        parcel.writeValue(this.A03);
        parcel.writeValue(this.A02);
        parcel.writeValue(this.A04);
        parcel.writeMap(this.A01);
        parcel.writeParcelable(this.A00, 0);
    }
}
