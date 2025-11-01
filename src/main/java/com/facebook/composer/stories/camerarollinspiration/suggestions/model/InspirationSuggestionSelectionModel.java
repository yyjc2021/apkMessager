package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.Ph0;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationSuggestionSelectionModel implements Parcelable {
    public static volatile SuggestionModel A04;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(26);
    public InspirationRMSClip A00;
    public SuggestionModel A01;
    public ImmutableList A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[Catch: Exception -> 0x0078, TRY_LEAVE, TryCatch #0 {Exception -> 0x0078, blocks: (B:3:0x000a, B:5:0x0012, B:18:0x0052, B:20:0x005a, B:24:0x006e, B:12:0x002a, B:14:0x0032, B:15:0x0041, B:17:0x0049, B:21:0x0065), top: B:30:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationRMSClip inspirationRMSClip = null;
            SuggestionModel suggestionModel = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1624622995) {
                            if (iHashCode != 399349038) {
                                if (iHashCode == 1743028565 && strA0q.equals("suggestion_clips_list")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationRMSClip.class);
                                    C2N6.A07(immutableListM410of, "suggestionClipsList");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("suggestion_model")) {
                                suggestionModel = (SuggestionModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, SuggestionModel.class);
                                hashSetA0x = AbstractC44815L6u.A0p(suggestionModel, "suggestionModel", hashSetA0x);
                            }
                        } else if (strA0q.equals("backup_inspiration_r_m_s_clip")) {
                            inspirationRMSClip = (InspirationRMSClip) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationRMSClip.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationSuggestionSelectionModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationSuggestionSelectionModel(inspirationRMSClip, suggestionModel, immutableListM410of, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationSuggestionSelectionModel inspirationSuggestionSelectionModel = (InspirationSuggestionSelectionModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationSuggestionSelectionModel.A00, "backup_inspiration_r_m_s_clip");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "suggestion_clips_list", inspirationSuggestionSelectionModel.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationSuggestionSelectionModel.A00(), "suggestion_model");
            c4mk.A0j();
        }
    }

    public InspirationSuggestionSelectionModel(InspirationRMSClip inspirationRMSClip, SuggestionModel suggestionModel, ImmutableList immutableList, Set set) {
        this.A00 = inspirationRMSClip;
        C2N6.A07(immutableList, "suggestionClipsList");
        this.A02 = immutableList;
        this.A01 = suggestionModel;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public SuggestionModel A00() {
        if (this.A03.contains("suggestionModel")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    Ph0 ph0 = Ph0.NONE;
                    HashSet hashSetA0e = AbstractC93764aE.A0e("formatType", hashSetA0x, hashSetA0x);
                    SuggestionModel suggestionModel = new SuggestionModel();
                    suggestionModel.A01 = null;
                    suggestionModel.A07 = null;
                    suggestionModel.A04 = null;
                    suggestionModel.A00 = ph0;
                    suggestionModel.A0B = false;
                    C2N6.A07(immutableListM410of, "medias");
                    suggestionModel.A05 = immutableListM410of;
                    suggestionModel.A08 = XplatRemoteAsset.UNKNOWN;
                    suggestionModel.A09 = XplatRemoteAsset.UNKNOWN;
                    suggestionModel.A06 = null;
                    suggestionModel.A02 = null;
                    suggestionModel.A03 = null;
                    suggestionModel.A0A = Collections.unmodifiableSet(hashSetA0e);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A04 = suggestionModel;
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationSuggestionSelectionModel) {
                InspirationSuggestionSelectionModel inspirationSuggestionSelectionModel = (InspirationSuggestionSelectionModel) obj;
                if (!C24750yX.areEqual(this.A00, inspirationSuggestionSelectionModel.A00) || !C24750yX.areEqual(this.A02, inspirationSuggestionSelectionModel.A02) || !C24750yX.areEqual(A00(), inspirationSuggestionSelectionModel.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A02, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationRMSClip) c4ggA0a.next(), i);
        }
        C18P.A0w(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
