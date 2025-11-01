package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes9.dex */
public final class IABHistoryEvent extends IABEvent {
    public Long A00;
    public Long A01;
    public Long A02;
    public String A03;
    public boolean A04;
    public String[] A05;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABDropPixelsEvent{");
        sbA0o.append("urls='");
        sbA0o.append(this.A05);
        sbA0o.append('\'');
        sbA0o.append(", startTs='");
        sbA0o.append(this.A02);
        sbA0o.append('\'');
        sbA0o.append(", fullyLoadedTs='");
        sbA0o.append(this.A00);
        sbA0o.append('\'');
        sbA0o.append(", interactiveTs='");
        sbA0o.append(this.A01);
        sbA0o.append('\'');
        sbA0o.append(", isJsNavigation='");
        sbA0o.append(this.A04);
        sbA0o.append('\'');
        sbA0o.append(", tabId='");
        sbA0o.append(this.A03);
        sbA0o.append('\'');
        IABEvent.A03(this, sbA0o, '\'');
        return AnonymousClass002.A09(sbA0o, super.A00);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringArray(this.A05);
        Long l = this.A02;
        parcel.writeLong(l == null ? -1L : l.longValue());
        Long l2 = this.A01;
        parcel.writeLong(l2 == null ? -1L : l2.longValue());
        Long l3 = this.A00;
        parcel.writeLong(l3 != null ? l3.longValue() : -1L);
        parcel.writeInt(this.A04 ? 1 : 0);
        String str = this.A03;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
    }
}
