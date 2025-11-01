package com.facebook.smartcapture.logging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.AnonymousClass085;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.Pf7;

/* loaded from: classes9.dex */
public final class CommonLoggingFields implements Parcelable {
    public Map _tagsMap;
    public Pf7 featureLevel;
    public String flowType;
    public String product;
    public String sessionId;
    public String submissionId;
    public Bundle tags;
    public static final Companion Companion = new Companion();
    public static final CommonLoggingFields NO_OP_LOGGING_FIELDS = new CommonLoggingFields(Pf7.A02, "", "", null, null, null);
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.facebook.smartcapture.logging.CommonLoggingFields$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            C24750yX.A0G(parcel, 0);
            CommonLoggingFields commonLoggingFields = new CommonLoggingFields(parcel);
            synchronized (AnonymousClass085.A00) {
            }
            return commonLoggingFields;
        }

        @Override // android.os.Parcelable.Creator
        public CommonLoggingFields[] newArray(int i) {
            return new CommonLoggingFields[i];
        }

        @Override // android.os.Parcelable.Creator
        public CommonLoggingFields createFromParcel(Parcel parcel) {
            C24750yX.A0G(parcel, 0);
            return new CommonLoggingFields(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new CommonLoggingFields[i];
        }
    };

    public CommonLoggingFields(Parcel parcel) {
        C24750yX.A0G(parcel, 1);
        Pf7 pf7 = (Pf7) parcel.readSerializable();
        if (pf7 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.featureLevel = pf7;
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.flowType = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.product = string2;
        this.sessionId = parcel.readString();
        Bundle bundle = parcel.readBundle(String.class.getClassLoader());
        this.tags = bundle;
        this._tagsMap = Companion.bundleToMap(bundle);
        this.submissionId = parcel.readString();
    }

    public static final Parcelable.Creator getCREATOR() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Pf7 getFeatureLevel() {
        return this.featureLevel;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final String getProduct() {
        return this.product;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSubmissionId() {
        return this.submissionId;
    }

    public final Bundle getTags() {
        return this.tags;
    }

    public final Map getTagsMap() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this._tagsMap);
        C24750yX.A0C(mapUnmodifiableMap);
        return mapUnmodifiableMap;
    }

    public final void setFeatureLevel(Pf7 pf7) {
        C24750yX.A0G(pf7, 0);
        this.featureLevel = pf7;
    }

    public final void setFlowType(String str) {
        C24750yX.A0G(str, 0);
        this.flowType = str;
    }

    public final void setProduct(String str) {
        C24750yX.A0G(str, 0);
        this.product = str;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setSubmissionId(String str) {
        this.submissionId = str;
    }

    public final void setTags(Bundle bundle) {
        this.tags = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.featureLevel);
        parcel.writeString(this.flowType);
        parcel.writeString(this.product);
        parcel.writeString(this.sessionId);
        parcel.writeBundle(this.tags);
        parcel.writeString(this.submissionId);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final Map bundleToMap(Bundle bundle) {
            HashMap mapA0w = AnonymousClass001.A0w();
            if (bundle != null) {
                Iterator itA0z = AnonymousClass001.A0z(bundle);
                while (itA0z.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA0z);
                    mapA0w.put(strA0h, bundle.getString(strA0h));
                }
            }
            return mapA0w;
        }

        public final Parcelable.Creator getCREATOR() {
            return CommonLoggingFields.CREATOR;
        }

        public final CommonLoggingFields getNO_OP_LOGGING_FIELDS() {
            return CommonLoggingFields.NO_OP_LOGGING_FIELDS;
        }

        public Companion() {
        }
    }

    public CommonLoggingFields(Pf7 pf7, String str, String str2, String str3, Bundle bundle, String str4) {
        C18Q.A0W(pf7, str, str2);
        this.featureLevel = pf7;
        this.flowType = str;
        this.product = str2;
        this.sessionId = str3;
        this.tags = bundle;
        this._tagsMap = Companion.bundleToMap(bundle);
        this.submissionId = str4;
    }
}
