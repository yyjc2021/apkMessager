package com.facebook.smartcapture.logging;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AnonymousClass085;
import p000X.C24750yX;
import p000X.ECH;

/* loaded from: classes9.dex */
public final class DefaultSmartCaptureLoggerProvider implements Parcelable, SmartCaptureLoggerProvider {
    public static final Parcelable.Creator CREATOR = new Creator();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.smartcapture.logging.SmartCaptureLoggerProvider
    public SmartCaptureLogger get(Context context) {
        C24750yX.A0G(context, 0);
        return (SmartCaptureLogger) AbstractC272018e.A07(context, 132490);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }

    public final class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            ECH.A1B(parcel);
            DefaultSmartCaptureLoggerProvider defaultSmartCaptureLoggerProvider = new DefaultSmartCaptureLoggerProvider();
            synchronized (AnonymousClass085.A00) {
            }
            return defaultSmartCaptureLoggerProvider;
        }

        @Override // android.os.Parcelable.Creator
        public final DefaultSmartCaptureLoggerProvider[] newArray(int i) {
            return new DefaultSmartCaptureLoggerProvider[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DefaultSmartCaptureLoggerProvider createFromParcel(Parcel parcel) {
            ECH.A1B(parcel);
            return new DefaultSmartCaptureLoggerProvider();
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new DefaultSmartCaptureLoggerProvider[i];
        }
    }
}
