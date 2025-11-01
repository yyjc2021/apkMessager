package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.EJb */
/* loaded from: classes7.dex */
public final class C30344EJb {
    public final C273418w A00 = AbstractC165607oQ.A0P();

    @NeverInline
    public C30344EJb() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x00a0, code lost:
    
        if (r3 < 3) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A00(FbUserSession fbUserSession, ThreadKey threadKey, MontageCard montageCard) {
        boolean z;
        C155797Qr c155797QrA0L;
        int iA04 = AbstractC93754aD.A04(montageCard, fbUserSession, 1);
        int i = montageCard.A02;
        if (i != iA04 && i != 0) {
            C5QQ c5qq = (C5QQ) C1C7.A05(fbUserSession, 49653);
            String str = montageCard.A0K;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            synchronized (c5qq.A15) {
                if (C5QQ.A0I(c5qq, str)) {
                    z = true;
                    break loop0;
                }
                loop0: for (C2U8 c2u8 : C2U8.values()) {
                    C2UC c2uc = (C2UC) c5qq.A0s.A00.get(new PendingSendQueueKey(c2u8, threadKey));
                    if (c2uc != null) {
                        Iterator it = c2uc.A02().iterator();
                        while (it.hasNext()) {
                            if (str.equals(AbstractC93734aB.A0h(it).A1q)) {
                                z = true;
                                break loop0;
                            }
                        }
                    }
                }
                z = false;
            }
            if (z && (c155797QrA0L = c5qq.A0L(threadKey, str)) != null) {
                C152397Aw c152397Aw = c155797QrA0L.A01;
                int i2 = c155797QrA0L.A00;
                long jA09 = AbstractC93754aD.A09(c155797QrA0L.A02);
                if (c152397Aw != null) {
                    EnumC30327EIj enumC30327EIj = c152397Aw.A00;
                    if (enumC30327EIj != EnumC30327EIj.NO_MEDIA_ITEMS && enumC30327EIj != EnumC30327EIj.SUCCEEDED) {
                        if (enumC30327EIj != EnumC30327EIj.NOT_ALL_STARTED && enumC30327EIj != EnumC30327EIj.IN_PHASE_ONE_PROGRESS && enumC30327EIj != EnumC30327EIj.IN_PHASE_TWO_PROGRESS) {
                            if (!((C117485fd) C272118f.A01(132635)).A01(c152397Aw)) {
                                return C0RG.A0Y;
                            }
                            if (i2 >= 0) {
                            }
                            return C0RG.A0N;
                        }
                        return C0RG.A0C;
                    }
                    if (i2 >= 0) {
                        if (i2 < 3) {
                            if (jA09 == -1 || C273418w.A01(this.A00) - jA09 < 10000) {
                                return C0RG.A01;
                            }
                            return C0RG.A0C;
                        }
                        return C0RG.A0N;
                    }
                }
            }
        }
        return C0RG.A00;
    }
}
