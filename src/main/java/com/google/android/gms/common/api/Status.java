package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import p000X.AbstractC48712Cu;
import p000X.AbstractC69133El;
import p000X.AbstractC94814cG;
import p000X.C4JL;
import p000X.C61592qo;
import p000X.C7TJ;

/* loaded from: classes2.dex */
public final class Status extends AbstractSafeParcelable implements C4JL, ReflectedParcelable {
    public final int A00;
    public final PendingIntent A01;
    public final ConnectionResult A02;
    public final String A03;
    public static final Status A09 = new Status(-1, null);
    public static final Status A08 = new Status(0, null);
    public static final Status A07 = new Status(14, null);
    public static final Status A06 = new Status(8, null);
    public static final Status A0A = new Status(15, null);
    public static final Status A04 = new Status(16, null);
    public static final Status A0B = new Status(17, null);
    public static final Status A05 = new Status(18, null);
    public static final Parcelable.Creator CREATOR = new C61592qo(97);

    public Status(PendingIntent pendingIntent, ConnectionResult connectionResult, String str, int i) {
        this.A00 = i;
        this.A03 = str;
        this.A01 = pendingIntent;
        this.A02 = connectionResult;
    }

    public void A00(Activity activity, int i) throws IntentSender.SendIntentException {
        PendingIntent pendingIntent = this.A01;
        if (pendingIntent != null) {
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null);
        }
    }

    @Override // p000X.C4JL
    public Status BFZ() {
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.A00 == status.A00 && AbstractC94814cG.A01(this.A03, status.A03) && AbstractC94814cG.A01(this.A01, status.A01) && AbstractC94814cG.A01(this.A02, status.A02);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), this.A03, this.A01, this.A02});
    }

    public String toString() {
        C7TJ c7tjA00 = AbstractC94814cG.A00(this);
        String strA00 = this.A03;
        if (strA00 == null) {
            strA00 = AbstractC69133El.A00(this.A00);
        }
        c7tjA00.A00(strA00, "statusCode");
        c7tjA00.A00(this.A01, "resolution");
        return c7tjA00.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A0A(parcel, this.A03, 2);
        AbstractC48712Cu.A09(parcel, this.A01, 3, i);
        AbstractC48712Cu.A09(parcel, this.A02, 4, i);
        AbstractC48712Cu.A05(parcel, iA01);
    }

    public Status(int i, String str) {
        this(null, null, str, i);
    }
}
