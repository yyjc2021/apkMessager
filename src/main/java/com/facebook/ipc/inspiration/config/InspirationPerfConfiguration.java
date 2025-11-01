package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.PfL;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPerfConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(67);
    public ImmutableList A00;
    public ImmutableMap A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[Catch: Exception -> 0x006d, TRY_LEAVE, TryCatch #0 {Exception -> 0x006d, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0045, B:20:0x004d, B:24:0x005a, B:12:0x0023, B:14:0x002b, B:15:0x0036, B:17:0x003e, B:21:0x0051), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            ImmutableMap immutableMapA0Z = null;
            boolean zA1S = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1240809170) {
                            if (iHashCode != 245775197) {
                                if (iHashCode == 1243962328 && strA0q.equals("disable_u_e_g_t_t_r_c_back_start_on_touch_up")) {
                                    zA1S = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("additional_editor_content_ready_markers")) {
                                immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                            }
                        } else if (strA0q.equals("additional_editor_content_ready_item_list")) {
                            immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PfL.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPerfConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationPerfConfiguration inspirationPerfConfiguration = new InspirationPerfConfiguration();
            inspirationPerfConfiguration.A00 = immutableListA01;
            inspirationPerfConfiguration.A01 = immutableMapA0Z;
            inspirationPerfConfiguration.A02 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationPerfConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPerfConfiguration inspirationPerfConfiguration = (InspirationPerfConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "additional_editor_content_ready_item_list", inspirationPerfConfiguration.A00);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPerfConfiguration.A01, "additional_editor_content_ready_markers");
            AbstractC50866Og1.A1I(c4mk, "disable_u_e_g_t_t_r_c_back_start_on_touch_up", inspirationPerfConfiguration.A02);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPerfConfiguration) {
                InspirationPerfConfiguration inspirationPerfConfiguration = (InspirationPerfConfiguration) obj;
                if (!C24750yX.areEqual(this.A00, inspirationPerfConfiguration.A00) || !C24750yX.areEqual(this.A01, inspirationPerfConfiguration.A01) || this.A02 != inspirationPerfConfiguration.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC93734aB.A1J(parcel, (PfL) c4ggA16.next());
            }
        }
        ImmutableMap immutableMap = this.A01;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
