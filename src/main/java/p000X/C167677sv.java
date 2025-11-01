package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import java.util.List;

/* renamed from: X.7sv */
/* loaded from: classes5.dex */
public final class C167677sv implements InterfaceC163087js {
    public final C4A5 A00 = C1CO.A03();

    /* JADX WARN: Removed duplicated region for block: B:32:0x001c  */
    @Override // p000X.InterfaceC163087js
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZW(AbstractC187088rA abstractC187088rA) {
        boolean z;
        List list;
        C24750yX.A0G(abstractC187088rA, 0);
        C186288pk c186288pk = (C186288pk) abstractC187088rA.B09(C142736lx.A00);
        if (c186288pk == null || (list = (List) c186288pk.A00) == null) {
            z = false;
        } else {
            z = true;
            if (!AbstractC165607oQ.A1b(list)) {
            }
        }
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) abstractC187088rA.B09(C1299469t.A00);
        if (((botResponseMetadata != null ? botResponseMetadata.A08 : null) != C0RG.A01 || !C18N.A1X(this.A00, 72341104829536782L)) && z) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A00;
            if (mobileConfigUnsafeContext.Ac4(72341104829143563L) || mobileConfigUnsafeContext.Ac4(72341104829602319L)) {
                return true;
            }
        }
        return false;
    }
}
