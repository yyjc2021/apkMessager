package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLObjectWithAsset3D;
import com.facebook.ipc.media.data.MediaData;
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
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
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
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.EnumC52232Pgv;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerThreedInfo implements Parcelable {
    public static volatile EnumC52232Pgv A0D;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(10);
    public EnumC52232Pgv A00;
    public GraphQLObjectWithAsset3D A01;
    public MediaData A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[Catch: Exception -> 0x0111, TryCatch #0 {Exception -> 0x0111, blocks: (B:3:0x0010, B:5:0x001a, B:6:0x0024, B:7:0x0027, B:11:0x0034, B:13:0x003c, B:14:0x0041, B:16:0x0049, B:17:0x004e, B:19:0x0056, B:20:0x005b, B:22:0x0063, B:23:0x0074, B:25:0x007c, B:26:0x0087, B:28:0x008f, B:29:0x0094, B:31:0x009c, B:32:0x00a1, B:34:0x00aa, B:35:0x00b0, B:37:0x00b8, B:38:0x00be, B:40:0x00c6, B:41:0x00cc, B:43:0x00d4, B:44:0x00da, B:46:0x00e2, B:8:0x002a), top: B:52:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC52232Pgv enumC52232Pgv = null;
            GraphQLObjectWithAsset3D graphQLObjectWithAsset3D = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            boolean zA1S3 = false;
            String strA044 = null;
            String strA045 = null;
            MediaData mediaDataA0U = null;
            String strA046 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1866220872:
                                if (!strA0q.equals("edit_mode")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1788153097:
                                if (strA0q.equals("inpainting_method")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1786805718:
                                if (strA0q.equals("depth_encoding_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1330747147:
                                if (strA0q.equals("asset3_d_category")) {
                                    enumC52232Pgv = (EnumC52232Pgv) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52232Pgv.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52232Pgv, "asset3DCategory", hashSetA0x);
                                    break;
                                }
                                break;
                            case -704776831:
                                if (strA0q.equals("asset3d")) {
                                    graphQLObjectWithAsset3D = (GraphQLObjectWithAsset3D) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLObjectWithAsset3D.class);
                                    break;
                                }
                                break;
                            case -507862388:
                                if (strA0q.equals("depth_file_path")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -441220262:
                                if (strA0q.equals("depth_map_source")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -253276529:
                                if (strA0q.equals("threed_file_path")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -131202554:
                                if (strA0q.equals("fallback_image_path")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 908036581:
                                if (strA0q.equals("depth_encoding_inverted")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1884586471:
                                if (strA0q.equals("depth_encoding_normalized")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1939375909:
                                if (strA0q.equals("media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerThreedInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerThreedInfo composerThreedInfo = new ComposerThreedInfo();
            composerThreedInfo.A00 = enumC52232Pgv;
            composerThreedInfo.A01 = graphQLObjectWithAsset3D;
            composerThreedInfo.A0A = zA1S;
            composerThreedInfo.A0B = zA1S2;
            composerThreedInfo.A03 = strA04;
            composerThreedInfo.A04 = strA042;
            composerThreedInfo.A05 = strA043;
            composerThreedInfo.A0C = zA1S3;
            composerThreedInfo.A06 = strA044;
            composerThreedInfo.A07 = strA045;
            composerThreedInfo.A02 = mediaDataA0U;
            composerThreedInfo.A08 = strA046;
            composerThreedInfo.A09 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerThreedInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerThreedInfo composerThreedInfo = (ComposerThreedInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerThreedInfo.A00(), "asset3_d_category");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerThreedInfo.A01, "asset3d");
            boolean z = composerThreedInfo.A0A;
            c4mk.A16("depth_encoding_inverted");
            c4mk.A1D(z);
            boolean z2 = composerThreedInfo.A0B;
            c4mk.A16("depth_encoding_normalized");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "depth_encoding_type", composerThreedInfo.A03);
            AbstractC39481nm.A0E(c4mk, "depth_file_path", composerThreedInfo.A04);
            AbstractC39481nm.A0E(c4mk, "depth_map_source", composerThreedInfo.A05);
            boolean z3 = composerThreedInfo.A0C;
            c4mk.A16("edit_mode");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "fallback_image_path", composerThreedInfo.A06);
            AbstractC39481nm.A0E(c4mk, "inpainting_method", composerThreedInfo.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerThreedInfo.A02, "media_data");
            AbstractC39481nm.A0E(c4mk, "threed_file_path", composerThreedInfo.A08);
            c4mk.A0j();
        }
    }

    public EnumC52232Pgv A00() {
        if (this.A09.contains("asset3DCategory")) {
            return this.A00;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = EnumC52232Pgv.COMPOSER;
                }
            }
        }
        return A0D;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerThreedInfo) {
                ComposerThreedInfo composerThreedInfo = (ComposerThreedInfo) obj;
                if (A00() != composerThreedInfo.A00() || !C24750yX.areEqual(this.A01, composerThreedInfo.A01) || this.A0A != composerThreedInfo.A0A || this.A0B != composerThreedInfo.A0B || !C24750yX.areEqual(this.A03, composerThreedInfo.A03) || !C24750yX.areEqual(this.A04, composerThreedInfo.A04) || !C24750yX.areEqual(this.A05, composerThreedInfo.A05) || this.A0C != composerThreedInfo.A0C || !C24750yX.areEqual(this.A06, composerThreedInfo.A06) || !C24750yX.areEqual(this.A07, composerThreedInfo.A07) || !C24750yX.areEqual(this.A02, composerThreedInfo.A02) || !C24750yX.areEqual(this.A08, composerThreedInfo.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A04(this.A01, AbstractC165647oU.A08(A00()) + 31), this.A0A), this.A0B)))), this.A0C)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        AbstractC44815L6u.A0x(parcel, this.A01);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A0C ? 1 : 0);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        AbstractC50866Og1.A0z(parcel, this.A02, i);
        C18P.A10(parcel, this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
