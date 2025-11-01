package p000X;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.confirmsendmessage.ConfirmSendMessageFragment;
import com.facebook.xapp.messaging.composer.sticker.maker.event.StickerMakerMaybeConvertAndSendEvent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class A2h {
    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, Sticker sticker, C137236bs c137236bs) {
        C206529qs c206529qs = (C206529qs) AbstractC272018e.A05(69393);
        C118365ha c118365ha = new C118365ha();
        c118365ha.A0A = AbstractC93744aC.A0j();
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A0K = false;
        c130776Dg.A0C = C0RG.A01;
        c130776Dg.A0F = "image/webp";
        c130776Dg.A01(String.valueOf(sticker.A07));
        String str = sticker.A0D;
        c130776Dg.A0E = str;
        c118365ha.A00 = AbstractC93734aB.A0y(new Photo(c130776Dg));
        c118365ha.A01(C5WU.A00, new StickerPackMetadata(false, null, null, "930215145186465", str, null, false));
        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
        anonymousClass813.A03(C18M.A00(174));
        anonymousClass813.A04(AbstractC147366u7.A00(C0RG.A03));
        String str2 = c118365ha.A0A;
        anonymousClass813.A01(str2 != null ? str2.hashCode() : 0);
        String str3 = c118365ha.A0A;
        anonymousClass813.A02(str3 != null ? AbstractC18180ln.A0g(str3) : null);
        AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
        AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c118365ha, AbstractC147366u7.A00(C0RG.A00), null));
        C24750yX.A0G(threadKey, 1);
        PrivacyContext privacyContext = c206529qs.A00;
        String str4 = sticker.A0F;
        long j = threadKey.A12() ? -1L : threadKey.A11() ? -2L : 0L;
        Object[] objArr = new Object[56];
        Long lA0Z = C18O.A0Z();
        Integer numA11 = AbstractC165607oQ.A11();
        System.arraycopy(new Object[]{22, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 1, "", 0, lA0Z, (byte) 0, 1L, 24, lA0Z, (byte) 0, null, 24, lA0Z, (byte) 0, null, 24, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{str4, numA11, lA0Z, (byte) 1, str, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, 0, lA0Z, (byte) 1, 17L, 0, lA0Z, (byte) 0, 3L, 22, lA0Z, (byte) 0, null, 0, lA0Z}, 0, objArr, 27, 27);
        System.arraycopy(new Object[]{(byte) 0, Long.valueOf(j)}, 0, objArr, 54, 2);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 14, objArr, AbstractC204789ng.A00);
        ((N0N) C273318u.A05(c137236bs.A00, 131906)).A00(fbUserSession, sticker, null);
    }

    public static final void A01(FbUserSession fbUserSession, ThreadKey threadKey, Sticker sticker, C137236bs c137236bs, InterfaceC90084Ig interfaceC90084Ig, boolean z) {
        C0X0 c0x0BjJ;
        Uri uri = sticker.A07;
        if (interfaceC90084Ig == null || (c0x0BjJ = interfaceC90084Ig.BjJ()) == null || uri == null) {
            return;
        }
        if (z) {
            A00(fbUserSession, threadKey, sticker, c137236bs);
            return;
        }
        ConfirmSendMessageFragment confirmSendMessageFragment = new ConfirmSendMessageFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(TraceFieldType.Uri, new OpaqueParcelable(uri));
        confirmSendMessageFragment.setArguments(bundleA0G);
        if (c0x0BjJ.A1S() || c0x0BjJ.A0B) {
            return;
        }
        String strA00 = AbstractC22351AkC.A00(498);
        confirmSendMessageFragment.A0t(c0x0BjJ, strA00);
        AbstractC12000Wq.A01(confirmSendMessageFragment, strA00, new E49(22, c137236bs, sticker, threadKey, fbUserSession));
    }

    @NeverInline
    public static final void A02(C137236bs c137236bs, StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent) {
        InputContentInfoCompat inputContentInfoCompat = stickerMakerMaybeConvertAndSendEvent.A01;
        int i = stickerMakerMaybeConvertAndSendEvent.A00;
        C24750yX.A0G(inputContentInfoCompat, 2);
        C76F c76f = new C76F();
        c76f.A02 = "CommitContentComposerEventSpec";
        c76f.A01 = inputContentInfoCompat;
        c76f.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, c76f);
    }
}
