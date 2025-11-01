package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;

/* renamed from: X.7dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159427dc implements InterfaceC22133AgJ {
    public AK6 A00;
    public boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    @Override // p000X.InterfaceC22133AgJ
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BWl(InterfaceC164647mX interfaceC164647mX) {
        AbstractC187088rA abstractC187088rA;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C5W2) || (abstractC187088rA = (AbstractC187088rA) interfaceC164647mX) == null) {
            C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C69M.A00);
            if ((c186248pg == null || !c186248pg.A00 || this.A01) && !AbstractC169577wC.A00(interfaceC164647mX)) {
                if (!C169567wB.A00.A01(this.A00.A00, interfaceC164647mX)) {
                    return true;
                }
            }
        } else {
            BotResponseMetadata botResponseMetadata = (BotResponseMetadata) abstractC187088rA.B09(C1299469t.A00);
            if ((botResponseMetadata != null ? botResponseMetadata.A08 : null) != C0RG.A01) {
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }
}
