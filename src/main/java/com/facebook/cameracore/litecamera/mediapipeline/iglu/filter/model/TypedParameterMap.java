package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC16250gj;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36441HSw;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class TypedParameterMap implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L85(85);
    public ConcurrentHashMap A00;
    public ConcurrentHashMap A01;
    public ConcurrentHashMap A02;
    public ConcurrentHashMap A03;
    public ConcurrentHashMap A04;
    public ConcurrentHashMap A05;
    public ConcurrentHashMap A06;
    public ConcurrentHashMap A07;
    public ConcurrentHashMap A08;
    public ConcurrentHashMap A09;

    public TypedParameterMap() {
        ConcurrentHashMap concurrentHashMapA15 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA152 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA153 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA154 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA155 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA156 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA157 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA158 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA159 = AbstractC50863Ofy.A15();
        ConcurrentHashMap concurrentHashMapA1510 = AbstractC50863Ofy.A15();
        this.A04 = concurrentHashMapA15;
        this.A03 = concurrentHashMapA152;
        this.A06 = concurrentHashMapA153;
        this.A00 = concurrentHashMapA154;
        this.A08 = concurrentHashMapA155;
        this.A09 = concurrentHashMapA156;
        this.A01 = concurrentHashMapA157;
        this.A05 = concurrentHashMapA158;
        this.A02 = concurrentHashMapA159;
        this.A07 = concurrentHashMapA1510;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static Iterator A00(Parcel parcel, AbstractMap abstractMap) {
        parcel.writeInt(abstractMap.size());
        return abstractMap.entrySet().iterator();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypedParameterMap) {
            TypedParameterMap typedParameterMap = (TypedParameterMap) obj;
            if (C24750yX.areEqual(this.A04, typedParameterMap.A04)) {
                ConcurrentHashMap concurrentHashMap = this.A03;
                ConcurrentHashMap concurrentHashMap2 = typedParameterMap.A03;
                if (concurrentHashMap.size() == concurrentHashMap2.size()) {
                    Iterator itA10 = AnonymousClass001.A10(concurrentHashMap);
                    while (true) {
                        if (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            if (!Arrays.equals((float[]) entryA13.getValue(), (float[]) concurrentHashMap2.get(entryA13.getKey()))) {
                                break;
                            }
                        } else if (C24750yX.areEqual(this.A06, typedParameterMap.A06) && C24750yX.areEqual(this.A00, typedParameterMap.A00) && C24750yX.areEqual(this.A08, typedParameterMap.A08) && C24750yX.areEqual(this.A09, typedParameterMap.A09) && C24750yX.areEqual(this.A01, typedParameterMap.A01) && C24750yX.areEqual(this.A05, typedParameterMap.A05) && C24750yX.areEqual(this.A02, typedParameterMap.A02)) {
                            ConcurrentHashMap concurrentHashMap3 = this.A07;
                            ConcurrentHashMap concurrentHashMap4 = typedParameterMap.A07;
                            if (concurrentHashMap3.size() == concurrentHashMap4.size()) {
                                Iterator itA102 = AnonymousClass001.A10(concurrentHashMap3);
                                while (itA102.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                    List listA14 = AbstractC50863Ofy.A14(entryA132.getKey(), concurrentHashMap4);
                                    if (listA14 != null) {
                                        int i = 0;
                                        for (Object obj2 : (Iterable) entryA132.getValue()) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                AbstractC16250gj.A1L();
                                                throw C0RU.createAndThrow();
                                            }
                                            float[] fArr = (float[]) obj2;
                                            float[] fArr2 = (float[]) listA14.get(i);
                                            if (fArr2 != null && Arrays.equals(fArr, fArr2)) {
                                                i = i2;
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.A04.hashCode();
        Iterator itA10 = AnonymousClass001.A10(this.A03);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            iHashCode = AnonymousClass001.A04(AnonymousClass001.A0j(entryA13), iHashCode * 31) + Arrays.hashCode((float[]) entryA13.getValue());
        }
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A06, iHashCode * 31)))))));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA00 = A00(parcel, this.A04);
        while (itA00.hasNext()) {
            parcel.writeFloat(C18N.A00(AbstractC36441HSw.A0D(parcel, itA00)));
        }
        Iterator itA002 = A00(parcel, this.A03);
        while (itA002.hasNext()) {
            parcel.writeFloatArray((float[]) AbstractC36441HSw.A0D(parcel, itA002));
        }
        Iterator itA003 = A00(parcel, this.A06);
        while (itA003.hasNext()) {
            AbstractC44814L6t.A16(parcel, (Number) AbstractC36441HSw.A0D(parcel, itA003));
        }
        Iterator itA004 = A00(parcel, this.A00);
        while (itA004.hasNext()) {
            parcel.writeInt(AnonymousClass001.A1U(AbstractC36441HSw.A0D(parcel, itA004)) ? 1 : 0);
        }
        Iterator itA005 = A00(parcel, this.A08);
        while (itA005.hasNext()) {
            parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA005));
        }
        Iterator itA006 = A00(parcel, this.A09);
        while (itA006.hasNext()) {
            parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA006));
        }
        Iterator itA007 = A00(parcel, this.A01);
        while (itA007.hasNext()) {
            parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA007));
        }
        Iterator itA008 = A00(parcel, this.A05);
        while (itA008.hasNext()) {
            parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA008));
        }
        Iterator itA009 = A00(parcel, this.A02);
        while (itA009.hasNext()) {
            parcel.writeParcelable((Parcelable) AbstractC36441HSw.A0D(parcel, itA009), i);
        }
        Iterator itA0010 = A00(parcel, this.A07);
        while (itA0010.hasNext()) {
            Iterator itA12 = AbstractC22359AkK.A12(parcel, (List) AbstractC36441HSw.A0D(parcel, itA0010));
            while (itA12.hasNext()) {
                parcel.writeFloatArray((float[]) itA12.next());
            }
        }
    }
}
