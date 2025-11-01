package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerUnifiedTagAndCollaborateData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(11);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x003c, B:16:0x0044, B:17:0x0049, B:19:0x0051, B:20:0x0056, B:22:0x005e, B:23:0x0063, B:25:0x006c, B:8:0x0021), top: B:31:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA04 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1841510295:
                                if (!strA0q.equals("collaborator_profile_ids")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "collaboratorProfileIds");
                                    break;
                                }
                            case -1551154155:
                                if (strA0q.equals("is_unified_tag_and_collaborate_enabled")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1161074259:
                                if (strA0q.equals("is_multi_collabs_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 347691159:
                                if (strA0q.equals("sharesheet_subtitle")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 650420597:
                                if (strA0q.equals("tagged_users")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerTaggedUser.class);
                                    C2N6.A07(immutableListM410of2, "taggedUsers");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerUnifiedTagAndCollaborateData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerUnifiedTagAndCollaborateData composerUnifiedTagAndCollaborateData = new ComposerUnifiedTagAndCollaborateData();
            C2N6.A07(immutableListM410of, "collaboratorProfileIds");
            composerUnifiedTagAndCollaborateData.A00 = immutableListM410of;
            composerUnifiedTagAndCollaborateData.A03 = zA1S;
            composerUnifiedTagAndCollaborateData.A04 = zA1S2;
            composerUnifiedTagAndCollaborateData.A02 = strA04;
            C2N6.A07(immutableListM410of2, "taggedUsers");
            composerUnifiedTagAndCollaborateData.A01 = immutableListM410of2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerUnifiedTagAndCollaborateData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerUnifiedTagAndCollaborateData composerUnifiedTagAndCollaborateData = (ComposerUnifiedTagAndCollaborateData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "collaborator_profile_ids", composerUnifiedTagAndCollaborateData.A00);
            boolean z = composerUnifiedTagAndCollaborateData.A03;
            c4mk.A16("is_multi_collabs_enabled");
            c4mk.A1D(z);
            boolean z2 = composerUnifiedTagAndCollaborateData.A04;
            c4mk.A16("is_unified_tag_and_collaborate_enabled");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "sharesheet_subtitle", composerUnifiedTagAndCollaborateData.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tagged_users", composerUnifiedTagAndCollaborateData.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerUnifiedTagAndCollaborateData) {
                ComposerUnifiedTagAndCollaborateData composerUnifiedTagAndCollaborateData = (ComposerUnifiedTagAndCollaborateData) obj;
                if (!C24750yX.areEqual(this.A00, composerUnifiedTagAndCollaborateData.A00) || this.A03 != composerUnifiedTagAndCollaborateData.A03 || this.A04 != composerUnifiedTagAndCollaborateData.A04 || !C24750yX.areEqual(this.A02, composerUnifiedTagAndCollaborateData.A02) || !C24750yX.areEqual(this.A01, composerUnifiedTagAndCollaborateData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A03), this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        ECK.A1N(parcel, this.A02);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((ComposerTaggedUser) c4ggA0a2.next(), i);
        }
    }
}
