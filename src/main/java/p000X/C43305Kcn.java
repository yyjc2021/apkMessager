package p000X;

import com.facebook.avatar.stickerguide.lib.impl.StickerTypeaheadImpl;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;

/* renamed from: X.Kcn */
/* loaded from: classes8.dex */
public final class C43305Kcn extends C0M7 {

    /* renamed from: $t */
    public final int f2496$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43305Kcn(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2496$t = i;
        this.A06 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C43305Kcn) && ((C43305Kcn) obj).f2496$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2496$t;
        this.A05 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((StickerTypeaheadImpl) this.A06).A01(this);
            case 1:
                return ((CutoutStickerODMLService) this.A06).A03(null, null, this);
            case 2:
                return ((CutoutStickerODMLService) this.A06).A04(null, null, this);
            case 3:
                return ((AbstractC40252J6p) this.A06).A00(null, null, this, null, null, 0);
            case 4:
                return ((EmuFlashRepository) this.A06).A00(null, this);
            default:
                return ((ImagineEditCanvasRepository) this.A06).A03(null, null, null, this, 0);
        }
    }
}
