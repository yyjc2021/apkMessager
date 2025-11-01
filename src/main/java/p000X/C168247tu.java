package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.sticker.cutout.bottomsheet.CutoutStickerBottomSheetDialogFragment;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* renamed from: X.7tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168247tu implements InterfaceC22181AhA {
    public final ThreadKey A00;
    public final C146676sx A01;
    public final C146646su A02;
    public final InterfaceC90084Ig A03;

    public C168247tu(ThreadKey threadKey, C146676sx c146676sx, C146646su c146646su, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(interfaceC90084Ig, 1);
        this.A03 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A01 = c146676sx;
        this.A02 = c146646su;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132017771;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C146646su c146646su = this.A02;
        if (c146646su != null) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            if (c146646su.A02(this.A00, c131016Ek.A01.A00)) {
                InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
                if (stickerPackMetadata != null && (str = stickerPackMetadata.A05) != null && (interfaceC164647mX instanceof C6EA) && (str.equals("930215145186465") || str.equals("1107390527603029"))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) throws Resources.NotFoundException {
        C6EA c6ea;
        C0X0 c0x0BjJ;
        String string;
        AbstractC93754aD.A1K(context, interfaceC21908AcS);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!(interfaceC164647mX instanceof C6EA) || (c6ea = (C6EA) interfaceC164647mX) == null || (c0x0BjJ = this.A03.BjJ()) == null) {
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22462Am2 c22462Am2 = new C22462Am2(this, 36);
        String str = c6ea.A00.A0G;
        C24750yX.A0C(str);
        if (c6ea.A0F) {
            string = context.getResources().getString(2132021299);
        } else {
            C5W0 c5w0 = c6ea.A05;
            string = c5w0.A08;
            if (string == null) {
                string = c5w0.A07;
                C24750yX.A0C(string);
            }
        }
        C24750yX.A0F(string);
        C24750yX.A0G(string, 3);
        CutoutStickerBottomSheetDialogFragment cutoutStickerBottomSheetDialogFragment = new CutoutStickerBottomSheetDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("URI", str);
        bundleA0G.putString("AUTHOR_NAME", string);
        cutoutStickerBottomSheetDialogFragment.setArguments(bundleA0G);
        cutoutStickerBottomSheetDialogFragment.A00 = c22462Am2;
        cutoutStickerBottomSheetDialogFragment.A0x(c0x0BjJ, "CutoutStickerBottomSheetDialogFragment");
    }
}
