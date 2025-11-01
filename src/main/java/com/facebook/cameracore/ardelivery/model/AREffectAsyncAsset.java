package com.facebook.cameracore.ardelivery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0CO;
import p000X.C18N;
import p000X.L85;

/* loaded from: classes9.dex */
public class AREffectAsyncAsset implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(79);
    public final String mCacheKey;
    public final ARRequestAsset.CompressionMethod mCompressionMethod;
    public final String mId;
    public final boolean mIsLoggingDisabled;
    public final List mStringIdentifiers;
    public final String mUri;

    public AREffectAsyncAsset(Parcel parcel) {
        String string = parcel.readString();
        C0CO.A02(string);
        this.mId = string;
        String string2 = parcel.readString();
        C0CO.A02(string2);
        this.mCacheKey = string2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.mStringIdentifiers = arrayListA0t;
        parcel.readStringList(arrayListA0t);
        String string3 = parcel.readString();
        C0CO.A02(string3);
        this.mUri = string3;
        Serializable serializable = parcel.readSerializable();
        C0CO.A02(serializable);
        this.mCompressionMethod = (ARRequestAsset.CompressionMethod) serializable;
        this.mIsLoggingDisabled = AbstractC93754aD.A1V(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof AREffectAsyncAsset) {
                    AREffectAsyncAsset aREffectAsyncAsset = (AREffectAsyncAsset) obj;
                    if (!this.mId.equals(aREffectAsyncAsset.mId) || !this.mCacheKey.equals(aREffectAsyncAsset.mCacheKey) || !this.mStringIdentifiers.equals(aREffectAsyncAsset.mStringIdentifiers) || !this.mUri.equals(aREffectAsyncAsset.mUri) || this.mCompressionMethod != aREffectAsyncAsset.mCompressionMethod || this.mIsLoggingDisabled != aREffectAsyncAsset.mIsLoggingDisabled) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public String getCacheKey() {
        return this.mCacheKey;
    }

    public ARRequestAsset.CompressionMethod getCompressionMethod() {
        return this.mCompressionMethod;
    }

    public int getCompressionMethodForNative() {
        return ARRequestAsset.CompressionMethod.toXplatCompressionType(this.mCompressionMethod).mCppValue;
    }

    public String[] getFileNamesForNative() {
        return C18N.A1b(this.mStringIdentifiers, 0);
    }

    public String getId() {
        return this.mId;
    }

    public ImmutableList getStringIdentifiers() {
        return ImmutableList.copyOf((Collection) this.mStringIdentifiers);
    }

    public String getUri() {
        return this.mUri;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.mCompressionMethod, AnonymousClass001.A04(this.mUri, (AnonymousClass001.A04(this.mCacheKey, AbstractC93734aB.A03(this.mId)) + this.mStringIdentifiers.hashCode()) * 31)) + (this.mIsLoggingDisabled ? 1 : 0);
    }

    public boolean isLoggingDisabled() {
        return this.mIsLoggingDisabled;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mCacheKey);
        parcel.writeStringList(this.mStringIdentifiers);
        parcel.writeString(this.mUri);
        parcel.writeSerializable(this.mCompressionMethod);
        parcel.writeByte(this.mIsLoggingDisabled ? (byte) 1 : (byte) 0);
    }

    public AREffectAsyncAsset(String str, String str2, List list, String str3, ARRequestAsset.CompressionMethod compressionMethod, boolean z) {
        C0CO.A03(str, "async asset id cannot be null");
        this.mId = str;
        C0CO.A03(str2, "async asset cache key cannot be null");
        this.mCacheKey = str2;
        this.mStringIdentifiers = list;
        this.mUri = str3;
        this.mCompressionMethod = compressionMethod;
        this.mIsLoggingDisabled = z;
    }
}
