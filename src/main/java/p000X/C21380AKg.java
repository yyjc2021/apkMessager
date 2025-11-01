package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.stickers.generatedstickers.bottomsheet.GeneratedStickerBottomSheetDialogFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AKg */
/* loaded from: classes5.dex */
public final class C21380AKg implements InterfaceC22181AhA {
    public final C62082rd A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C4H5 A03;
    public final InterfaceC90084Ig A04;

    @NeverInline
    public C21380AKg(C62082rd c62082rd, ThreadKey threadKey, C4H5 c4h5, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0J(1, c4h5, interfaceC90084Ig, threadKey, c62082rd);
        this.A03 = c4h5;
        this.A04 = interfaceC90084Ig;
        this.A02 = threadKey;
        this.A00 = c62082rd;
        this.A01 = C273518x.A00(68452);
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132017772;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        boolean zA06;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
        if (stickerPackMetadataA0g == null || (str = stickerPackMetadataA0g.A05) == null || !(interfaceC164647mX instanceof C113935Wc) || !AbstractC188278uD.A00(str)) {
            return false;
        }
        Capabilities capabilities = c131016Ek.A01.A00;
        ThreadKey threadKey = this.A02;
        if (threadKey.A15()) {
            zA06 = ((C146606sq) C273418w.A0D(this.A01)).A08(capabilities);
        } else {
            if (!threadKey.A1T()) {
                return false;
            }
            zA06 = ((C146606sq) C273418w.A0D(this.A01)).A06(threadKey, capabilities);
        }
        return zA06;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        C113935Wc c113935Wc;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        C9IP c9ip = (C9IP) interfaceC164647mXA0f.B09(C1296268n.A00);
        String str = c9ip != null ? c9ip.A00 : null;
        C0X0 c0x0BjJ = this.A04.BjJ();
        if (c0x0BjJ == null || !(interfaceC164647mXA0f instanceof C113935Wc) || (c113935Wc = (C113935Wc) interfaceC164647mXA0f) == null) {
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        String str2 = c113935Wc.A03;
        C24750yX.A0G(str2, 0);
        GeneratedStickerBottomSheetDialogFragment generatedStickerBottomSheetDialogFragment = new GeneratedStickerBottomSheetDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("STICKER_ID", str2);
        bundleA0G.putString("PROMPT", str);
        generatedStickerBottomSheetDialogFragment.setArguments(bundleA0G);
        generatedStickerBottomSheetDialogFragment.A00 = new C21303AGj(c0x0BjJ, this);
        generatedStickerBottomSheetDialogFragment.A1H(c0x0BjJ, "GeneratedStickerMessageClickHandler", true);
    }
}
