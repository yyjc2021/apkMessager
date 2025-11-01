package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C45598Lgf;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.InterfaceC56054Rv2;
import p000X.Ph6;
import p000X.PhJ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerTargetData implements Parcelable, InterfaceC56054Rv2 {
    public static volatile Ph6 A0B;
    public static volatile PhJ A0C;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(8);
    public long A00;
    public Ph6 A01;
    public C45598Lgf A02;
    public PhJ A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:3:0x0010, B:5:0x001a, B:6:0x0024, B:7:0x0027, B:11:0x0034, B:13:0x0040, B:14:0x004b, B:16:0x0054, B:17:0x0064, B:19:0x006d, B:20:0x0072, B:22:0x007b, B:23:0x0080, B:25:0x0089, B:26:0x008e, B:28:0x0097, B:29:0x009c, B:31:0x00a5, B:32:0x00b1, B:34:0x00ba, B:35:0x00c4, B:37:0x00cd, B:38:0x00d3, B:40:0x00dc, B:8:0x002a), top: B:46:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            long jA16 = 0;
            boolean zA1S3 = false;
            Ph6 ph6 = null;
            C45598Lgf c45598Lgf = null;
            String strA04 = null;
            PhJ phJ = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2084760455:
                                if (!strA0q.equals(AbstractC44809L6o.A00(11))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "targetName");
                                    break;
                                }
                            case -2084558552:
                                if (strA0q.equals("target_type")) {
                                    phJ = (PhJ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhJ.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(phJ, "targetType", hashSetA0x);
                                    break;
                                }
                                break;
                            case -1698740637:
                                if (strA0q.equals("target_eligible_for_stories")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -890859367:
                                if (strA0q.equals("target_is_ai_profile")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -815576439:
                                if (strA0q.equals("target_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -709730522:
                                if (strA0q.equals("target_allow_page_voice")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -636629514:
                                if (strA0q.equals("target_profile_pic_url")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "targetProfilePicUrl");
                                    break;
                                }
                                break;
                            case 386996954:
                                if (strA0q.equals("target_privacy")) {
                                    c45598Lgf = (C45598Lgf) AbstractC39481nm.A03(abstractC78133k5, c4mv, C45598Lgf.class);
                                    break;
                                }
                                break;
                            case 496110556:
                                if (strA0q.equals("target_short_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1886011075:
                                if (strA0q.equals("target_post_status")) {
                                    ph6 = (Ph6) AbstractC39481nm.A03(abstractC78133k5, c4mv, Ph6.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(ph6, "targetPostStatus", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerTargetData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerTargetData(ph6, c45598Lgf, phJ, strA042, strA043, strA04, hashSetA0x, jA16, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerTargetData composerTargetData = (ComposerTargetData) obj;
            c4mk.A0m();
            boolean z = composerTargetData.A08;
            c4mk.A16("target_allow_page_voice");
            c4mk.A1D(z);
            boolean z2 = composerTargetData.A09;
            c4mk.A16("target_eligible_for_stories");
            c4mk.A1D(z2);
            long j = composerTargetData.A00;
            c4mk.A16("target_id");
            c4mk.A0u(j);
            boolean z3 = composerTargetData.A0A;
            c4mk.A16("target_is_ai_profile");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, AbstractC44809L6o.A00(11), composerTargetData.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerTargetData.A00(), "target_post_status");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerTargetData.A02, "target_privacy");
            AbstractC39481nm.A0E(c4mk, "target_profile_pic_url", composerTargetData.A05);
            AbstractC39481nm.A0E(c4mk, "target_short_name", composerTargetData.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerTargetData.A01(), "target_type");
            c4mk.A0j();
        }
    }

    public ComposerTargetData(Ph6 ph6, C45598Lgf c45598Lgf, PhJ phJ, String str, String str2, String str3, Set set, long j, boolean z, boolean z2, boolean z3) {
        this.A08 = z;
        this.A09 = z2;
        this.A00 = j;
        this.A0A = z3;
        C2N6.A07(str, "targetName");
        this.A04 = str;
        this.A01 = ph6;
        this.A02 = c45598Lgf;
        C2N6.A07(str2, "targetProfilePicUrl");
        this.A05 = str2;
        this.A06 = str3;
        this.A03 = phJ;
        this.A07 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Ph6 A00() {
        if (this.A07.contains("targetPostStatus")) {
            return this.A01;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = Ph6.CAN_POST_WITHOUT_APPROVAL;
                }
            }
        }
        return A0B;
    }

    public PhJ A01() {
        if (this.A07.contains("targetType")) {
            return this.A03;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = PhJ.A0K;
                }
            }
        }
        return A0C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerTargetData) {
                ComposerTargetData composerTargetData = (ComposerTargetData) obj;
                if (this.A08 != composerTargetData.A08 || this.A09 != composerTargetData.A09 || this.A00 != composerTargetData.A00 || this.A0A != composerTargetData.A0A || !C24750yX.areEqual(this.A04, composerTargetData.A04) || A00() != composerTargetData.A00() || !C24750yX.areEqual(this.A02, composerTargetData.A02) || !C24750yX.areEqual(this.A05, composerTargetData.A05) || !C24750yX.areEqual(this.A06, composerTargetData.A06) || A01() != composerTargetData.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A02, (C2N6.A04(this.A04, C2N6.A02(C2N6.A01(C2N6.A02(C2N6.A05(this.A08), this.A09), this.A00), this.A0A)) * 31) + AbstractC165647oU.A08(A00()))));
        return (iA04 * 31) + ECJ.A01(A01());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A04);
        C18P.A0x(parcel, this.A01);
        AbstractC44815L6u.A0x(parcel, this.A02);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A0x(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
