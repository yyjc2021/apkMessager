package com.facebook.cameracore.ardelivery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22359AkK;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44814L6t;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RG;
import p000X.C18O;
import p000X.C9ZA;
import p000X.L85;
import p000X.LBB;
import p000X.MH7;
import p000X.MHO;

/* loaded from: classes9.dex */
public final class ARRequestAsset implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(80);
    public final long A00;
    public final long A01;
    public final LBB A02;
    public final SparkVisionCapability A03;
    public final ImmutableList A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final List A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final String A0D;

    public enum CompressionMethod {
        NONE("NONE"),
        ZIP("ZIP"),
        TAR_BROTLI("TAR_BROTLI");

        public String mMethod;

        CompressionMethod(String str) {
            this.mMethod = str;
        }

        public static CompressionMethod fromCompressionType(MH7 mh7) {
            int iOrdinal = mh7.ordinal();
            if (iOrdinal == 0) {
                return NONE;
            }
            if (iOrdinal == 1) {
                return ZIP;
            }
            if (iOrdinal == 2) {
                return TAR_BROTLI;
            }
            throw AbstractC10760Rg.A04("unsupported compression method for CompressionType : ", mh7.name());
        }

        public static CompressionMethod fromCompressionTypeCppValue(int i) {
            for (MH7 mh7 : MH7.values()) {
                if (mh7.mCppValue == i) {
                    return fromCompressionType(mh7);
                }
            }
            throw AbstractC10760Rg.A03("Unsupported compression type : ", i);
        }

        public static CompressionMethod fromJson(String str) {
            return valueOf(str.toUpperCase(Locale.US));
        }

        public static CompressionMethod fromString(String str) {
            return valueOf(str.toUpperCase(Locale.US));
        }

        public static String toJson(CompressionMethod compressionMethod) {
            return compressionMethod.getCompressionMethod();
        }

        public static MH7 toXplatCompressionType(CompressionMethod compressionMethod) {
            int iOrdinal = compressionMethod.ordinal();
            if (iOrdinal == 0) {
                return MH7.None;
            }
            if (iOrdinal == 1) {
                return MH7.Zip;
            }
            if (iOrdinal == 2) {
                return MH7.TarBrotli;
            }
            throw AnonymousClass002.A05(compressionMethod, "Unsupported compression method : ", AnonymousClass001.A0k());
        }

        public String getCompressionMethod() {
            return this.mMethod;
        }
    }

    public ARRequestAsset(Parcel parcel) {
        try {
            this.A02 = new LBB(ByteBuffer.wrap(parcel.createByteArray()));
            this.A07 = parcel.readString();
            this.A09 = parcel.readString();
            this.A0D = parcel.readString();
            this.A0B = AnonymousClass001.A1N(parcel.readByte());
            this.A06 = parcel.readString();
            this.A00 = parcel.readLong();
            this.A01 = parcel.readLong();
            this.A0A = parcel.createTypedArrayList(ARCapabilityMinVersionModeling.CREATOR);
            this.A08 = parcel.readString();
            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(AREffectAsyncAsset.CREATOR);
            this.A04 = arrayListCreateTypedArrayList == null ? null : ImmutableList.copyOf((Collection) arrayListCreateTypedArrayList);
            this.A0C = parcel.readByte() != 0;
            this.A03 = (SparkVisionCapability) C18O.A07(parcel, SparkVisionCapability.class);
            this.A05 = AbstractC22359AkK.A0u(parcel, 2);
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static ARRequestAsset A00(CompressionMethod compressionMethod, SparkVisionCapability sparkVisionCapability, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        String str10 = str;
        if (str4 != null) {
            str10 = str4;
        }
        String str11 = str10;
        if (str5 != null) {
            str11 = str5;
        }
        return new ARRequestAsset(ARAssetType.EFFECT, compressionMethod, z2 ? EffectAssetType.PINNED_EFFECT : EffectAssetType.NORMAL_EFFECT, null, null, sparkVisionCapability, null, C0RG.A00, str10, str11, str, str2, str3, str6, str7, str8, str9, list, list2, -1, j, j2, z, z3, z4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        SparkVisionCapability sparkVisionCapability;
        if (this != obj) {
            if (obj instanceof ARRequestAsset) {
                ARRequestAsset aRRequestAsset = (ARRequestAsset) obj;
                SparkVisionCapability sparkVisionCapability2 = this.A03;
                boolean zEquals = (sparkVisionCapability2 == null && aRRequestAsset.A03 == null) ? true : (sparkVisionCapability2 == null || (sparkVisionCapability = aRRequestAsset.A03) == null) ? false : sparkVisionCapability2.equals(sparkVisionCapability);
                if (this.A02.A09.equals(aRRequestAsset.A02.A09) && AbstractC29281Ij.A0B(this.A07, aRRequestAsset.A07) && AbstractC29281Ij.A0B(this.A09, aRRequestAsset.A09) && AbstractC29281Ij.A0B(this.A0D, aRRequestAsset.A0D) && this.A0B == aRRequestAsset.A0B && AbstractC29281Ij.A0B(this.A06, aRRequestAsset.A06) && this.A05 == aRRequestAsset.A05 && this.A00 == aRRequestAsset.A00) {
                    List list = this.A0A;
                    List list2 = aRRequestAsset.A0A;
                    if (list != null ? list.equals(list2) : list2 == null) {
                        if (AbstractC29281Ij.A0B(this.A08, aRRequestAsset.A08)) {
                            ImmutableList immutableList = this.A04;
                            ImmutableList immutableList2 = aRRequestAsset.A04;
                            if (immutableList != null ? immutableList.equals(immutableList2) : immutableList2 == null) {
                                if (this.A0C != aRRequestAsset.A0C || !zEquals) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A02.A09.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("id: ");
        LBB lbb = this.A02;
        sbA0k.append(lbb.A09);
        sbA0k.append(AbstractC76793hO.A00(48));
        sbA0k.append(lbb.A0B);
        sbA0k.append(", instance id: ");
        sbA0k.append(lbb.A0A);
        sbA0k.append(", cache key: ");
        sbA0k.append(lbb.A08);
        sbA0k.append(", asset type: ");
        ARAssetType aRAssetType = lbb.A02;
        sbA0k.append(aRAssetType);
        sbA0k.append(", sub asset type: ");
        sbA0k.append(lbb.A02());
        sbA0k.append(", compression method: ");
        sbA0k.append(lbb.A03);
        sbA0k.append(", uri: ");
        sbA0k.append(this.A09);
        sbA0k.append(", file size bytes: ");
        sbA0k.append(this.A00);
        sbA0k.append(", hash value: ");
        sbA0k.append(this.A06);
        sbA0k.append(", hash type: ");
        Integer num = this.A05;
        sbA0k.append(num == null ? StrictModeDI.empty : 1 - num.intValue() != 0 ? "MD5" : "SHA256");
        sbA0k.append(", is logging disabled: ");
        sbA0k.append(this.A0B);
        sbA0k.append(", is asset encrypted: ");
        sbA0k.append(lbb.A06.booleanValue());
        sbA0k.append(", uses flm capability: ");
        sbA0k.append(this.A0C);
        if (aRAssetType == ARAssetType.EFFECT) {
            sbA0k.append(", model capability minVersion: ");
            sbA0k.append(this.A0A);
        }
        return sbA0k.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        LBB lbb = this.A02;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4096);
        byteBufferAllocate.putLong(7310021016723351138L);
        LBB.A01(byteBufferAllocate, lbb.A09);
        LBB.A01(byteBufferAllocate, lbb.A0A);
        LBB.A01(byteBufferAllocate, lbb.A0B);
        LBB.A01(byteBufferAllocate, lbb.A02.name());
        LBB.A01(byteBufferAllocate, lbb.A02());
        LBB.A01(byteBufferAllocate, lbb.A0C);
        LBB.A01(byteBufferAllocate, lbb.A03.name());
        byteBufferAllocate.putInt(lbb.A01);
        LBB.A01(byteBufferAllocate, lbb.A08);
        LBB.A01(byteBufferAllocate, lbb.A07.toString());
        LBB.A01(byteBufferAllocate, AbstractC44814L6t.A0r(lbb.A05));
        LBB.A01(byteBufferAllocate, lbb.A06.toString());
        LBB.A01(byteBufferAllocate, lbb.A0D);
        parcel.writeByteArray(Arrays.copyOf(byteBufferAllocate.array(), byteBufferAllocate.position()));
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0D);
        parcel.writeByte(this.A0B ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeTypedList(this.A0A);
        parcel.writeString(this.A08);
        parcel.writeTypedList(this.A04);
        parcel.writeByte(this.A0C ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.A03, 0);
        Integer num = this.A05;
        parcel.writeInt(num != null ? num.intValue() : 0);
    }

    public ARRequestAsset(ARAssetType aRAssetType, CompressionMethod compressionMethod, EffectAssetType effectAssetType, MHO mho, C9ZA c9za, SparkVisionCapability sparkVisionCapability, VersionedCapability versionedCapability, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2, int i, long j, long j2, boolean z, boolean z2, boolean z3) {
        if (compressionMethod != null) {
            this.A02 = new LBB(aRAssetType, compressionMethod, effectAssetType, mho, c9za, versionedCapability, Boolean.valueOf(z), Boolean.valueOf(z2), str, str2, str3, str7, str8, aRAssetType == ARAssetType.SPARKVISION ? str : null, i);
            this.A09 = str5;
            this.A07 = str4;
            this.A06 = str6;
            this.A0B = z;
            this.A0D = str;
            this.A00 = j;
            this.A01 = j2;
            this.A0A = list;
            this.A08 = str9;
            this.A04 = list2 != null ? ImmutableList.copyOf((Collection) list2) : null;
            this.A03 = sparkVisionCapability;
            this.A0C = z3;
            this.A05 = num;
            return;
        }
        throw AbstractC10760Rg.A04("Compression method must not be null: id=", str);
    }
}
