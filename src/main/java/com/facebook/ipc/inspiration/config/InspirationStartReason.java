package com.facebook.ipc.inspiration.config;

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
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51155Ol7;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52241Phl;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC55649RmC;
import p000X.Pj7;
import p000X.QR2;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationStartReason implements Parcelable, InterfaceC55649RmC {
    public static volatile Pj7 A06;
    public static volatile EnumC52241Phl A07;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(69);
    public Pj7 A00;
    public EnumC52241Phl A01;
    public String A02;

    @Deprecated
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0038, B:16:0x0040, B:17:0x0048, B:19:0x0050, B:20:0x005c, B:22:0x0064, B:23:0x006b, B:25:0x0073, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QR2 qr2 = new QR2();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -511952390:
                                if (!strA0q.equals("reason_name_enum")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qr2.A00((Pj7) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj7.class));
                                    break;
                                }
                            case 28502035:
                                if (strA0q.equals("reels_composer_landing_action_name")) {
                                    qr2.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 937257894:
                                if (strA0q.equals("reason_name")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    qr2.A03 = strA04;
                                    C2N6.A07(strA04, "reasonName");
                                    break;
                                }
                                break;
                            case 1311887110:
                                if (strA0q.equals("composer_entry_point_name")) {
                                    qr2.A02(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 1868311601:
                                if (strA0q.equals("composer_source_screen")) {
                                    qr2.A01((EnumC52241Phl) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52241Phl.class));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationStartReason.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationStartReason(qr2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationStartReason inspirationStartReason = (InspirationStartReason) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "composer_entry_point_name", inspirationStartReason.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStartReason.A01(), "composer_source_screen");
            AbstractC39481nm.A0E(c4mk, "reason_name", inspirationStartReason.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStartReason.A00(), "reason_name_enum");
            AbstractC39481nm.A0E(c4mk, "reels_composer_landing_action_name", inspirationStartReason.A04);
            c4mk.A0j();
        }
    }

    public InspirationStartReason(QR2 qr2) {
        InterfaceC09250Jq interfaceC09250JqA01;
        String str = qr2.A02;
        C2N6.A07(str, "composerEntryPointName");
        this.A02 = str;
        this.A01 = qr2.A01;
        String str2 = qr2.A03;
        C2N6.A07(str2, "reasonName");
        this.A03 = str2;
        this.A00 = qr2.A00;
        this.A04 = qr2.A04;
        this.A05 = Collections.unmodifiableSet(qr2.A05);
        if (A01() == EnumC52241Phl.A1D) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A03(), 72343415521552313L) && (interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("invalid_composer_source_screen", "ComposerSourceScreen")) != null) {
                interfaceC09250JqA01.A8c("inspiration_reason_name", this.A03);
                interfaceC09250JqA01.A8c("inspiration_reason_name_enum", A00().name());
                interfaceC09250JqA01.A8c("composer_entry_point_name", this.A02);
                interfaceC09250JqA01.report();
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pj7 A00() {
        if (this.A05.contains("reasonNameEnum")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = Pj7.A0W;
                }
            }
        }
        return A06;
    }

    public EnumC52241Phl A01() {
        if (this.A05.contains("composerSourceScreen")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = EnumC52241Phl.A1D;
                }
            }
        }
        return A07;
    }

    @Override // p000X.InterfaceC55649RmC
    @Deprecated
    public String B8w() {
        return this.A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationStartReason) {
                InspirationStartReason inspirationStartReason = (InspirationStartReason) obj;
                if (!C24750yX.areEqual(this.A02, inspirationStartReason.A02) || A01() != inspirationStartReason.A01() || !C24750yX.areEqual(this.A03, inspirationStartReason.A03) || A00() != inspirationStartReason.A00() || !C24750yX.areEqual(this.A04, inspirationStartReason.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(this.A03, (C2N6.A03(this.A02) * 31) + AbstractC165647oU.A08(A01())) * 31) + ECJ.A01(A00()));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationStartReason{composerEntryPointName=");
        sbA0k.append(this.A02);
        sbA0k.append(", composerSourceScreen=");
        sbA0k.append(A01());
        sbA0k.append(", reasonName=");
        sbA0k.append(this.A03);
        sbA0k.append(", reasonNameEnum=");
        sbA0k.append(A00());
        sbA0k.append(", reelsComposerLandingActionName=");
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A03);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
