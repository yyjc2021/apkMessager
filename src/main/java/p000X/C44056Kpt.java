package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kpt */
/* loaded from: classes8.dex */
public final class C44056Kpt extends C0RQ implements C08S {
    public final /* synthetic */ InterfaceC44260Kth $permissionState;
    public final /* synthetic */ C2H4 $this_Column;
    public final /* synthetic */ C38426IKx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44056Kpt(C2H4 c2h4, InterfaceC44260Kth interfaceC44260Kth, C38426IKx c38426IKx) {
        super(6);
        this.this$0 = c38426IKx;
        this.$this_Column = c2h4;
        this.$permissionState = interfaceC44260Kth;
    }

    @Override // p000X.C08S
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
        C41744Jmp c41744Jmp = (C41744Jmp) obj2;
        AbstractC22352AkD.A1P(obj3);
        Function0 function0 = (Function0) obj4;
        AbstractC22352AkD.A1P(obj5);
        AbstractC22352AkD.A1P(obj6);
        C24750yX.A0G(imagineGeneratedMedia, 0);
        C18P.A1J(c41744Jmp, function0);
        C41854JqZ.A00(this.this$0.A01.A03, "topical_result_long_press");
        C41681s6 c41681s6 = this.$this_Column.A00;
        C38426IKx c38426IKx = this.this$0;
        C43753Kkb c43753KkbA00 = C43753Kkb.A00(c38426IKx, imagineGeneratedMedia, 37);
        C37447Hqo c37447Hqo = c38426IKx.A01;
        if (!c37447Hqo.A07.A0U || !AbstractC22353AkE.A1Z(imagineGeneratedMedia.A08) || (imagineGeneratedMedia.A01.A00() && !C42031JuB.A03(c37447Hqo.A01))) {
            c43753KkbA00 = null;
        }
        C38426IKx c38426IKx2 = this.this$0;
        AbstractC36487HVf.A00(c41681s6, c41744Jmp, null, null, null, C43753Kkb.A00(c38426IKx2, imagineGeneratedMedia, 38), C43753Kkb.A00(c38426IKx2, imagineGeneratedMedia, 39), C43764Kkm.A00(this.$permissionState, imagineGeneratedMedia, c38426IKx2, 12), c43753KkbA00, C43753Kkb.A00(c38426IKx2, imagineGeneratedMedia, 40), null, function0, 0.0f, 0, 0, 8388659, false);
        return C0Es.A00;
    }
}
