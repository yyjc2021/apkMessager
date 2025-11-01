package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.generatedsticker.bottomsheet.GeneratedStickerBottomSheetDialogFragment;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* renamed from: X.7tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168257tv implements InterfaceC22181AhA {
    public final C4H5 A00;
    public final C62082rd A01;
    public final ThreadKey A02;
    public final InterfaceC90084Ig A03;

    public C168257tv(C62082rd c62082rd, ThreadKey threadKey, C4H5 c4h5, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(c4h5, 1);
        C24750yX.A0G(interfaceC90084Ig, 2);
        C24750yX.A0G(c62082rd, 4);
        this.A00 = c4h5;
        this.A03 = interfaceC90084Ig;
        this.A02 = threadKey;
        this.A01 = c62082rd;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132017773;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        C24750yX.A0G(interfaceC21908AcS, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WU.A00);
        if (stickerPackMetadata == null || (str = stickerPackMetadata.A05) == null || AbstractC18130li.A0Q(str) || !AbstractC188278uD.A00(str)) {
            return false;
        }
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319566305902007L) || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319566306688444L);
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        C9IP c9ip = (C9IP) interfaceC164647mXA0f.B09(C1296268n.A00);
        String str = c9ip != null ? c9ip.A00 : null;
        String str2 = ((C6EA) interfaceC164647mXA0f).A00.A0G;
        C24750yX.A0C(str2);
        C0X0 c0x0BjJ = this.A03.BjJ();
        if (c0x0BjJ != null) {
            ThreadKey threadKey = this.A02;
            GeneratedStickerBottomSheetDialogFragment generatedStickerBottomSheetDialogFragment = new GeneratedStickerBottomSheetDialogFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("URI", str2);
            bundleA0G.putString("PROMPT", str);
            bundleA0G.putParcelable("THREAD_KEY", new OpaqueParcelable(threadKey));
            generatedStickerBottomSheetDialogFragment.setArguments(bundleA0G);
            generatedStickerBottomSheetDialogFragment.A0x(c0x0BjJ, "GeneratedStickerBottomSheetDialogFragment");
            LifecycleOwner viewLifecycleOwner = this.A01.getViewLifecycleOwner();
            c0x0BjJ.A1M(new C21095A8c(interfaceC21908AcS, this), viewLifecycleOwner, "open_sticker_search_tab_request");
            c0x0BjJ.A1M(new C187918sn(this, 5), viewLifecycleOwner, AbstractC22351AkC.A00(187));
        }
    }
}
