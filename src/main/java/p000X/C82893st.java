package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3st */
/* loaded from: classes3.dex */
public final class C82893st {
    public final C0M4 A00 = new C271818c(32875);
    public final C0M4 A01 = new C271818c(16759);

    public static boolean A00(Message message) {
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        C6J2 c6j2;
        Enum enumA0h;
        C118275hO c118275hOA0y;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c138736efAyI = c118265hNBG0.AyI()) != null && "Video".equals(c138736efAyI.getTypeName())) {
            ImmutableList immutableListBGY = c118265hNBG0.BGY();
            if (!immutableListBGY.contains(C6GL.A0B) && !immutableListBGY.contains(C6GL.A0m) && !immutableListBGY.contains(C6GL.A1N) && (((enumA0h = c138736efAyI.A0h((c6j2 = C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), -351684304)) == null || enumA0h == c6j2 || enumA0h == C6J2.VOD_READY) && (((c118275hOA0y = c118265hNBG0.A0y()) == null || c118275hOA0y.A0x() == null) && c138736efAyI.A0t(752641086) != null && c138736efAyI.A0L(-1967793586, C119085j7.class, 537206042) != null && c138736efAyI.getIntValue(113126854) > 0 && c138736efAyI.getIntValue(-1221029593) > 0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(Message message) {
        ImmutableList immutableList = message.A10;
        if (immutableList.size() != 1 || ((Attachment) immutableList.get(0)).A08 == null) {
            ImmutableList immutableListA01 = C4IA.A01(message);
            if (immutableListA01.size() == 1 && C183888l0.A03((MediaResource) immutableListA01.get(0))) {
                if (message.A19.isEmpty() && message.A0S == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(Message message) {
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || interfaceC22304AjR.BG0() == null || !((C2A7) this.A01.get()).A12(message)) {
            SentShareAttachment sentShareAttachment = message.A0S;
            if (sentShareAttachment != null) {
                boolean z = sentShareAttachment.A01 == FLS.A04;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (z || message.A0P != null) {
                    return true;
                }
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315305697355381L) && message.A0O != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A03(Message message) {
        boolean z;
        ImmutableList immutableList = message.A10;
        C4GG it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Attachment attachment = (Attachment) it.next();
            this.A00.get();
            if (!C82903su.A01(attachment)) {
                z = true;
                break;
            }
        }
        if (immutableList.size() == 0 || z) {
            ImmutableList immutableListA01 = C4IA.A01(message);
            if (!immutableListA01.isEmpty()) {
                C4GG it2 = immutableListA01.iterator();
                while (it2.hasNext()) {
                    if (!C183888l0.A02((MediaResource) it2.next())) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean A04(Message message) {
        return A01(message) || A00(message);
    }
}
