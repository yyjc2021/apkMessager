package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerGroupsChatsPostData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(67);
    public Boolean A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x0065, TRY_LEAVE, TryCatch #0 {Exception -> 0x0065, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003d, B:20:0x0045, B:24:0x0052, B:12:0x0023, B:14:0x002b, B:15:0x0030, B:17:0x0038, B:21:0x0049), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            Boolean boolA0h = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1702821301) {
                            if (iA03 != -1482074266) {
                                if (iA03 == -415758902 && strA1q.equals("groups_chats_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("groups_id")) {
                                strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA1q.equals("is_removed")) {
                            boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupsChatsPostData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupsChatsPostData composerGroupsChatsPostData = new ComposerGroupsChatsPostData();
            composerGroupsChatsPostData.A01 = strA04;
            composerGroupsChatsPostData.A02 = strA042;
            composerGroupsChatsPostData.A00 = boolA0h;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupsChatsPostData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupsChatsPostData composerGroupsChatsPostData = (ComposerGroupsChatsPostData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "groups_chats_id", composerGroupsChatsPostData.A01);
            AbstractC39481nm.A0E(c4mk, "groups_id", composerGroupsChatsPostData.A02);
            AbstractC39481nm.A09(c4mk, composerGroupsChatsPostData.A00, "is_removed");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupsChatsPostData) {
                ComposerGroupsChatsPostData composerGroupsChatsPostData = (ComposerGroupsChatsPostData) obj;
                if (!C24750yX.areEqual(this.A01, composerGroupsChatsPostData.A01) || !C24750yX.areEqual(this.A02, composerGroupsChatsPostData.A02) || !C24750yX.areEqual(this.A00, composerGroupsChatsPostData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        Boolean bool = this.A00;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
