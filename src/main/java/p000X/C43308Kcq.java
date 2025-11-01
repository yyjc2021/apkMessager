package p000X;

import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;
import com.meta.metaai.promptsheet.service.PromptSheetAINetworkService;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import com.meta.metaai.shared.nux.service.MetaAINuxNetworkService;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.voicecard.bizagent.service.MetaAiBizAgentNetworkService;
import com.meta.metaai.voicecard.conversationstarters.impl.data.MetaAiConversationStartersRepository;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import com.meta.wearable.warp.core.api.transport.acdc.Device;

/* renamed from: X.Kcq */
/* loaded from: classes8.dex */
public final class C43308Kcq extends C0M7 {

    /* renamed from: $t */
    public final int f2499$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43308Kcq(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2499$t = i;
        this.A02 = obj;
    }

    public static Object A00(C4JT c4jt, InterfaceC89604Fx interfaceC89604Fx, C43308Kcq c43308Kcq) {
        c43308Kcq.A00 = 1;
        return AbstractC41827JoK.A01(c4jt, interfaceC89604Fx, c43308Kcq);
    }

    public static Object A01(C4JT c4jt, InterfaceC89604Fx interfaceC89604Fx, C43308Kcq c43308Kcq) {
        interfaceC89604Fx.setMaxToleratedCacheAgeMs(0L);
        c43308Kcq.A00 = 1;
        return AbstractC41827JoK.A01(c4jt, interfaceC89604Fx, c43308Kcq);
    }

    public static C43308Kcq A02(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C43308Kcq(obj, interfaceC09350Kg, i);
    }

