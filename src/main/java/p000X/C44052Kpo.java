package p000X;

import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kpo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44052Kpo extends C0RQ implements C08Q {
    public final /* synthetic */ InterfaceC44260Kth $permissionState;
    public final /* synthetic */ C2H4 $this_Column;
    public final /* synthetic */ C40960JZp $uiState;
    public final /* synthetic */ C38424IKv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44052Kpo(C2H4 c2h4, InterfaceC44260Kth interfaceC44260Kth, C38424IKv c38424IKv, C40960JZp c40960JZp) {
        super(4);
        this.this$0 = c38424IKv;
        this.$this_Column = c2h4;
        this.$permissionState = interfaceC44260Kth;
        this.$uiState = c40960JZp;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C39504Iq7 c39504Iq7;
        C41754Jmz c41754Jmz;
        ImagineGeneratedMedia imagineGeneratedMedia;
        JWN jwn = (JWN) obj;
        C41744Jmp c41744Jmp = (C41744Jmp) obj2;
        int iA01 = AnonymousClass001.A01(obj3);
        Function0 function0 = (Function0) obj4;
        C24750yX.A0G(jwn, 0);
        C18P.A1J(c41744Jmp, function0);
        if ((jwn instanceof C39504Iq7) && (c39504Iq7 = (C39504Iq7) jwn) != null && (c41754Jmz = c39504Iq7.A01) != null && (imagineGeneratedMedia = c41754Jmz.A01) != null) {
            C41805Jnw c41805Jnw = this.this$0.A01.A02;
            C41803Jns c41803Jns = c41805Jnw.A02;
            ImagineCreateParams imagineCreateParams = c41805Jnw.A01;
            c41803Jns.A05(EnumC40067Izh.CREATE, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
            boolean zA1P = AnonymousClass001.A1P(iA01 & 112, 48);
            int i = -AbstractC165637oT.A05(this.$this_Column, (iA01 & 7) == 5 ? 2 : 4);
            C2H4 c2h4 = this.$this_Column;
            int iA05 = zA1P ? -AbstractC165637oT.A05(c2h4, 16.0d) : AbstractC165637oT.A05(c2h4, 8.0d);
            C41681s6 c41681s6 = this.$this_Column.A00;
            C38424IKv c38424IKv = this.this$0;
            C43753Kkb c43753KkbA00 = C43753Kkb.A00(c38424IKv, imagineGeneratedMedia, 31);
            C37457Hr2 c37457Hr2 = c38424IKv.A01;
            if (!c37457Hr2.A07.A0U || !AbstractC22353AkE.A1Z(imagineGeneratedMedia.A08) || (imagineGeneratedMedia.A01.A00() && !C42031JuB.A03(c37457Hr2.A01))) {
                c43753KkbA00 = null;
            }
            InterfaceC44260Kth interfaceC44260Kth = this.$permissionState;
            C38424IKv c38424IKv2 = this.this$0;
            AbstractC36487HVf.A00(c41681s6, c41744Jmp, null, null, null, C43753Kkb.A00(c38424IKv2, imagineGeneratedMedia, 32), C43753Kkb.A00(c38424IKv2, imagineGeneratedMedia, 33), this.$uiState.A0A ? C43764Kkm.A00(interfaceC44260Kth, imagineGeneratedMedia, c38424IKv2, 11) : null, c43753KkbA00, null, null, function0, 0.0f, i, iA05, iA01, false);
        }
        return C0Es.A00;
    }
}
