package com.facebook.messaging.business.common.calltoaction;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import p000X.AbstractC54002ao;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.EnumC28021Bz;
import p000X.EnumC32459FLb;
import p000X.GJL;
import p000X.HVy;
import p000X.InterfaceC21947Ad6;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CallToActionContextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(74);
    public Bundle A00;
    public C0X0 A01;
    public FbUserSession A02;
    public EnumC32459FLb A03;
    public InterfaceC21947Ad6 A04;
    public Message A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public NavigationTrigger A08;
    public EnumC28021Bz A09;
    public MessengerWebViewParams A0A;
    public ImmutableMap A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;

    public CallToActionContextParams(GJL gjl) {
        this.A01 = gjl.A01;
        this.A06 = gjl.A06;
        this.A07 = gjl.A07;
        this.A05 = gjl.A05;
        this.A04 = gjl.A04;
        this.A00 = gjl.A00;
        this.A08 = gjl.A08;
        this.A0E = gjl.A0D;
        this.A0F = gjl.A0E;
        this.A0D = gjl.A0C;
        this.A03 = gjl.A03;
        this.A09 = gjl.A09;
        this.A0A = gjl.A0A;
        this.A0B = gjl.A0G.build();
        this.A0G = gjl.A0F;
        this.A0C = gjl.A0B;
        this.A02 = gjl.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallToActionContextParams) {
                CallToActionContextParams callToActionContextParams = (CallToActionContextParams) obj;
                if (this.A0G != callToActionContextParams.A0G || !AbstractC54002ao.A01(this.A06, callToActionContextParams.A06) || !AbstractC54002ao.A01(this.A07, callToActionContextParams.A07) || !AbstractC54002ao.A01(this.A05, callToActionContextParams.A05) || !AbstractC54002ao.A01(this.A00, callToActionContextParams.A00) || !AbstractC54002ao.A01(this.A08, callToActionContextParams.A08) || !AbstractC54002ao.A01(this.A0C, callToActionContextParams.A0C) || !AbstractC54002ao.A01(this.A0E, callToActionContextParams.A0E) || !AbstractC54002ao.A01(this.A0F, callToActionContextParams.A0F) || !AbstractC54002ao.A01(this.A0D, callToActionContextParams.A0D) || this.A03 != callToActionContextParams.A03 || this.A09 != callToActionContextParams.A09 || !AbstractC54002ao.A01(this.A0A, callToActionContextParams.A0A) || !AbstractC54002ao.A01(this.A0B, callToActionContextParams.A0B) || !AbstractC54002ao.A01(this.A01, callToActionContextParams.A01) || !AbstractC54002ao.A01(this.A04, callToActionContextParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A06, this.A07, this.A05, this.A00, this.A08, this.A0C, this.A0E, this.A0F, this.A0D, this.A03, this.A09, this.A0A, this.A0B, this.A01, this.A04, Boolean.valueOf(this.A0G)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeBundle(this.A00);
        parcel.writeParcelable(this.A08, i);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0D);
        EnumC28021Bz enumC28021Bz = this.A09;
        parcel.writeString(enumC28021Bz != null ? enumC28021Bz.name() : null);
        EnumC32459FLb enumC32459FLb = this.A03;
        parcel.writeString(enumC32459FLb != null ? enumC32459FLb.name() : null);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeSerializable(this.A0B);
        parcel.writeByte(this.A0G ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A0C);
    }
}