    public static void A03(C43308Kcq c43308Kcq) {
        c43308Kcq.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A04(int i, Object obj) {
        return (obj instanceof C43308Kcq) && ((C43308Kcq) obj).f2499$t == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:387:0x0290, code lost:
    
        if (r1 != null) goto L388;
     */
    /* JADX WARN: Removed duplicated region for block: B:375:0x025e  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C43308Kcq c43308KcqA02;
        JGU jgu;
        Object objA01;
        C43308Kcq c43308KcqA022;
        C43308Kcq c43308KcqA023;
        C43308Kcq c43308KcqA024;
        C43308Kcq c43308KcqA025;
        C43308Kcq c43308KcqA026;
        C43308Kcq c43308KcqA027;
        C43308Kcq c43308KcqA028;
        Object obj3;
        int i = this.f2499$t;
        this.A01 = obj;
        switch (i) {
            case 0:
                A03(this);
                return ((MEmuNetworkService) this.A02).A02(null, this);
            case 1:
                A03(this);
                return ((MEmuNetworkService) this.A02).A05(null, this);
            case 2:
                A03(this);
                return ((ImagineCanvasNetworkService) this.A02).A03(null, null, this);
            case 3:
                A03(this);
                return ((ImagineCanvasNetworkService) this.A02).A02(null, null, this);
            case 4:
                A03(this);
                return ((ImagineCanvasNetworkService) this.A02).A00(null, this);
            case 5:
                A03(this);
                return ((ImagineNetworkService) this.A02).A0D(null, this);
            case 6:
                A03(this);
                return ((ImagineNetworkService) this.A02).A04(0, this);
            case 7:
                A03(this);
                return ((ImagineNetworkService) this.A02).A0A(null, null, this);
            case 8:
                A03(this);
                return ((ImagineNetworkService) this.A02).A0E(null, this);
            case 9:
                A03(this);
                return ((ImagineNetworkService) this.A02).A05(null, this);
            case 10:
                A03(this);
                return ((ImagineSharedNetworkService) this.A02).A01(null, this, 0);
            case 11:
                A03(this);
                return ((ImagineSharedNetworkService) this.A02).A00(null, null, this);
            case 12:
                A03(this);
                return ((ImagineVideoRepository) this.A02).A06(this);
            case 13:
                A03(this);
                return ((ImagineVideoRepository) this.A02).A03(null, null, null, null, null, null, this, false);
            case 14:
                A03(this);
                return ((ImagineVideoRepository) this.A02).A05(null, this, false);
            case 15:
                A03(this);
                return ((PeopleSummaryRepository) this.A02).A00(null, this, 0, 0L);
            case 16:
                A03(this);
                return ((PromptSheetAINetworkService) this.A02).A00(null, this);
            case 17:
                A03(this);
                return ((FeedbackRepository) this.A02).A00(null, null, null, null, null, this);
            case 18:
                A03(this);
                return ((MetaAIFeedbackNetworkService) this.A02).A00(null, null, null, null, null, null, this);
            case 19:
                A03(this);
                return ((MetaAINuxRepository) this.A02).A03(null, this);
            case 20:
                A03(this);
                return ((MetaAINuxNetworkService) this.A02).A01(null, this);
            case 21:
                A03(this);
                return ((MetaAINuxNetworkService) this.A02).A02(null, this);
            case 22:
                A03(this);
                return ((TaskRepository) this.A02).A04(null, null, this);
            case 23:
                A03(this);
                return ((TaskRepository) this.A02).A08(null, this);
            case 24:
                A03(this);
                return ((TaskRepository) this.A02).A05(null, this);
            case 25:
                A03(this);
                return ((TaskRepository) this.A02).A02(null, null, null, null, this);
            case 26:
                A03(this);
                return ((TaskRepository) this.A02).A03(null, null, this);
            case 27:
                A03(this);
                return ((TaskRepository) this.A02).A09(null, this);
            case 28:
                int i2 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i2;
                Object obj4 = this.A02;
                obj2 = null;
                if (A04(28, this)) {
                    c43308KcqA02 = this;
                    this.A00 = i2 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA02 = A02(obj4, this, 28);
                }
                Object obj5 = c43308KcqA02.A01;
                int i3 = c43308KcqA02.A00;
                if (i3 == 0) {
                    C0AX.A01(obj5);
                    AbstractC40508JHb.A00();
                    throw AnonymousClass001.A0R("getCadence");
                }
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj5);
                jgu = (JGU) obj5;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                break;
            case 29:
                int i4 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i4;
                Object obj6 = this.A02;
                if (A04(29, this)) {
                    c43308KcqA022 = this;
                    this.A00 = i4 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA022 = A02(obj6, this, 29);
                }
                Object obj7 = c43308KcqA022.A01;
                int i5 = c43308KcqA022.A00;
                if (i5 == 0) {
                    C0AX.A01(obj7);
                    AbstractC40509JHc.A00();
                    throw AnonymousClass001.A0R("getTaskIds");
                }
                if (i5 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj7);
                jgu = (JGU) obj7;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                if (objA01 == null) {
                    obj2 = null;
                    return C39433Iox.A00(obj2);
                }
                return AbstractC36435HSq.A18(objA01);
            case 30:
                int i6 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i6;
                Object obj8 = this.A02;
                if (A04(30, this)) {
                    c43308KcqA023 = this;
                    this.A00 = i6 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA023 = A02(obj8, this, 30);
                }
                Object obj9 = c43308KcqA023.A01;
                int i7 = c43308KcqA023.A00;
                if (i7 == 0) {
                    C0AX.A01(obj9);
                    AbstractC40510JHd.A00();
                    throw AnonymousClass001.A0R("getCadence");
                }
                if (i7 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj9);
                jgu = (JGU) obj9;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                if (objA01 == null) {
                }
                return AbstractC36435HSq.A18(objA01);
            case 31:
                int i8 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i8;
                Object obj10 = this.A02;
                if (A04(31, this)) {
                    c43308KcqA024 = this;
                    this.A00 = i8 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA024 = A02(obj10, this, 31);
                }
                Object obj11 = c43308KcqA024.A01;
                int i9 = c43308KcqA024.A00;
                if (i9 == 0) {
                    C0AX.A01(obj11);
                    AbstractC40511JHe.A00();
                    throw AnonymousClass001.A0R("getThreadId");
                }
                if (i9 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj11);
                jgu = (JGU) obj11;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                if (objA01 == null) {
                }
                return AbstractC36435HSq.A18(objA01);
            case 32:
                int i10 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i10;
                Object obj12 = this.A02;
                if (A04(32, this)) {
                    c43308KcqA025 = this;
                    this.A00 = i10 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA025 = A02(obj12, this, 32);
                }
                Object obj13 = c43308KcqA025.A01;
                int i11 = c43308KcqA025.A00;
                if (i11 == 0) {
                    C0AX.A01(obj13);
                    AbstractC40512JHf.A00();
                    throw AnonymousClass001.A0R("getTaskId");
                }
                if (i11 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj13);
                jgu = (JGU) obj13;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                if (objA01 == null) {
                }
                return AbstractC36435HSq.A18(objA01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                int i12 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i12;
                Object obj14 = this.A02;
                if (A04(33, this)) {
                    c43308KcqA026 = this;
                    this.A00 = i12 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA026 = A02(obj14, this, 33);
                }
                Object obj15 = c43308KcqA026.A01;
                int i13 = c43308KcqA026.A00;
                if (i13 == 0) {
                    C0AX.A01(obj15);
                    AbstractC40514JHh.A00();
                    throw AnonymousClass001.A0R("getThreadId");
                }
                if (i13 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj15);
                jgu = (JGU) obj15;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                if (objA01 == null) {
                }
                return AbstractC36435HSq.A18(objA01);
            case 34:
                int i14 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i14;
                Object obj16 = this.A02;
                if (A04(34, this)) {
                    c43308KcqA027 = this;
                    this.A00 = i14 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA027 = A02(obj16, this, 34);
                }
                Object obj17 = c43308KcqA027.A01;
                int i15 = c43308KcqA027.A00;
                if (i15 == 0) {
                    C0AX.A01(obj17);
                    AbstractC40513JHg.A00();
                    throw AnonymousClass001.A0R("getMessage");
                }
                if (i15 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj17);
                jgu = (JGU) obj17;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj2 = ((C39433Iox) jgu).A00;
                    return C39433Iox.A00(obj2);
                }
                objA01 = JGU.A01(jgu);
                if (objA01 == null) {
                }
                return AbstractC36435HSq.A18(objA01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                int i16 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i16;
                Object obj18 = this.A02;
                if (A04(35, this)) {
                    c43308KcqA028 = this;
                    this.A00 = i16 - Integer.MIN_VALUE;
                } else {
                    c43308KcqA028 = A02(obj18, this, 35);
                }
                Object obj19 = c43308KcqA028.A01;
                int i17 = c43308KcqA028.A00;
                if (i17 == 0) {
                    C0AX.A01(obj19);
                    AbstractC40515JHi.A00();
                    throw AnonymousClass001.A0R("getTaskIds");
                }
                if (i17 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj19);
                JGU jgu2 = (JGU) obj19;
                if (jgu2 instanceof C25860CHg) {
                    Object objA012 = JGU.A01(jgu2);
                    if (objA012 != null) {
                        return AbstractC36435HSq.A18(objA012);
                    }
                    obj3 = null;
                } else {
                    if (!(jgu2 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    obj3 = ((C39433Iox) jgu2).A00;
                }
                return C39433Iox.A00(obj3);
            case 36:
                A03(this);
                return ((MetaAiBizAgentNetworkService) this.A02).A00(null, null, this, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A03(this);
                return ((MetaAiConversationStartersRepository) this.A02).A00(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A03(this);
                return ((WriteSuggestionsRepository) this.A02).A04(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A03(this);
                return ((WriteWithAINetworkService) this.A02).A05(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A03(this);
                return ((WriteWithAINetworkService) this.A02).A03(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A03(this);
                throw AnonymousClass001.A0R("createCredential");
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A03(this);
                throw AnonymousClass001.A0R("getCredential");
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A03(this);
                return MfaPlatformCredentialManager.A00((MfaPlatformCredentialManager) this.A02, null, this);
            default:
                A03(this);
                return ((Device) this.A02).A0I(this);
        }
    }
}
