package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Iterator;
import p000X.AbstractC133786Qd;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.C0FA;
import p000X.C18960nH;
import p000X.C2L6;
import p000X.C47P;
import p000X.EDQ;
import p000X.MDq;
import p000X.OG9;

/* loaded from: classes7.dex */
public class ProfileRange implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(28);

    /* renamed from: id */
    @JsonProperty("i")
    public final String f3531id;

    @JsonProperty(OG9.__redex_internal_original_name)
    public final int length;

    @JsonProperty(MDq.__redex_internal_original_name)
    public final int offset;

    @JsonProperty("t")
    public final String type;

    public ProfileRange(Parcel parcel) {
        String string = parcel.readString();
        Preconditions.checkNotNull(string);
        this.f3531id = string;
        this.offset = parcel.readInt();
        this.length = parcel.readInt();
        String string2 = parcel.readString();
        Preconditions.checkNotNull(string2);
        this.type = string2;
    }

    public static ProfileRange A00(AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("i");
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G(MDq.__redex_internal_original_name);
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G(OG9.__redex_internal_original_name);
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kx.A0G("t");
        String strA0J = C0FA.A0J(abstractC38141kxA0G, null);
        int iA02 = C0FA.A02(abstractC38141kxA0G2, 0);
        int iA022 = C0FA.A02(abstractC38141kxA0G3, 0);
        String strA0J2 = C0FA.A0J(abstractC38141kxA0G4, null);
        if (abstractC38141kxA0G2 == null || abstractC38141kxA0G3 == null || strA0J == null || strA0J2 == null || !abstractC38141kxA0G2.A0T() || !abstractC38141kxA0G3.A0T() || iA02 < 0 || iA022 < 0 || ((iA02 + iA022) >>> 32) != 0) {
            return null;
        }
        return new ProfileRange(strA0J, iA02, iA022, strA0J2);
    }

    public static ImmutableList A01(C47P c47p, String str) {
        ImmutableList.Builder builder = ImmutableList.builder();
        try {
            AbstractC38141kx abstractC38141kxA0F = c47p.A0F(str);
            if (abstractC38141kxA0F != null) {
                Iterator it = abstractC38141kxA0F.iterator();
                while (it.hasNext()) {
                    ProfileRange profileRangeA00 = A00((AbstractC38141kx) it.next());
                    if (profileRangeA00 != null) {
                        builder.add((Object) profileRangeA00);
                    }
                }
            }
        } catch (IOException e) {
            C18960nH.A0H("ProfileRange", "Error while parsing ProfileRanges", e);
        }
        return builder.build();
    }

    public C2L6 A02() {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0n(MDq.__redex_internal_original_name, this.offset);
        c2l6A0v.A0n(OG9.__redex_internal_original_name, this.length);
        c2l6A0v.A0r("i", this.f3531id);
        c2l6A0v.A0r("t", this.type);
        return c2l6A0v;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3531id);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.length);
        parcel.writeString(this.type);
    }

    public ProfileRange(Integer num, String str, int i, int i2) {
        this.f3531id = str;
        this.offset = i;
        this.length = i2;
        this.type = AbstractC133786Qd.A00(num);
    }

    @JsonCreator
    public ProfileRange(@JsonProperty("i") String str, @JsonProperty(MDq.__redex_internal_original_name) int i, @JsonProperty(OG9.__redex_internal_original_name) int i2, @JsonProperty("t") String str2) {
        this.f3531id = str;
        this.offset = i;
        this.length = i2;
        this.type = str2;
    }
}
