package com.facebook.crossposting.contentcompatibility.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECE;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC52223Pgm;
import p000X.EnumC56808SWq;
import p000X.PgE;
import p000X.PhS;
import p000X.QZ2;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CrossPostingMetadata implements Parcelable {
    public static volatile PhS A0H;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(66);
    public EnumC56808SWq A00;
    public EnumC52223Pgm A01;
    public PgE A02;
    public PhS A03;
    public ImmutableList A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0018 A[Catch: Exception -> 0x0141, TryCatch #0 {Exception -> 0x0141, blocks: (B:71:0x0005, B:73:0x000d, B:74:0x0015, B:75:0x0018, B:79:0x0025, B:81:0x002d, B:82:0x0039, B:84:0x0045, B:85:0x0050, B:87:0x0058, B:88:0x005f, B:90:0x0067, B:91:0x006e, B:93:0x0076, B:94:0x007d, B:96:0x0085, B:97:0x008c, B:99:0x0094, B:100:0x00a0, B:102:0x00a8, B:103:0x00b4, B:105:0x00bd, B:106:0x00c5, B:108:0x00cd, B:109:0x00da, B:111:0x00e2, B:112:0x00ea, B:114:0x00f2, B:115:0x00fa, B:117:0x0103, B:118:0x010b, B:120:0x0113, B:121:0x011b, B:123:0x0123, B:124:0x012b, B:126:0x0133, B:76:0x001b), top: B:132:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QZ2 qz2 = new QZ2();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1821320416:
                                if (!strA0q.equals("count_of_linked_destination")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    Integer numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    qz2.A05 = numA0l;
                                    C2N6.A07(numA0l, "countOfLinkedDestination");
                                    break;
                                }
                            case -1762249104:
                                if (strA0q.equals(ECE.A00(62))) {
                                    qz2.A00 = (EnumC56808SWq) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56808SWq.class);
                                    break;
                                }
                                break;
                            case -1694116284:
                                if (strA0q.equals("has_turned_on_cross_posting_setting_from_post_share_upsell")) {
                                    qz2.A0B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1560560821:
                                if (strA0q.equals("server_validation_bypass_list")) {
                                    qz2.A04 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1362364790:
                                if (strA0q.equals("is_for_creation")) {
                                    qz2.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1294681212:
                                if (strA0q.equals("show_snackbar_after_share")) {
                                    qz2.A0G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1260803485:
                                if (strA0q.equals("account_privacy_type")) {
                                    qz2.A01 = (EnumC52223Pgm) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52223Pgm.class);
                                    break;
                                }
                                break;
                            case -894381961:
                                if (strA0q.equals("remix_setting_status")) {
                                    qz2.A02 = (PgE) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgE.class);
                                    break;
                                }
                                break;
                            case -815576439:
                                if (strA0q.equals("target_id")) {
                                    qz2.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -223978494:
                                if (strA0q.equals("content_ineligibility")) {
                                    qz2.A00((PhS) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhS.class));
                                    break;
                                }
                                break;
                            case -115647766:
                                if (strA0q.equals("is_auto_cross_posting_enabled")) {
                                    qz2.A0C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 178029017:
                                if (strA0q.equals("profile_url")) {
                                    qz2.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 339340927:
                                if (strA0q.equals("user_name")) {
                                    qz2.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 509337607:
                                if (strA0q.equals("is_session_cross_posting_enabled")) {
                                    qz2.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1117099048:
                                if (strA0q.equals("has_crossposting_setting_changed_in_current_session")) {
                                    qz2.A0A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2121959389:
                                if (strA0q.equals("is_server_validation_check_bypassed")) {
                                    qz2.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CrossPostingMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new CrossPostingMetadata(qz2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CrossPostingMetadata crossPostingMetadata = (CrossPostingMetadata) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, crossPostingMetadata.A01, "account_privacy_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, crossPostingMetadata.A00(), "content_ineligibility");
            AbstractC39481nm.A0C(c4mk, crossPostingMetadata.A05, "count_of_linked_destination");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, crossPostingMetadata.A00, ECE.A00(62));
            boolean z = crossPostingMetadata.A0A;
            c4mk.A16("has_crossposting_setting_changed_in_current_session");
            c4mk.A1D(z);
            boolean z2 = crossPostingMetadata.A0B;
            c4mk.A16("has_turned_on_cross_posting_setting_from_post_share_upsell");
            c4mk.A1D(z2);
            boolean z3 = crossPostingMetadata.A0C;
            c4mk.A16("is_auto_cross_posting_enabled");
            c4mk.A1D(z3);
            boolean z4 = crossPostingMetadata.A0D;
            c4mk.A16("is_for_creation");
            c4mk.A1D(z4);
            boolean z5 = crossPostingMetadata.A0E;
            c4mk.A16("is_server_validation_check_bypassed");
            c4mk.A1D(z5);
            boolean z6 = crossPostingMetadata.A0F;
            c4mk.A16("is_session_cross_posting_enabled");
            c4mk.A1D(z6);
            AbstractC39481nm.A0E(c4mk, "profile_url", crossPostingMetadata.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, crossPostingMetadata.A02, "remix_setting_status");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "server_validation_bypass_list", crossPostingMetadata.A04);
            boolean z7 = crossPostingMetadata.A0G;
            c4mk.A16("show_snackbar_after_share");
            c4mk.A1D(z7);
            AbstractC39481nm.A0E(c4mk, "target_id", crossPostingMetadata.A07);
            AbstractC39481nm.A0E(c4mk, "user_name", crossPostingMetadata.A08);
            c4mk.A0j();
        }
    }

    public CrossPostingMetadata(EnumC52223Pgm enumC52223Pgm, Integer num, String str, String str2, String str3, Set set, boolean z, boolean z2) {
        this.A01 = enumC52223Pgm;
        this.A03 = null;
        C2N6.A07(num, "countOfLinkedDestination");
        this.A05 = num;
        this.A00 = null;
        this.A0A = false;
        this.A0B = false;
        this.A0C = z;
        this.A0D = true;
        this.A0E = false;
        this.A0F = z2;
        this.A06 = str;
        this.A02 = null;
        this.A04 = null;
        this.A0G = false;
        this.A07 = str2;
        this.A08 = str3;
        this.A09 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CrossPostingMetadata(QZ2 qz2) {
        this.A01 = qz2.A01;
        this.A03 = qz2.A03;
        Integer num = qz2.A05;
        C2N6.A07(num, "countOfLinkedDestination");
        this.A05 = num;
        this.A00 = qz2.A00;
        this.A0A = qz2.A0A;
        this.A0B = qz2.A0B;
        this.A0C = qz2.A0C;
        this.A0D = qz2.A0D;
        this.A0E = qz2.A0E;
        this.A0F = qz2.A0F;
        this.A06 = qz2.A06;
        this.A02 = qz2.A02;
        this.A04 = qz2.A04;
        this.A0G = qz2.A0G;
        this.A07 = qz2.A07;
        this.A08 = qz2.A08;
        this.A09 = Collections.unmodifiableSet(qz2.A09);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhS A00() {
        if (this.A09.contains("contentIneligibility")) {
            return this.A03;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = PhS.A0O;
                }
            }
        }
        return A0H;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CrossPostingMetadata) {
                CrossPostingMetadata crossPostingMetadata = (CrossPostingMetadata) obj;
                if (this.A01 != crossPostingMetadata.A01 || A00() != crossPostingMetadata.A00() || !C24750yX.areEqual(this.A05, crossPostingMetadata.A05) || this.A00 != crossPostingMetadata.A00 || this.A0A != crossPostingMetadata.A0A || this.A0B != crossPostingMetadata.A0B || this.A0C != crossPostingMetadata.A0C || this.A0D != crossPostingMetadata.A0D || this.A0E != crossPostingMetadata.A0E || this.A0F != crossPostingMetadata.A0F || !C24750yX.areEqual(this.A06, crossPostingMetadata.A06) || this.A02 != crossPostingMetadata.A02 || !C24750yX.areEqual(this.A04, crossPostingMetadata.A04) || this.A0G != crossPostingMetadata.A0G || !C24750yX.areEqual(this.A07, crossPostingMetadata.A07) || !C24750yX.areEqual(this.A08, crossPostingMetadata.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A02(C2N6.A04(this.A04, (C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A05, ((AbstractC165647oU.A08(this.A01) + 31) * 31) + AbstractC165647oU.A08(A00())) * 31) + AbstractC165647oU.A08(this.A00), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F)) * 31) + ECJ.A01(this.A02)), this.A0G)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        C18P.A0x(parcel, this.A03);
        AbstractC44814L6t.A16(parcel, this.A05);
        C18P.A0x(parcel, this.A00);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        C18P.A10(parcel, this.A06);
        C18P.A0x(parcel, this.A02);
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        parcel.writeInt(this.A0G ? 1 : 0);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
