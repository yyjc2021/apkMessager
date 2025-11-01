package com.facebook.ipc.composer.model;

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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C58577TWh;
import p000X.C83603uR;
import p000X.ECG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ComposerGroupListData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C58577TWh(60);
    public ImmutableList A00;
    public ImmutableMap A01;
    public Boolean A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0042, B:16:0x004b, B:17:0x0050, B:19:0x0058, B:20:0x0061, B:22:0x0069, B:23:0x0070, B:25:0x0078, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableMap immutableMap = null;
            ImmutableList immutableListA01 = null;
            Boolean bool = null;
            String strA04 = null;
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1974400125:
                                if (!strA1q.equals("caption_map")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableMap = (ImmutableMap) AbstractC39481nm.A02(abstractC78133k5, c4mv, C83603uR.A03(C38151ky.A03(String.class), C38151ky.A03(String.class)));
                                    break;
                                }
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1019295481:
                                if (strA1q.equals("is_crossposting_enabled")) {
                                    bool = (Boolean) AbstractC39481nm.A03(abstractC78133k5, c4mv, Boolean.class);
                                    break;
                                }
                                break;
                            case 1282156005:
                                if (strA1q.equals("group_i_ds")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    break;
                                }
                                break;
                            case 1674018787:
                                if (strA1q.equals("composer_session_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "composerSessionId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupListData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupListData composerGroupListData = new ComposerGroupListData();
            composerGroupListData.A01 = immutableMap;
            C2N6.A07(strA042, "composerSessionId");
            composerGroupListData.A03 = strA042;
            composerGroupListData.A00 = immutableListA01;
            composerGroupListData.A02 = bool;
            composerGroupListData.A04 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupListData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupListData composerGroupListData = (ComposerGroupListData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupListData.A01, "caption_map");
            AbstractC39481nm.A0E(c4mk, "composer_session_id", composerGroupListData.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "group_i_ds", composerGroupListData.A00);
            AbstractC39481nm.A09(c4mk, composerGroupListData.A02, "is_crossposting_enabled");
            AbstractC39481nm.A0E(c4mk, "title", composerGroupListData.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupListData) {
                ComposerGroupListData composerGroupListData = (ComposerGroupListData) obj;
                if (!C24750yX.areEqual(this.A01, composerGroupListData.A01) || !C24750yX.areEqual(this.A03, composerGroupListData.A03) || !C24750yX.areEqual(this.A00, composerGroupListData.A00) || !C24750yX.areEqual(this.A02, composerGroupListData.A02) || !C24750yX.areEqual(this.A04, composerGroupListData.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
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
        parcel.writeString(this.A03);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        AbstractC93764aE.A0o(parcel, this.A02);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
