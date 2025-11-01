package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169917wk {
    public static final C169917wk A00 = new C169917wk();

    public static final boolean A00(InterfaceC21908AcS interfaceC21908AcS) {
        AIGeneratedMetadata aIGeneratedMetadata = (AIGeneratedMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WY.A00);
        if (aIGeneratedMetadata != null) {
            return aIGeneratedMetadata.A01.contains(MsgrGenAiImagineIntentFeature.A02.value);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        C186258ph c186258ph;
        C271818c c271818c = new C271818c(67762);
        C271818c c271818c2 = new C271818c(67779);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C5WZ) {
            ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
            if (immutableList.size() == 1) {
                z = ((Photo) immutableList.get(0)).A0K ? false : true;
            }
        }
        if (!((AbstractC187088rA) interfaceC164647mX).A0F && z && (c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00)) != null && c186258ph.A00 && A00(interfaceC21908AcS)) {
            c271818c.get();
            if (!C18N.A1X(C1CO.A08(), 36324380963395089L) || !C6EI.A0I(interfaceC21908AcS, ((FbUserSessionImpl) fbUserSession).A02)) {
                C45401z8 c45401z8 = (C45401z8) c271818c2.get();
                c271818c.get();
                if (C45401z8.A00(c45401z8, "edited_with_ai_remix_receiver_mustache_impression_count") < C18N.A08(C1CO.A08(), 36606109343752063L)) {
                    long jA01 = C45401z8.A01(c45401z8, "edited_with_ai_remix_receiver_mustache_last_impression_time");
                    if (C273418w.A01(c45401z8.A01) - jA01 > 86400000 || jA01 == 0) {
                        c271818c.get();
                        if (threadKey.A1R() && C18N.A1X(C1CO.A08(), 36324634366990100L)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
