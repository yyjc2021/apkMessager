package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53570QOm;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.EnumC174368Cd;
import p000X.EnumC39391nP;
import p000X.InterfaceC56066RvG;
import p000X.Pg8;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationCameraConfiguration implements Parcelable, InterfaceC56066RvG {
    public static volatile Long A0G;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(62);
    public int A00;
    public int A01;
    public EnumC174368Cd A02;
    public Pg8 A03;
    public Long A04;
    public Set A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x011d, TryCatch #0 {Exception -> 0x011d, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0052, B:22:0x005a, B:23:0x0061, B:25:0x0069, B:26:0x0070, B:28:0x0078, B:29:0x007f, B:31:0x0087, B:32:0x008e, B:34:0x0096, B:35:0x00a2, B:37:0x00aa, B:38:0x00b2, B:40:0x00ba, B:41:0x00c2, B:43:0x00ca, B:44:0x00d2, B:46:0x00da, B:47:0x00e2, B:49:0x00ea, B:50:0x00f3, B:52:0x00fb, B:53:0x0103, B:55:0x010b, B:8:0x001b), top: B:61:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53570QOm c53570QOm = new C53570QOm();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2139216184:
                                if (!strA0q.equals("should_override_camera_preview_res_to_output_video_size")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53570QOm.A0B = abstractC78133k5.A1S();
                                    break;
                                }
                            case -2042910381:
                                if (strA0q.equals("high_res_video_capture_device_min_year_class")) {
                                    c53570QOm.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1686413284:
                                if (strA0q.equals("is_video_capture_supported")) {
                                    c53570QOm.A0A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -401406212:
                                if (strA0q.equals("max_music_duration_ms")) {
                                    c53570QOm.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -389938761:
                                if (strA0q.equals("is_one_camera_sdk_allowed")) {
                                    c53570QOm.A08 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -346546862:
                                if (strA0q.equals("should_override_video_res_to_preview_size")) {
                                    c53570QOm.A0C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -202216181:
                                if (strA0q.equals("is_gif_enabled_in_camera_roll")) {
                                    c53570QOm.A06 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 204949625:
                                if (strA0q.equals("initial_camera_facing")) {
                                    c53570QOm.A02 = (EnumC174368Cd) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC174368Cd.class);
                                    break;
                                }
                                break;
                            case 316997494:
                                if (strA0q.equals("should_show_ar_scenes_in_background_selector")) {
                                    c53570QOm.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 981554813:
                                if (strA0q.equals("is_high_res_video_capture_enabled")) {
                                    c53570QOm.A07 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1087171544:
                                if (strA0q.equals("should_show_scenes_in_background_selector")) {
                                    c53570QOm.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1209192702:
                                if (strA0q.equals("should_save_camera_facing")) {
                                    c53570QOm.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1342020960:
                                if (strA0q.equals("max_video_upload_length_ms")) {
                                    c53570QOm.A00(abstractC78133k5.A16());
                                    break;
                                }
                                break;
                            case 1960454675:
                                if (strA0q.equals("is_photo_capture_supported")) {
                                    c53570QOm.A09 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2138329373:
                                if (strA0q.equals("initial_layout_mode")) {
                                    c53570QOm.A03 = (Pg8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg8.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationCameraConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationCameraConfiguration(c53570QOm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationCameraConfiguration inspirationCameraConfiguration = (InspirationCameraConfiguration) obj;
            c4mk.A0m();
            int i = inspirationCameraConfiguration.A00;
            c4mk.A16("high_res_video_capture_device_min_year_class");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationCameraConfiguration.A02, "initial_camera_facing");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationCameraConfiguration.A03, "initial_layout_mode");
            boolean z = inspirationCameraConfiguration.A06;
            c4mk.A16("is_gif_enabled_in_camera_roll");
            c4mk.A1D(z);
            boolean z2 = inspirationCameraConfiguration.A07;
            c4mk.A16("is_high_res_video_capture_enabled");
            c4mk.A1D(z2);
            boolean z3 = inspirationCameraConfiguration.A08;
            c4mk.A16("is_one_camera_sdk_allowed");
            c4mk.A1D(z3);
            boolean z4 = inspirationCameraConfiguration.A09;
            c4mk.A16("is_photo_capture_supported");
            c4mk.A1D(z4);
            boolean z5 = inspirationCameraConfiguration.A0A;
            c4mk.A16("is_video_capture_supported");
            c4mk.A1D(z5);
            int i2 = inspirationCameraConfiguration.A01;
            c4mk.A16("max_music_duration_ms");
            c4mk.A0q(i2);
            long jAy5 = inspirationCameraConfiguration.Ay5();
            c4mk.A16("max_video_upload_length_ms");
            c4mk.A0u(jAy5);
            boolean z6 = inspirationCameraConfiguration.A0B;
            c4mk.A16("should_override_camera_preview_res_to_output_video_size");
            c4mk.A1D(z6);
            boolean z7 = inspirationCameraConfiguration.A0C;
            c4mk.A16("should_override_video_res_to_preview_size");
            c4mk.A1D(z7);
            boolean z8 = inspirationCameraConfiguration.A0D;
            c4mk.A16("should_save_camera_facing");
            c4mk.A1D(z8);
            boolean z9 = inspirationCameraConfiguration.A0E;
            c4mk.A16("should_show_ar_scenes_in_background_selector");
            c4mk.A1D(z9);
            AbstractC50866Og1.A1I(c4mk, "should_show_scenes_in_background_selector", inspirationCameraConfiguration.A0F);
        }
    }

    public InspirationCameraConfiguration(C53570QOm c53570QOm) {
        this.A00 = c53570QOm.A00;
        this.A02 = c53570QOm.A02;
        this.A03 = c53570QOm.A03;
        this.A06 = c53570QOm.A06;
        this.A07 = c53570QOm.A07;
        this.A08 = c53570QOm.A08;
        this.A09 = c53570QOm.A09;
        this.A0A = c53570QOm.A0A;
        this.A01 = c53570QOm.A01;
        this.A04 = c53570QOm.A04;
        this.A0B = c53570QOm.A0B;
        this.A0C = c53570QOm.A0C;
        this.A0D = c53570QOm.A0D;
        this.A0E = c53570QOm.A0E;
        this.A0F = c53570QOm.A0F;
        this.A05 = Collections.unmodifiableSet(c53570QOm.A05);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static p000X.C53570QOm A00(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static void A01(C53570QOm c53570QOm, InspirationCameraConfiguration inspirationCameraConfiguration) {
        c53570QOm.A00 = inspirationCameraConfiguration.A00;
        c53570QOm.A02 = inspirationCameraConfiguration.A02;
        c53570QOm.A03 = inspirationCameraConfiguration.A03;
        c53570QOm.A06 = inspirationCameraConfiguration.A06;
        c53570QOm.A07 = inspirationCameraConfiguration.A07;
        c53570QOm.A08 = inspirationCameraConfiguration.A08;
        c53570QOm.A09 = inspirationCameraConfiguration.A09;
        c53570QOm.A0A = inspirationCameraConfiguration.A0A;
        c53570QOm.A01 = inspirationCameraConfiguration.A01;
    }

    @Override // p000X.InterfaceC56066RvG
    public long Ay5() {
        Long l;
        if (this.A05.contains("maxVideoUploadLengthMs")) {
            l = this.A04;
        } else {
            if (A0G == null) {
                synchronized (this) {
                    if (A0G == null) {
                        A0G = 60000L;
                    }
                }
            }
            l = A0G;
        }
        return l.longValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationCameraConfiguration) {
                InspirationCameraConfiguration inspirationCameraConfiguration = (InspirationCameraConfiguration) obj;
                if (this.A00 != inspirationCameraConfiguration.A00 || this.A02 != inspirationCameraConfiguration.A02 || this.A03 != inspirationCameraConfiguration.A03 || this.A06 != inspirationCameraConfiguration.A06 || this.A07 != inspirationCameraConfiguration.A07 || this.A08 != inspirationCameraConfiguration.A08 || this.A09 != inspirationCameraConfiguration.A09 || this.A0A != inspirationCameraConfiguration.A0A || this.A01 != inspirationCameraConfiguration.A01 || Ay5() != inspirationCameraConfiguration.Ay5() || this.A0B != inspirationCameraConfiguration.A0B || this.A0C != inspirationCameraConfiguration.A0C || this.A0D != inspirationCameraConfiguration.A0D || this.A0E != inspirationCameraConfiguration.A0E || this.A0F != inspirationCameraConfiguration.A0F) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A01((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(((((this.A00 + 31) * 31) + AbstractC165647oU.A08(this.A02)) * 31) + ECJ.A01(this.A03), this.A06), this.A07), this.A08), this.A09), this.A0A) * 31) + this.A01, Ay5()), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationCameraConfiguration{highResVideoCaptureDeviceMinYearClass=");
        sbA0k.append(this.A00);
        sbA0k.append(", initialCameraFacing=");
        sbA0k.append(this.A02);
        sbA0k.append(", initialLayoutMode=");
        sbA0k.append(this.A03);
        sbA0k.append(", isGifEnabledInCameraRoll=");
        sbA0k.append(this.A06);
        sbA0k.append(", isHighResVideoCaptureEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", isOneCameraSdkAllowed=");
        sbA0k.append(this.A08);
        sbA0k.append(", isPhotoCaptureSupported=");
        sbA0k.append(this.A09);
        sbA0k.append(", isVideoCaptureSupported=");
        sbA0k.append(this.A0A);
        sbA0k.append(", maxMusicDurationMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", maxVideoUploadLengthMs=");
        sbA0k.append(Ay5());
        sbA0k.append(", shouldOverrideCameraPreviewResToOutputVideoSize=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shouldOverrideVideoResToPreviewSize=");
        sbA0k.append(this.A0C);
        sbA0k.append(", shouldSaveCameraFacing=");
        sbA0k.append(this.A0D);
        sbA0k.append(", shouldShowArScenesInBackgroundSelector=");
        sbA0k.append(this.A0E);
        sbA0k.append(", shouldShowScenesInBackgroundSelector=");
        return AbstractC165647oU.A0c(sbA0k, this.A0F);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A0x(parcel, this.A02);
        C18P.A0x(parcel, this.A03);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A01);
        C18P.A0z(parcel, this.A04);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
