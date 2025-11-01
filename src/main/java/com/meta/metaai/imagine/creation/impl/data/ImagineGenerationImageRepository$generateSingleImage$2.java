package com.meta.metaai.imagine.creation.impl.data;

import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C122715q4;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C29025Dln;
import p000X.C39433Iox;
import p000X.C39564IrE;
import p000X.C39565IrF;
import p000X.C40957JZm;
import p000X.C42000JtW;
import p000X.C43331KdY;
import p000X.C4BV;
import p000X.C4D0;
import p000X.EnumC40013Iyc;
import p000X.InterfaceC09350Kg;
import p000X.JGU;

@DebugMetadata(m488c = "com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateSingleImage$2", m489f = "ImagineGenerationImageRepository.kt", i = {0, 1}, m490l = {600, 601}, m491m = "invokeSuspend", n = {"promptSummaryRequest", "imagineResponse"}, s = {"L$0", "L$0"})
/* loaded from: classes8.dex */
public final class ImagineGenerationImageRepository$generateSingleImage$2 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $isInitialRequest;
    public final /* synthetic */ boolean $isRegeneratingImage;
    public final /* synthetic */ String $promptSubmissionEventId;
    public final /* synthetic */ C40957JZm $request;
    public final /* synthetic */ boolean $shouldLogForPerf;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImagineGenerationImageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineGenerationImageRepository$generateSingleImage$2(ImagineGenerationImageRepository imagineGenerationImageRepository, C40957JZm c40957JZm, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2, boolean z3) {
        super(2, interfaceC09350Kg);
        this.$shouldLogForPerf = z;
        this.this$0 = imagineGenerationImageRepository;
        this.$request = c40957JZm;
        this.$isRegeneratingImage = z2;
        this.$promptSubmissionEventId = str;
        this.$isInitialRequest = z3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z = this.$shouldLogForPerf;
        ImagineGenerationImageRepository$generateSingleImage$2 imagineGenerationImageRepository$generateSingleImage$2 = new ImagineGenerationImageRepository$generateSingleImage$2(this.this$0, this.$request, this.$promptSubmissionEventId, interfaceC09350Kg, z, this.$isRegeneratingImage, this.$isInitialRequest);
        imagineGenerationImageRepository$generateSingleImage$2.L$0 = obj;
        return imagineGenerationImageRepository$generateSingleImage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ImagineGenerationImageRepository$generateSingleImage$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0128  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4BV c4bvA01;
        JGU jgu;
        String strA02;
        C25860CHg c25860CHg;
        Object objAAi = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objAAi);
            C4D0 c4d0 = (C4D0) this.L$0;
            if (this.$shouldLogForPerf) {
                C42000JtW c42000JtW = this.this$0.A03;
                C42000JtW.A00(c42000JtW).markerStart(325715894);
                C42000JtW.A00(c42000JtW).markerPoint(325715894, "query_begin");
                c42000JtW.A09("entry_point", c42000JtW.A02);
                c42000JtW.A09("meta_ai_entrypoint", c42000JtW.A03);
                c42000JtW.A09("surface_session_id", c42000JtW.A04);
                c42000JtW.A09("bottom_sheet_session_id", c42000JtW.A01);
                this.this$0.A03.A09("suggested_prompt", String.valueOf(this.$request.A07));
                this.this$0.A03.A09("imagine_action", this.$isRegeneratingImage ? "regenerate" : "generate");
            }
            C29025Dln c29025Dln = new C29025Dln(this.this$0, this.$request, this.$promptSubmissionEventId, null, 3, this.$isInitialRequest);
            C0AR c0ar = C0AR.A00;
            Integer num = C0RG.A00;
            C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c29025Dln, c4d0);
            c4bvA01 = AbstractC42681u7.A01(num, c0ar, new C43331KdY(this.this$0, this.$request, null, 15), c4d0);
            this.L$0 = c4bvA01;
            this.label = 1;
            objAAi = c122715q4A01.AAi(this);
            if (objAAi == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                jgu = (JGU) this.L$0;
                C0AX.A01(objAAi);
                JGU jgu2 = (JGU) objAAi;
                PromptSummaryData promptSummaryData = ((jgu2 instanceof C25860CHg) || (c25860CHg = (C25860CHg) jgu2) == null) ? null : (PromptSummaryData) c25860CHg.A00;
                if (!(jgu instanceof C25860CHg)) {
                    if (this.$shouldLogForPerf) {
                        C42000JtW c42000JtW2 = this.this$0.A03;
                        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) ((C25860CHg) jgu).A00;
                        c42000JtW2.A09(TraceFieldType.RequestID, imagineGeneratedMedia.A0C);
                        this.this$0.A03.A09("response_id", imagineGeneratedMedia.A0D);
                    }
                    ImagineGeneratedMedia imagineGeneratedMediaA00 = (ImagineGeneratedMedia) ((C25860CHg) jgu).A00;
                    if (this.$request.A08 && promptSummaryData != null) {
                        imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(promptSummaryData, imagineGeneratedMediaA00, null, null, null, null, 4192255);
                    }
                    this.this$0.A03.A0B(imagineGeneratedMediaA00.A01 == EnumC40013Iyc.A04, imagineGeneratedMediaA00.A0C);
                    return new C39565IrF(imagineGeneratedMediaA00);
                }
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                if (this.$shouldLogForPerf) {
                    C42000JtW c42000JtW3 = this.this$0.A03;
                    ImagineError imagineError = (ImagineError) ((C39433Iox) jgu).A00;
                    C24750yX.A0G(imagineError, 0);
                    String strA01 = imagineError.A01();
                    if (strA01 == null || (strA02 = AbstractC10760Rg.A0k(imagineError.A02(), ": ", strA01)) == null) {
                        strA02 = imagineError.A02();
                    }
                    c42000JtW3.A06(strA02);
                    this.this$0.A03.A0B(false, null);
                }
                return new C39564IrE((ImagineError) ((C39433Iox) jgu).A00);
            }
            c4bvA01 = (C4BV) this.L$0;
            C0AX.A01(objAAi);
        }
        jgu = (JGU) objAAi;
        this.L$0 = jgu;
        this.label = 2;
        objAAi = c4bvA01.AAi(this);
        if (objAAi == c0ay) {
            return c0ay;
        }
        JGU jgu22 = (JGU) objAAi;
        if (jgu22 instanceof C25860CHg) {
        }
        if (!(jgu instanceof C25860CHg)) {
        }
    }
}
