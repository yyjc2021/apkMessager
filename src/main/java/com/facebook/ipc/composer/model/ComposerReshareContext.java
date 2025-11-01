package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerReshareContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(0);
    public String A00;
    public String A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x005d A[Catch: Exception -> 0x007a, TRY_LEAVE, TryCatch #0 {Exception -> 0x007a, blocks: (B:37:0x0004, B:39:0x000c, B:52:0x0043, B:54:0x004b, B:58:0x005d, B:46:0x0024, B:48:0x002c, B:49:0x0036, B:51:0x003e, B:55:0x0054), top: B:64:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1577974311) {
                            if (iHashCode != -585923500) {
                                if (iHashCode == 793887651 && strA0q.equals("original_share_actor_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "originalShareActorName");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("reshare_message")) {
                                strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA042, "reshareMessage");
                            }
                        } else if (strA0q.equals("should_include_reshare_context")) {
                            zA1S = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerReshareContext.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerReshareContext composerReshareContext = new ComposerReshareContext();
            C2N6.A07(strA04, "originalShareActorName");
            composerReshareContext.A00 = strA04;
            C2N6.A07(strA042, "reshareMessage");
            composerReshareContext.A01 = strA042;
            composerReshareContext.A02 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerReshareContext;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerReshareContext composerReshareContext = (ComposerReshareContext) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "original_share_actor_name", composerReshareContext.A00);
            AbstractC39481nm.A0E(c4mk, "reshare_message", composerReshareContext.A01);
            AbstractC50866Og1.A1I(c4mk, "should_include_reshare_context", composerReshareContext.A02);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerReshareContext) {
                ComposerReshareContext composerReshareContext = (ComposerReshareContext) obj;
                if (!C24750yX.areEqual(this.A00, composerReshareContext.A00) || !C24750yX.areEqual(this.A01, composerReshareContext.A01) || this.A02 != composerReshareContext.A02) {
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
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
