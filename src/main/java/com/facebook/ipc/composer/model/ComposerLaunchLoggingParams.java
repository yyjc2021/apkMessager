package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC52241Phl;
import p000X.EnumC56748SUh;
import p000X.TN3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerLaunchLoggingParams implements Parcelable {
    public static volatile EnumC56748SUh A04;
    public static volatile EnumC52241Phl A05;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(70);
    public EnumC56748SUh A00;
    public EnumC52241Phl A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x004d, B:20:0x0055, B:24:0x0065, B:12:0x0025, B:14:0x002d, B:15:0x0039, B:17:0x0041, B:21:0x005c), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            TN3 tn3 = new TN3();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 230691088) {
                            if (iA03 != 990836987) {
                                if (iA03 == 1492699591 && strA1q.equals("entry_point_name")) {
                                    tn3.A02(AbstractC39481nm.A04(abstractC78133k5));
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("entry_picker")) {
                                tn3.A00((EnumC56748SUh) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56748SUh.class));
                            }
                        } else if (strA1q.equals("source_screen")) {
                            tn3.A01((EnumC52241Phl) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52241Phl.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerLaunchLoggingParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerLaunchLoggingParams(tn3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerLaunchLoggingParams composerLaunchLoggingParams = (ComposerLaunchLoggingParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerLaunchLoggingParams.A00(), "entry_picker");
            AbstractC39481nm.A0E(c4mk, "entry_point_name", composerLaunchLoggingParams.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerLaunchLoggingParams.A01(), "source_screen");
            c4mk.A0j();
        }
    }

    public ComposerLaunchLoggingParams(TN3 tn3) {
        this.A00 = tn3.A00;
        String str = tn3.A02;
        C2N6.A07(str, "entryPointName");
        this.A02 = str;
        this.A01 = tn3.A01;
        this.A03 = Collections.unmodifiableSet(tn3.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC56748SUh A00() {
        if (this.A03.contains("entryPicker")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC56748SUh.A08;
                }
            }
        }
        return A04;
    }

    public EnumC52241Phl A01() {
        if (this.A03.contains("sourceScreen")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = EnumC52241Phl.A1D;
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerLaunchLoggingParams) {
                ComposerLaunchLoggingParams composerLaunchLoggingParams = (ComposerLaunchLoggingParams) obj;
                if (A00() != composerLaunchLoggingParams.A00() || !C24750yX.areEqual(this.A02, composerLaunchLoggingParams.A02) || A01() != composerLaunchLoggingParams.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, AbstractC165647oU.A08(A00()) + 31);
        EnumC52241Phl enumC52241PhlA01 = A01();
        return (iA04 * 31) + (enumC52241PhlA01 != null ? enumC52241PhlA01.ordinal() : -1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A02);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public ComposerLaunchLoggingParams(EnumC52241Phl enumC52241Phl, Set set) {
        String strA00 = AbstractC22351AkC.A00(571);
        this.A00 = null;
        this.A02 = strA00;
        this.A01 = enumC52241Phl;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
