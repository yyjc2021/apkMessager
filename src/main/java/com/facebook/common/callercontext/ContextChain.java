package com.facebook.common.callercontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC57752iI;
import p000X.C186178pZ;
import p000X.C18O;

/* loaded from: classes4.dex */
public final class ContextChain implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(0);
    public String A00;
    public Map A01;
    public String A02;
    public final ContextChain A03;
    public final String A04;
    public final String A05;

    public ContextChain(Parcel parcel) {
        this.A05 = parcel.readString();
        this.A04 = parcel.readString();
        this.A00 = parcel.readString();
        this.A03 = (ContextChain) C18O.A07(parcel, ContextChain.class);
    }

    public ContextChain A00() {
        ContextChain contextChain = this.A03;
        return contextChain == null ? this : contextChain.A00();
    }

    public void A01(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        Map concurrentHashMap = this.A01;
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            this.A01 = concurrentHashMap;
        }
        concurrentHashMap.put(str, obj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ContextChain contextChain = (ContextChain) obj;
                if (!AbstractC57752iI.A00(this.A00, contextChain.A00) || !AbstractC57752iI.A00(this.A03, contextChain.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A00});
    }

    public String toString() {
        String str = this.A02;
        if (str == null) {
            str = this.A00;
            this.A02 = str;
            ContextChain contextChain = this.A03;
            if (contextChain != null) {
                String strA0b = AbstractC10760Rg.A0b(contextChain.toString(), this.A02, '/');
                this.A02 = strA0b;
                return strA0b;
            }
        }
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A00);
        parcel.writeParcelable(this.A03, i);
    }

    public ContextChain(ContextChain contextChain, String str, Map map) {
        this.A05 = "serialized_tag";
        this.A04 = "serialized_name";
        this.A00 = str;
        this.A03 = contextChain;
        Map map2 = contextChain.A01;
        if (map2 != null) {
            this.A01 = new ConcurrentHashMap(map2);
        }
        if (map != null) {
            Map concurrentHashMap = this.A01;
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                this.A01 = concurrentHashMap;
            }
            concurrentHashMap.putAll(map);
        }
    }

    public ContextChain(ContextChain contextChain, String str, String str2) {
        Map map;
        this.A05 = str;
        this.A04 = str2;
        this.A00 = AbstractC10760Rg.A0k(str, ":", str2);
        this.A03 = contextChain;
        if (contextChain != null && (map = contextChain.A01) != null) {
            this.A01 = new ConcurrentHashMap(map);
        }
    }
}
