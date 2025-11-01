package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.Kpn */
/* loaded from: classes8.dex */
public final class C44051Kpn extends C0RQ implements C08Q {
    public final /* synthetic */ boolean $isStickerCreation;
    public final /* synthetic */ InterfaceC44260Kth $permissionState;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ IQX this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44051Kpn(C479229a c479229a, InterfaceC44260Kth interfaceC44260Kth, IQX iqx, boolean z) {
        super(4);
        this.this$0 = iqx;
        this.$this_render = c479229a;
        this.$isStickerCreation = z;
        this.$permissionState = interfaceC44260Kth;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
        C41744Jmp c41744Jmp = (C41744Jmp) obj2;
        int iA01 = AnonymousClass001.A01(obj3);
        int iA012 = AnonymousClass001.A01(obj4);
        boolean zA0U = C24750yX.A0U(imagineGeneratedMedia, c41744Jmp);
        IQX iqx = this.this$0;
        IQX.A05(this.$this_render, this.$permissionState, iqx, imagineGeneratedMedia, c41744Jmp, C43598Ki3.A00, iqx.A09, 8388659, zA0U ? 1 : 0, zA0U ? 1 : 0, iA01, iA012, zA0U, zA0U, !this.$isStickerCreation);
        return C0Es.A00;
    }
}
