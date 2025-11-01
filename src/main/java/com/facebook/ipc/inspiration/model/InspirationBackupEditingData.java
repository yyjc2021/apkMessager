package com.facebook.ipc.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationEffectsModel;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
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
import p000X.C53559QOa;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationBackupEditingData implements Parcelable {
    public static volatile InspirationDoodleParams A09;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(78);
    public InspirationEffectWithSource A00;
    public InspirationEffectsModel A01;
    public InspirationVideoEditingData A02;
    public InspirationDoodleParams A03;
    public InspirationZoomCropParams A04;
    public ImmutableList A05;
    public Boolean A06;
    public String A07;
    public Set A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0018 A[Catch: Exception -> 0x00b9, TryCatch #0 {Exception -> 0x00b9, blocks: (B:47:0x0005, B:49:0x000d, B:50:0x0015, B:51:0x0018, B:55:0x0025, B:57:0x002d, B:58:0x0034, B:60:0x003c, B:61:0x004a, B:63:0x0052, B:64:0x0059, B:66:0x0061, B:67:0x0068, B:69:0x0070, B:70:0x007b, B:72:0x0083, B:73:0x008f, B:75:0x0097, B:76:0x009f, B:78:0x00a7, B:52:0x001b), top: B:84:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53559QOa c53559QOa = new C53559QOa();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2118039208:
                                if (!strA0q.equals("inspiration_effects_params")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53559QOa.A01 = (InspirationEffectsModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectsModel.class);
                                    break;
                                }
                            case -1123147783:
                                if (strA0q.equals("applied_postcapture_inspiration_model")) {
                                    c53559QOa.A00 = AbstractC50866Og1.A0M(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1122219305:
                                if (strA0q.equals("inspiration_doodle_params")) {
                                    c53559QOa.A00((InspirationDoodleParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationDoodleParams.class));
                                    break;
                                }
                                break;
                            case -764561750:
                                if (strA0q.equals("inspiration_video_editing_data")) {
                                    c53559QOa.A02 = (InspirationVideoEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoEditingData.class);
                                    break;
                                }
                                break;
                            case 100237406:
                                if (strA0q.equals("inspiration_zoom_crop_params")) {
                                    c53559QOa.A04 = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 543453426:
                                if (strA0q.equals("applied_swipeable_effect_model_id")) {
                                    c53559QOa.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1100085051:
                                if (strA0q.equals("inspiration_movable_overlay_params")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class);
                                    c53559QOa.A05 = immutableListA01;
                                    C2N6.A07(immutableListA01, "inspirationMovableOverlayParams");
                                    break;
                                }
                                break;
                            case 1880711946:
                                if (strA0q.equals("is_ai_enhance_applied")) {
                                    c53559QOa.A06 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationBackupEditingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationBackupEditingData(c53559QOa);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationBackupEditingData inspirationBackupEditingData = (InspirationBackupEditingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBackupEditingData.A00, "applied_postcapture_inspiration_model");
            AbstractC39481nm.A0E(c4mk, "applied_swipeable_effect_model_id", inspirationBackupEditingData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBackupEditingData.A01(), "inspiration_doodle_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBackupEditingData.A01, "inspiration_effects_params");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_movable_overlay_params", inspirationBackupEditingData.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBackupEditingData.A02, "inspiration_video_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBackupEditingData.A04, "inspiration_zoom_crop_params");
            AbstractC39481nm.A09(c4mk, inspirationBackupEditingData.A06, "is_ai_enhance_applied");
            c4mk.A0j();
        }
    }

    public InspirationBackupEditingData(C53559QOa c53559QOa) {
        this.A00 = c53559QOa.A00;
        this.A07 = c53559QOa.A07;
        this.A03 = c53559QOa.A03;
        this.A01 = c53559QOa.A01;
        ImmutableList immutableList = c53559QOa.A05;
        C2N6.A07(immutableList, "inspirationMovableOverlayParams");
        this.A05 = immutableList;
        this.A02 = c53559QOa.A02;
        this.A04 = c53559QOa.A04;
        this.A06 = c53559QOa.A06;
        this.A08 = Collections.unmodifiableSet(c53559QOa.A08);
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
    public static p000X.C53559QOa A00(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v0 ??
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

    public InspirationDoodleParams A01() {
        if (this.A08.contains("inspirationDoodleParams")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = new InspirationDoodleParams(null, null, null, "", AnonymousClass001.A0x());
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationBackupEditingData) {
                InspirationBackupEditingData inspirationBackupEditingData = (InspirationBackupEditingData) obj;
                if (!C24750yX.areEqual(this.A00, inspirationBackupEditingData.A00) || !C24750yX.areEqual(this.A07, inspirationBackupEditingData.A07) || !C24750yX.areEqual(A01(), inspirationBackupEditingData.A01()) || !C24750yX.areEqual(this.A01, inspirationBackupEditingData.A01) || !C24750yX.areEqual(this.A05, inspirationBackupEditingData.A05) || !C24750yX.areEqual(this.A02, inspirationBackupEditingData.A02) || !C24750yX.areEqual(this.A04, inspirationBackupEditingData.A04) || !C24750yX.areEqual(this.A06, inspirationBackupEditingData.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(A01(), C2N6.A04(this.A07, C2N6.A03(this.A00))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationEffectWithSource inspirationEffectWithSource = this.A00;
        if (inspirationEffectWithSource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffectWithSource.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A07);
        InspirationDoodleParams inspirationDoodleParams = this.A03;
        if (inspirationDoodleParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationDoodleParams.writeToParcel(parcel, i);
        }
        InspirationEffectsModel inspirationEffectsModel = this.A01;
        if (inspirationEffectsModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffectsModel.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A05);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a, i);
        }
        InspirationVideoEditingData inspirationVideoEditingData = this.A02;
        if (inspirationVideoEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationVideoEditingData.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A0y(parcel, this.A04, i);
        AbstractC93764aE.A0o(parcel, this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
