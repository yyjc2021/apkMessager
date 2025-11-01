package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import java.util.List;

/* renamed from: X.AHw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21340AHw implements InterfaceC22127AgD {
    public ThreadKey A00;
    public C2J8 A01;
    public C4H5 A02;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        AIGeneratedMetadata aIGeneratedMetadata;
        List list;
        String strA06;
        C24750yX.A0G(interfaceC21908AcS, 2);
        this.A01.A0t(this.A00, "message_long_press_meta_ai_imagine_me");
        C4H5 c4h5 = this.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A09, c4h5, interfaceC164647mX);
        if (C6EI.A09(interfaceC164647mX)) {
            strA06 = C6EI.A06(interfaceC164647mX);
        } else if (interfaceC164647mX == null || (aIGeneratedMetadata = (AIGeneratedMetadata) interfaceC164647mX.B09(C5WY.A00)) == null || (list = aIGeneratedMetadata.A04) == null) {
            return;
        } else {
            strA06 = (String) AbstractC12100Xa.A0V(list);
        }
        if (strA06 != null) {
            AbstractC165647oU.A1B(c4h5, EnumC134246Ry.A03, strA06);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        this.A01.A0u(this.A00, "message_long_press_meta_ai_imagine_me");
    }
}
