package com.facebook.messaging.threadview.params;

import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.bmcconversionfoundations.pdp.params.PdpInitParams;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.communitymessaging.adminonboarding.hintcard.HintCardParams;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import p000X.AbstractC19000nL;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C4IE;
import p000X.C51T;
import p000X.ECm;
import p000X.EnumC83273tb;

/* loaded from: classes4.dex */
public final class ThreadViewMessagesInitParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(69);
    public final Intent A00;
    public final PdpInitParams A01;
    public final CallToActionContextParams A02;
    public final CallToAction A03;
    public final PlatformRefParams A04;
    public final HintCardParams A05;
    public final ComposerInitParams A06;
    public final ThreadKey A07;
    public final GroupThreadAssociatedFbGroup A08;
    public final C4IE A09;
    public final EnumC83273tb A0A;
    public final Integer A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;

    public ThreadViewMessagesInitParams(Parcel parcel) {
        CallToAction callToAction;
        CallToActionContextParams callToActionContextParams;
        boolean zA0L;
        boolean zA0L2;
        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup;
        ThreadKey threadKey;
        PdpInitParams pdpInitParams;
        this.A06 = (ComposerInitParams) parcel.readParcelable(ComposerInitParams.class.getClassLoader());
        this.A0G = parcel.readString();
        this.A00 = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.A09 = (C4IE) parcel.readSerializable();
        this.A04 = (PlatformRefParams) parcel.readParcelable(PlatformRefParams.class.getClassLoader());
        parcel.readInt();
        HintCardParams hintCardParams = null;
        try {
            callToAction = (CallToAction) parcel.readParcelable(CallToAction.class.getClassLoader());
            callToActionContextParams = (CallToActionContextParams) parcel.readParcelable(CallToActionContextParams.class.getClassLoader());
        } catch (BadParcelableException e) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read CallToAction from parcel during app upgrade", e);
            callToAction = null;
            callToActionContextParams = null;
        }
        this.A03 = callToAction;
        this.A02 = callToActionContextParams;
        this.A0E = parcel.readString();
        this.A0F = parcel.readString();
        this.A0J = parcel.readString();
        this.A0B = C51T.A07(parcel);
        this.A0N = C51T.A0L(parcel);
        this.A0M = C51T.A0L(parcel);
        try {
            zA0L = C51T.A0L(parcel);
        } catch (BadParcelableException e2) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read shouldFinishActivityWhenLeaveThread from parcel", e2);
            zA0L = false;
        }
        this.A0L = zA0L;
        try {
            zA0L2 = C51T.A0L(parcel);
        } catch (BadParcelableException e3) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read startSpeechMode from parcel", e3);
            zA0L2 = false;
        }
        this.A0O = zA0L2;
        this.A0K = parcel.readString();
        try {
            groupThreadAssociatedFbGroup = (GroupThreadAssociatedFbGroup) parcel.readParcelable(GroupThreadAssociatedFbGroup.class.getClassLoader());
        } catch (BadParcelableException e4) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read GroupThreadAssociatedFbGroup from parcel", e4);
            groupThreadAssociatedFbGroup = null;
        }
        this.A08 = groupThreadAssociatedFbGroup;
        try {
            threadKey = (ThreadKey) parcel.readParcelable(ThreadKey.class.getClassLoader());
        } catch (BadParcelableException e5) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read gameThreadKey from parcel", e5);
            threadKey = null;
        }
        this.A07 = threadKey;
        this.A0D = parcel.readString();
        this.A0C = parcel.readString();
        this.A0H = parcel.readString();
        this.A0A = (EnumC83273tb) C51T.A06(parcel, EnumC83273tb.class);
        try {
            pdpInitParams = (PdpInitParams) parcel.readParcelable(PdpInitParams.class.getClassLoader());
        } catch (BadParcelableException e6) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read pdpInitParams from parcel", e6);
            pdpInitParams = null;
        }
        this.A01 = pdpInitParams;
        this.A0I = parcel.readString();
        try {
            hintCardParams = (HintCardParams) parcel.readParcelable(HintCardParams.class.getClassLoader());
        } catch (BadParcelableException e7) {
            AbstractC19000nL.A04("ThreadViewMessagesInitParams", "Failed to read hintCardParams from parcel", e7);
        }
        this.A05 = hintCardParams;
    }

    public static final ECm A00() {
        return new ECm();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0G);
        parcel.writeParcelable(this.A00, i);
        parcel.writeSerializable(this.A09);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0J);
        C51T.A0G(parcel, this.A0B);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0K);
        parcel.writeParcelable(this.A08, i);
        parcel.writeParcelable(this.A07, i);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0H);
        C51T.A0F(parcel, this.A0A);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A0I);
        parcel.writeParcelable(this.A05, i);
    }

    public ThreadViewMessagesInitParams(ECm eCm) {
        this.A06 = eCm.A06;
        this.A0G = eCm.A0G;
        this.A00 = eCm.A00;
        this.A09 = eCm.A09;
        this.A04 = eCm.A04;
        this.A03 = eCm.A03;
        this.A02 = eCm.A02;
        this.A0E = eCm.A0E;
        this.A0F = eCm.A0F;
        this.A07 = eCm.A07;
        this.A0J = eCm.A0J;
        this.A0B = eCm.A0B;
        this.A0N = eCm.A0N;
        this.A0M = eCm.A0M;
        this.A0L = eCm.A0L;
        this.A0O = eCm.A0O;
        this.A0K = eCm.A0K;
        this.A08 = eCm.A08;
        this.A0D = eCm.A0D;
        this.A0C = eCm.A0C;
        this.A0H = eCm.A0H;
        this.A0A = eCm.A0A;
        this.A01 = eCm.A01;
        this.A0I = eCm.A0I;
        this.A05 = eCm.A05;
    }
}
