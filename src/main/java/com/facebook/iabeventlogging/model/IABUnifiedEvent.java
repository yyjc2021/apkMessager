package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import com.facebook.browser.iabcontext.IabCommonTrait;
import java.util.List;
import p000X.AbstractC36434HSp;
import p000X.AbstractC47163MdS;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.MJR;
import p000X.MJe;

/* loaded from: classes9.dex */
public final class IABUnifiedEvent extends IABEvent {
    public final long A00;
    public final long A01;
    public final IabCommonTrait A02;
    public final MJR A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IABUnifiedEvent(IabCommonTrait iabCommonTrait, MJR mjr, Integer num, String str, String str2, String str3, List list, long j, long j2) {
        super(MJe.A0Z, str, j, j2);
        C18O.A1N(str, 1, num);
        this.A06 = str;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = mjr;
        this.A04 = num;
        this.A05 = str2;
        this.A07 = str3;
        this.A02 = iabCommonTrait;
        this.A08 = list;
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABUnifiedEvent{");
        sbA0o.append(", type=");
        sbA0o.append(super.A02);
        sbA0o.append(", iabSessionId='");
        sbA0o.append(this.A06);
        sbA0o.append('\'');
        sbA0o.append(", eventTs=");
        sbA0o.append(this.A01);
        sbA0o.append(", createdAtTs=");
        sbA0o.append(this.A00);
        sbA0o.append(", unifiedEventName=");
        sbA0o.append(this.A03);
        sbA0o.append(", unifiedEventCategory=");
        sbA0o.append(AbstractC47163MdS.A00(this.A04));
        sbA0o.append(", reason=");
        sbA0o.append(this.A05);
        sbA0o.append(AbstractC36434HSp.A00(15));
        sbA0o.append(this.A07);
        sbA0o.append(", iabContext=");
        sbA0o.append(this.A02);
        sbA0o.append(", postClickEligibleExperienceTypes=");
        sbA0o.append(this.A08);
        String strA0f = AnonymousClass001.A0f(sbA0o);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        C18N.A1D(parcel, this.A03);
        parcel.writeString(AbstractC47163MdS.A00(this.A04));
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A02, i);
        parcel.writeList(this.A08);
    }
}
