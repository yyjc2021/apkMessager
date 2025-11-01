package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AKe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21378AKe implements InterfaceC22181AhA {
    public final C4H5 A00;

    @NeverInline
    public C21378AKe(C4H5 c4h5) {
        C24750yX.A0G(c4h5, 1);
        this.A00 = c4h5;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132017781;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C113935Wc c113935Wc;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
        if (!(interfaceC164647mXA0f instanceof C113935Wc) || (c113935Wc = (C113935Wc) interfaceC164647mXA0f) == null) {
            return false;
        }
        StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mXA0f);
        return (C5x9.A03(c113935Wc.A03) || C24750yX.areEqual(stickerPackMetadataA0g != null ? stickerPackMetadataA0g.A05 : null, "2191329907595522")) ? false : true;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        C113935Wc c113935Wc;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        if (!(interfaceC164647mXA0f instanceof C113935Wc) || (c113935Wc = (C113935Wc) interfaceC164647mXA0f) == null) {
            return;
        }
        this.A00.ARf(new OpenToStickerPackEvent(null, null, c113935Wc.A03, null));
    }
}
