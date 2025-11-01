package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.NQ3;
import p000X.SDX;
import p000X.TMM;
import p000X.UBT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class CreativeEditingData implements Parcelable, UBT {
    public static volatile String A0T;
    public static final Parcelable.Creator CREATOR = new C44888LAh(61);
    public float A00;
    public float A01;
    public int A02;
    public InspirationZoomCropParams A03;
    public AIBackdropParams A04;
    public AiImagineParams A05;
    public ExternalShareParams A06;
    public StoryBackgroundGradientColor A07;
    public PersistableRect A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public ImmutableList A0E;
    public ImmutableList A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public Set A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x0031, B:14:0x0038, B:16:0x0040, B:17:0x0047, B:19:0x004f, B:20:0x005d, B:22:0x0069, B:23:0x0070, B:25:0x0078, B:26:0x007f, B:28:0x0087, B:29:0x008e, B:31:0x0096, B:32:0x00a5, B:34:0x00ad, B:35:0x00b9, B:37:0x00c1, B:38:0x00c9, B:40:0x00d1, B:41:0x00e0, B:43:0x00ec, B:44:0x00f8, B:46:0x0104, B:47:0x010c, B:49:0x0114, B:50:0x0123, B:52:0x012b, B:53:0x013a, B:55:0x0142, B:56:0x014a, B:58:0x0152, B:59:0x0161, B:61:0x0169, B:62:0x0175, B:64:0x017d, B:65:0x018c, B:67:0x0194, B:68:0x019c, B:70:0x01a4, B:71:0x01ac, B:73:0x01b4, B:74:0x01bd, B:76:0x01c5, B:77:0x01d1, B:79:0x01d9, B:80:0x01e1, B:82:0x01e9, B:83:0x01f5, B:85:0x01fd, B:86:0x0205, B:88:0x0211, B:89:0x0219, B:91:0x0221, B:92:0x0229, B:94:0x0231, B:8:0x001b), top: B:100:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            TMM tmm = new TMM();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1855268778:
                                if (!strA1q.equals("edited_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    tmm.A0L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1541508650:
                                if (strA1q.equals("camera_capture_mode")) {
                                    tmm.A0J = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1477285131:
                                if (strA1q.equals(AbstractC50862Ofx.A00(90))) {
                                    tmm.A0Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1410484140:
                                if (strA1q.equals("is_rotated")) {
                                    tmm.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1154786426:
                                if (strA1q.equals("ai_imagine_params")) {
                                    tmm.A05 = (AiImagineParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, AiImagineParams.class);
                                    break;
                                }
                                break;
                            case -1003473908:
                                if (strA1q.equals("applied_effect_ids")) {
                                    tmm.A0A = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -916671624:
                                if (strA1q.equals("ai_backdrop_params")) {
                                    tmm.A04 = (AIBackdropParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, AIBackdropParams.class);
                                    break;
                                }
                                break;
                            case -890121486:
                                if (strA1q.equals("filter_name")) {
                                    tmm.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -689021022:
                                if (strA1q.equals("post_capture_effect_ids")) {
                                    tmm.A0E = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -661613907:
                                if (strA1q.equals("rotation_degree")) {
                                    tmm.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -565527643:
                                if (strA1q.equals("text_params_list")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, TextParams.class);
                                    tmm.A0H = immutableListA01;
                                    C2N6.A07(immutableListA01, "textParamsList");
                                    break;
                                }
                                break;
                            case -443374118:
                                if (strA1q.equals("external_share_params")) {
                                    tmm.A06 = (ExternalShareParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, ExternalShareParams.class);
                                    break;
                                }
                                break;
                            case -376182859:
                                if (strA1q.equals("sticker_params_list")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, StickerParams.class);
                                    tmm.A0F = immutableListA012;
                                    C2N6.A07(immutableListA012, "stickerParamsList");
                                    break;
                                }
                                break;
                            case -115006108:
                                if (strA1q.equals("aspect_ratio")) {
                                    tmm.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 199977000:
                                if (strA1q.equals("frame_packs")) {
                                    ImmutableList immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, SDX.class);
                                    tmm.A0D = immutableListA013;
                                    C2N6.A07(immutableListA013, "framePacks");
                                    break;
                                }
                                break;
                            case 221555561:
                                if (strA1q.equals("add_yours_template_overlay_items")) {
                                    ImmutableList immutableListA014 = AbstractC39481nm.A01(abstractC78133k5, c4mv, OverlayParamsHolder.class);
                                    tmm.A09 = immutableListA014;
                                    C2N6.A07(immutableListA014, "addYoursTemplateOverlayItems");
                                    break;
                                }
                                break;
                            case 352930088:
                                if (strA1q.equals(AbstractC50862Ofx.A00(99))) {
                                    tmm.A0N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 442930683:
                                if (strA1q.equals(AbstractC50862Ofx.A00(123))) {
                                    tmm.A07 = (StoryBackgroundGradientColor) AbstractC39481nm.A03(abstractC78133k5, c4mv, StoryBackgroundGradientColor.class);
                                    break;
                                }
                                break;
                            case 455338456:
                                if (strA1q.equals("stories_photo_overlay_items")) {
                                    ImmutableList immutableListA015 = AbstractC39481nm.A01(abstractC78133k5, c4mv, OverlayParamsHolder.class);
                                    tmm.A0G = immutableListA015;
                                    C2N6.A07(immutableListA015, "storiesPhotoOverlayItems");
                                    break;
                                }
                                break;
                            case 811795049:
                                if (strA1q.equals("scale_crop_factor")) {
                                    tmm.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1291294633:
                                if (strA1q.equals("zoom_crop_params")) {
                                    tmm.A03 = (InspirationZoomCropParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationZoomCropParams.class);
                                    break;
                                }
                                break;
                            case 1327938961:
                                if (strA1q.equals("doodle_params_list")) {
                                    ImmutableList immutableListA016 = AbstractC39481nm.A01(abstractC78133k5, c4mv, DoodleParams.class);
                                    tmm.A0B = immutableListA016;
                                    C2N6.A07(immutableListA016, "doodleParamsList");
                                    break;
                                }
                                break;
                            case 1552725664:
                                if (strA1q.equals("ai_expander_image_id")) {
                                    tmm.A0I = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1714674799:
                                if (strA1q.equals("display_uri")) {
                                    tmm.A0K = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1729526711:
                                if (strA1q.equals(AbstractC50862Ofx.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS))) {
                                    tmm.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1794051007:
                                if (strA1q.equals("frame_overlay_items")) {
                                    ImmutableList immutableListA017 = AbstractC39481nm.A01(abstractC78133k5, c4mv, StickerParams.class);
                                    tmm.A0C = immutableListA017;
                                    C2N6.A07(immutableListA017, "frameOverlayItems");
                                    break;
                                }
                                break;
                            case 2119933852:
                                if (strA1q.equals("crop_box")) {
                                    tmm.A08 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2138320382:
                                if (strA1q.equals(AnonymousClass000.A00(142))) {
                                    tmm.A0O = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CreativeEditingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new CreativeEditingData(tmm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CreativeEditingData creativeEditingData = (CreativeEditingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "add_yours_template_overlay_items", creativeEditingData.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeEditingData.A04, "ai_backdrop_params");
            AbstractC39481nm.A0E(c4mk, "ai_expander_image_id", creativeEditingData.A0I);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeEditingData.A05, "ai_imagine_params");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "applied_effect_ids", creativeEditingData.A0A);
            float f = creativeEditingData.A00;
            c4mk.A16("aspect_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "camera_capture_mode", creativeEditingData.A0J);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeEditingData.A08, "crop_box");
            AbstractC39481nm.A0E(c4mk, "display_uri", creativeEditingData.A0K);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "doodle_params_list", creativeEditingData.A0B);
            AbstractC39481nm.A0E(c4mk, "edited_uri", creativeEditingData.A0L);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeEditingData.A06, "external_share_params");
            AbstractC39481nm.A0E(c4mk, "filter_name", creativeEditingData.getFilterName());
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "frame_overlay_items", creativeEditingData.A0C);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "frame_packs", creativeEditingData.A0D);
            String strA00 = AbstractC50862Ofx.A00(90);
            boolean z = creativeEditingData.A0Q;
            c4mk.A16(strA00);
            c4mk.A1D(z);
            boolean z2 = creativeEditingData.A0R;
            c4mk.A16("is_rotated");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(99), creativeEditingData.A0N);
            AbstractC39481nm.A0E(c4mk, AnonymousClass000.A00(142), creativeEditingData.A0O);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "post_capture_effect_ids", creativeEditingData.A0E);
            int i = creativeEditingData.A02;
            c4mk.A16("rotation_degree");
            c4mk.A0q(i);
            float f2 = creativeEditingData.A01;
            c4mk.A16("scale_crop_factor");
            c4mk.A0p(f2);
            String strA002 = AbstractC50862Ofx.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            boolean z3 = creativeEditingData.A0S;
            c4mk.A16(strA002);
            c4mk.A1D(z3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sticker_params_list", creativeEditingData.A0F);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "stories_photo_overlay_items", creativeEditingData.A0G);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeEditingData.A07, AbstractC50862Ofx.A00(123));
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "text_params_list", creativeEditingData.A0H);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeEditingData.A03, "zoom_crop_params");
            c4mk.A0j();
        }
    }

    public CreativeEditingData(TMM tmm) {
        ImmutableList immutableList = tmm.A09;
        C2N6.A07(immutableList, "addYoursTemplateOverlayItems");
        this.A09 = immutableList;
        this.A04 = tmm.A04;
        this.A0I = tmm.A0I;
        this.A05 = tmm.A05;
        this.A0A = tmm.A0A;
        this.A00 = tmm.A00;
        this.A0J = tmm.A0J;
        this.A08 = tmm.A08;
        this.A0K = tmm.A0K;
        ImmutableList immutableList2 = tmm.A0B;
        C2N6.A07(immutableList2, "doodleParamsList");
        this.A0B = immutableList2;
        this.A0L = tmm.A0L;
        this.A06 = tmm.A06;
        this.A0M = tmm.A0M;
        ImmutableList immutableList3 = tmm.A0C;
        C2N6.A07(immutableList3, "frameOverlayItems");
        this.A0C = immutableList3;
        ImmutableList immutableList4 = tmm.A0D;
        C2N6.A07(immutableList4, "framePacks");
        this.A0D = immutableList4;
        this.A0Q = tmm.A0Q;
        this.A0R = tmm.A0R;
        this.A0N = tmm.A0N;
        this.A0O = tmm.A0O;
        this.A0E = tmm.A0E;
        this.A02 = tmm.A02;
        this.A01 = tmm.A01;
        this.A0S = tmm.A0S;
        ImmutableList immutableList5 = tmm.A0F;
        C2N6.A07(immutableList5, "stickerParamsList");
        this.A0F = immutableList5;
        ImmutableList immutableList6 = tmm.A0G;
        C2N6.A07(immutableList6, "storiesPhotoOverlayItems");
        this.A0G = immutableList6;
        this.A07 = tmm.A07;
        ImmutableList immutableList7 = tmm.A0H;
        C2N6.A07(immutableList7, "textParamsList");
        this.A0H = immutableList7;
        this.A03 = tmm.A03;
        this.A0P = Collections.unmodifiableSet(tmm.A0P);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreativeEditingData) {
                CreativeEditingData creativeEditingData = (CreativeEditingData) obj;
                if (!C24750yX.areEqual(this.A09, creativeEditingData.A09) || !C24750yX.areEqual(this.A04, creativeEditingData.A04) || !C24750yX.areEqual(this.A0I, creativeEditingData.A0I) || !C24750yX.areEqual(this.A05, creativeEditingData.A05) || !C24750yX.areEqual(this.A0A, creativeEditingData.A0A) || this.A00 != creativeEditingData.A00 || !C24750yX.areEqual(this.A0J, creativeEditingData.A0J) || !C24750yX.areEqual(this.A08, creativeEditingData.A08) || !C24750yX.areEqual(this.A0K, creativeEditingData.A0K) || !C24750yX.areEqual(this.A0B, creativeEditingData.A0B) || !C24750yX.areEqual(this.A0L, creativeEditingData.A0L) || !C24750yX.areEqual(this.A06, creativeEditingData.A06) || !C24750yX.areEqual(getFilterName(), creativeEditingData.getFilterName()) || !C24750yX.areEqual(this.A0C, creativeEditingData.A0C) || !C24750yX.areEqual(this.A0D, creativeEditingData.A0D) || this.A0Q != creativeEditingData.A0Q || this.A0R != creativeEditingData.A0R || !C24750yX.areEqual(this.A0N, creativeEditingData.A0N) || !C24750yX.areEqual(this.A0O, creativeEditingData.A0O) || !C24750yX.areEqual(this.A0E, creativeEditingData.A0E) || this.A02 != creativeEditingData.A02 || this.A01 != creativeEditingData.A01 || this.A0S != creativeEditingData.A0S || !C24750yX.areEqual(this.A0F, creativeEditingData.A0F) || !C24750yX.areEqual(this.A0G, creativeEditingData.A0G) || !C24750yX.areEqual(this.A07, creativeEditingData.A07) || !C24750yX.areEqual(this.A0H, creativeEditingData.A0H) || !C24750yX.areEqual(this.A03, creativeEditingData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.UBT
    public String getFilterName() {
        if (this.A0P.contains("filterName")) {
            return this.A0M;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = "PassThrough";
                }
            }
        }
        return A0T;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A0H, C2N6.A04(this.A07, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A02(AbstractC36440HSv.A05((C2N6.A04(this.A0E, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(getFilterName(), C2N6.A04(this.A06, C2N6.A04(this.A0L, C2N6.A04(this.A0B, C2N6.A04(this.A0K, C2N6.A04(this.A08, C2N6.A04(this.A0J, AbstractC36440HSv.A05(C2N6.A04(this.A0A, C2N6.A04(this.A05, C2N6.A04(this.A0I, C2N6.A04(this.A04, C2N6.A03(this.A09))))), this.A00)))))))))), this.A0Q), this.A0R)))) * 31) + this.A02, this.A01), this.A0S))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A09);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((OverlayParamsHolder) c4ggA0a.next(), i);
        }
        C18P.A0w(parcel, this.A04, i);
        C18P.A10(parcel, this.A0I);
        C18P.A0w(parcel, this.A05, i);
        ImmutableList immutableList = this.A0A;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        parcel.writeFloat(this.A00);
        C18P.A10(parcel, this.A0J);
        PersistableRect persistableRect = this.A08;
        if (persistableRect == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistableRect.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0K);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0B);
        while (c4ggA0a2.hasNext()) {
            ((DoodleParams) c4ggA0a2.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0L);
        C18P.A0w(parcel, this.A06, i);
        C18P.A10(parcel, this.A0M);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0C);
        while (c4ggA0a3.hasNext()) {
            ((StickerParams) c4ggA0a3.next()).writeToParcel(parcel, i);
        }
        NQ3.A0A(parcel, this.A0D);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        C18P.A10(parcel, this.A0N);
        C18P.A10(parcel, this.A0O);
        ImmutableList immutableList2 = this.A0E;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        parcel.writeInt(this.A02);
        parcel.writeFloat(this.A01);
        parcel.writeInt(this.A0S ? 1 : 0);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0F);
        while (c4ggA0a4.hasNext()) {
            ((StickerParams) c4ggA0a4.next()).writeToParcel(parcel, i);
        }
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0G);
        while (c4ggA0a5.hasNext()) {
            parcel.writeParcelable((OverlayParamsHolder) c4ggA0a5.next(), i);
        }
        C18P.A0w(parcel, this.A07, i);
        C4GG c4ggA0a6 = C18P.A0a(parcel, this.A0H);
        while (c4ggA0a6.hasNext()) {
            ((TextParams) c4ggA0a6.next()).writeToParcel(parcel, i);
        }
        InspirationZoomCropParams inspirationZoomCropParams = this.A03;
        if (inspirationZoomCropParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationZoomCropParams.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0P);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
