package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.NN9;

/* loaded from: classes9.dex */
public final class IABCopyLinkEvent extends IABEvent {
    public IabCommonTrait A00;
    public String A01;
    public List A02;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABCopyLinkEvent{");
        sbA0o.append("targetUrl='");
        IABEvent.A03(this, sbA0o, AbstractC44814L6t.A00(this.A01, sbA0o));
        IABEvent.A01(super.A00, sbA0o);
        sbA0o.append(this.A00);
        sbA0o.append(", eligibleExperiences=");
        IABEvent.A04(sbA0o, this.A02);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeStringArray(NN9.A01(this.A02));
    }
}
