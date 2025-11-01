package com.facebook.composer.minutiae.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLStoryAttachment;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C31624Epn;
import p000X.C45543Lff;
import p000X.C45544Lfg;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MinutiaeObject implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(21);
    public C31624Epn A00;
    public C45543Lff A01;
    public C45544Lfg A02;
    public GraphQLStoryAttachment A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0036, B:16:0x003f, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005e, B:23:0x0067, B:25:0x006f, B:26:0x0074, B:28:0x007c, B:8:0x001c), top: B:38:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C45543Lff c45543Lff = null;
            boolean zA1S = false;
            GraphQLStoryAttachment graphQLStoryAttachment = null;
            String strA04 = null;
            C31624Epn c31624Epn = null;
            C45544Lfg c45544Lfg = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1777866617:
                                if (!strA0q.equals("custom_icon")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c45543Lff = (C45543Lff) AbstractC39481nm.A03(abstractC78133k5, c4mv, C45543Lff.class);
                                    break;
                                }
                            case 3616031:
                                if (strA0q.equals("verb")) {
                                    c45544Lfg = (C45544Lfg) AbstractC39481nm.A03(abstractC78133k5, c4mv, C45544Lfg.class);
                                    break;
                                }
                                break;
                            case 624251968:
                                if (strA0q.equals("hide_attachment")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 932307863:
                                if (strA0q.equals("taggable_object")) {
                                    c31624Epn = (C31624Epn) AbstractC39481nm.A03(abstractC78133k5, c4mv, C31624Epn.class);
                                    break;
                                }
                                break;
                            case 1619555038:
                                if (strA0q.equals("suggestion_mechanism")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1916411386:
                                if (strA0q.equals("preview_attachment")) {
                                    graphQLStoryAttachment = (GraphQLStoryAttachment) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLStoryAttachment.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MinutiaeObject.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MinutiaeObject minutiaeObject = new MinutiaeObject();
            minutiaeObject.A01 = c45543Lff;
            minutiaeObject.A05 = zA1S;
            minutiaeObject.A03 = graphQLStoryAttachment;
            minutiaeObject.A04 = strA04;
            minutiaeObject.A00 = c31624Epn;
            minutiaeObject.A02 = c45544Lfg;
            if (c31624Epn == null) {
                throw AnonymousClass001.A0P("Required attribute is null");
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return minutiaeObject;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MinutiaeObject minutiaeObject = (MinutiaeObject) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, minutiaeObject.A01, "custom_icon");
            boolean z = minutiaeObject.A05;
            c4mk.A16("hide_attachment");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, minutiaeObject.A03, "preview_attachment");
            AbstractC39481nm.A0E(c4mk, "suggestion_mechanism", minutiaeObject.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, minutiaeObject.A00, "taggable_object");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, minutiaeObject.A02, "verb");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MinutiaeObject) {
                MinutiaeObject minutiaeObject = (MinutiaeObject) obj;
                if (!C24750yX.areEqual(this.A01, minutiaeObject.A01) || this.A05 != minutiaeObject.A05 || !C24750yX.areEqual(this.A03, minutiaeObject.A03) || !C24750yX.areEqual(this.A04, minutiaeObject.A04) || !C24750yX.areEqual(this.A00, minutiaeObject.A00) || !C24750yX.areEqual(this.A02, minutiaeObject.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A01, 31), this.A05)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(0);
        AbstractC44815L6u.A0x(parcel, this.A01);
        parcel.writeInt(this.A05 ? 1 : 0);
        AbstractC44815L6u.A0x(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        AbstractC44815L6u.A0x(parcel, this.A00);
        C45544Lfg c45544Lfg = this.A02;
        if (c45544Lfg == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, c45544Lfg);
        }
    }
}
