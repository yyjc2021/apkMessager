package p000X;

import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.promptsheet.creation.impl.data.PromptSheetAIRepository;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.voicecard.conversationstarters.service.MetaAiConversationStartersNetworkService;

/* renamed from: X.Kco */
/* loaded from: classes8.dex */
public final class C43306Kco extends C0M7 {

    /* renamed from: $t */
    public final int f2497$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43306Kco(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2497$t = i;
        this.A03 = obj;
    }

    public static Object A00(Object obj, C43306Kco c43306Kco, InterfaceC17470kT interfaceC17470kT, int i) {
        c43306Kco.A00 = i;
        return interfaceC17470kT.emit(obj, c43306Kco);
    }

    public static C43306Kco A01(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C43306Kco(obj, interfaceC09350Kg, i);
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof C43306Kco) && ((C43306Kco) obj).f2497$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2497$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((MEmuDataRepository) this.A03).A04(null, null, null, null, this, false, false);
            case 1:
                return ((MEmuNetworkService) this.A03).A04(null, null, null, null, this, null, false);
            case 2:
            case 3:
            case 4:
                return ((HT9) this.A03).emit(null, this);
            case 5:
            case 6:
            case 7:
            case 15:
                return ((C43256Kbj) this.A03).emit(null, this);
            case 8:
                return ((ImagineEditCanvasNetworkService) this.A03).A04(null, null, this);
            case 9:
            case 10:
            case 19:
            case 20:
            case 21:
            case 23:
            case 24:
            case 25:
            case 29:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return ((C43261Kbq) this.A03).emit(null, this);
            case 11:
                return ((ImagineEditCanvasNetworkService) this.A03).A02(null, null, null, this);
            case 12:
                return ((ImagineNetworkService) this.A03).A0C(null, null, this, false, false);
            case 13:
            case 14:
            case 27:
            case 28:
                return ((C43258Kbm) this.A03).emit(null, this);
            case 16:
            case 17:
                return ((C43257Kbk) this.A03).emit(null, this);
            case 18:
                return ((ImagineNetworkService) this.A03).A07(null, null, null, this);
            case 22:
                return ((C43258Kbm) this.A03).A00(null, this);
            case 26:
                return ((PromptSheetAIRepository) this.A03).A00(null, this);
            case 30:
                return DeterministicThreadAIAskMetaAiViewModel.A00((DeterministicThreadAIAskMetaAiViewModel) this.A03, this);
            case 31:
                return DeterministicThreadAIViewModel.A01((DeterministicThreadAIViewModel) this.A03, this);
            case 32:
                return PromptSheetAIViewModel.A01((PromptSheetAIViewModel) this.A03, null, this, null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return PromptSheetAIViewModel.A00((PromptSheetAIViewModel) this.A03, null, this);
            case 36:
                return TaskViewModel.A04((TaskViewModel) this.A03, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return TaskViewModel.A05((TaskViewModel) this.A03, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return TaskViewModel.A03(null, (TaskViewModel) this.A03, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((MetaAiConversationStartersNetworkService) this.A03).A00(null, this, 0);
            case 44:
            case 45:
            case 46:
                return ((C43260Kbp) this.A03).emit(null, this);
        }
    }
}
