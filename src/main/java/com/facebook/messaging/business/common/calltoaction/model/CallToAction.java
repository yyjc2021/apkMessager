package com.facebook.messaging.business.common.calltoaction.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C3jX;
import p000X.C4M6;
import p000X.C77873ja;
import p000X.EnumC77883jb;

/* loaded from: classes3.dex */
public class CallToAction implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(5);
    public final Uri A00;
    public final Uri A01;
    public final CTACustomerFeedback A02;
    public final CTAInformationIdentify A03;
    public final CTAPaymentInfo A04;
    public final CTAUserConfirmation A05;
    public final EnumC77883jb A06;
    public final C3jX A07;
    public final CallToActionSimpleTarget A08;
    public final PlatformRefParams A09;
    public final MessengerWebViewParams A0A;
    public final Long A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;

    public CallToAction(Parcel parcel) {
        C3jX c3jXValueOf;
        this.A0E = parcel.readString();
        this.A0I = parcel.readString();
        this.A00 = (Uri) C18O.A07(parcel, Uri.class);
        this.A01 = (Uri) C18O.A07(parcel, Uri.class);
        String string = parcel.readString();
        if (string == null || string.length() == 0) {
            c3jXValueOf = null;
        } else {
            c3jXValueOf = null;
            try {
                c3jXValueOf = C3jX.valueOf(string);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.A07 = c3jXValueOf;
        this.A08 = (CallToActionSimpleTarget) C18O.A07(parcel, CallToActionSimpleTarget.class);
        this.A0K = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0J = C18P.A1T(parcel);
        this.A0L = parcel.readInt() == 1;
        this.A05 = (CTAUserConfirmation) C18O.A07(parcel, CTAUserConfirmation.class);
        this.A04 = (CTAPaymentInfo) C18O.A07(parcel, CTAPaymentInfo.class);
        this.A03 = (CTAInformationIdentify) C18O.A07(parcel, CTAInformationIdentify.class);
        this.A09 = (PlatformRefParams) C18O.A07(parcel, PlatformRefParams.class);
        this.A0F = parcel.readString();
        this.A0A = (MessengerWebViewParams) C18O.A07(parcel, MessengerWebViewParams.class);
        this.A0G = parcel.readString();
        this.A06 = (EnumC77883jb) parcel.readSerializable();
        this.A02 = (CTACustomerFeedback) C18O.A07(parcel, CTACustomerFeedback.class);
        this.A0D = parcel.readString();
        this.A0B = (Long) parcel.readValue(Long.TYPE.getClassLoader());
        this.A0H = parcel.readString();
        this.A0C = parcel.readString();
    }

    public final String A00() {
        String str = this.A0I;
        if (str == null) {
            return "";
        }
        String upperCaseLocaleSafe = StringLocaleUtil.toUpperCaseLocaleSafe(str);
        C24750yX.A0F(upperCaseLocaleSafe);
        return upperCaseLocaleSafe;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                CallToAction callToAction = (CallToAction) obj;
                if (this.A0K != callToAction.A0K || this.A0J != callToAction.A0J || this.A0L != callToAction.A0L || !C24750yX.areEqual(this.A0E, callToAction.A0E) || !C24750yX.areEqual(this.A0I, callToAction.A0I) || !C24750yX.areEqual(this.A00, callToAction.A00) || !C24750yX.areEqual(this.A01, callToAction.A01) || this.A07 != callToAction.A07 || !C24750yX.areEqual(this.A08, callToAction.A08) || !C24750yX.areEqual(this.A05, callToAction.A05) || !C24750yX.areEqual(this.A04, callToAction.A04) || !C24750yX.areEqual(this.A03, callToAction.A03) || !C24750yX.areEqual(this.A0F, callToAction.A0F) || !C24750yX.areEqual(this.A0A, callToAction.A0A) || !C24750yX.areEqual(this.A0G, callToAction.A0G) || this.A06 != callToAction.A06 || !C24750yX.areEqual(this.A02, callToAction.A02) || !C24750yX.areEqual(this.A0D, callToAction.A0D) || !C24750yX.areEqual(this.A0B, callToAction.A0B) || !C24750yX.areEqual(this.A0H, callToAction.A0H) || !C24750yX.areEqual(this.A0C, callToAction.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.A0E, this.A0I, this.A00, this.A01, this.A07, this.A08, Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0L), this.A05, this.A04, this.A03, this.A0F, this.A0A, this.A0G, this.A06, this.A02, this.A0D, this.A0B, this.A0H, this.A0C});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0I);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        C3jX c3jX = this.A07;
        parcel.writeString(c3jX != null ? c3jX.name() : null);
        parcel.writeParcelable(this.A08, i);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A09, i);
        parcel.writeString(this.A0F);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeString(this.A0G);
        parcel.writeSerializable(this.A06);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0D);
        parcel.writeValue(this.A0B);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0C);
    }

    public CallToAction(C77873ja c77873ja) {
        this.A0E = c77873ja.A0E;
        this.A0I = c77873ja.A0I;
        this.A00 = c77873ja.A00;
        this.A01 = c77873ja.A01;
        this.A07 = c77873ja.A07;
        this.A08 = c77873ja.A08;
        this.A0K = c77873ja.A0L;
        this.A0J = c77873ja.A0J;
        this.A0L = c77873ja.A0K;
        this.A05 = c77873ja.A05;
        this.A04 = c77873ja.A04;
        this.A03 = c77873ja.A03;
        this.A09 = c77873ja.A09;
        this.A0F = c77873ja.A0F;
        this.A0A = c77873ja.A0A;
        this.A0G = c77873ja.A0G;
        this.A06 = c77873ja.A06;
        this.A02 = c77873ja.A02;
        this.A0D = c77873ja.A0D;
        this.A0B = c77873ja.A0B;
        this.A0H = c77873ja.A0H;
        this.A0C = c77873ja.A0C;
    }
}
