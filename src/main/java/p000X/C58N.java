package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58N */
/* loaded from: classes4.dex */
public final class C58N implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C58O c58o = (C58O) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c58o, 2);
        C196799Oy c196799Oy = new C196799Oy();
        C154577Ju c154577Ju = new C154577Ju(c196799Oy, c41681s6, 0, 0);
        c154577Ju.A03 = new String[]{"fbUserSession", "optionId", "text", "theme", "threadParticipationCount", "userKeys", "voterCount"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c154577Ju.A02 = bitSetA1D;
        c154577Ju.A01 = c196799Oy;
        c154577Ju.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196799Oy.A03 = fbUserSession;
        bitSetA1D.set(0);
        String str = c58o.A02.A05;
        C24750yX.A0C(str);
        c154577Ju.A01.A06 = str;
        c154577Ju.A02.set(2);
        PollingPublishedOption pollingPublishedOption = c58o.A02;
        ImmutableList immutableList = pollingPublishedOption.A01;
        C24750yX.A0C(immutableList);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            builderA0x.add((Object) C18N.A0a(AnonymousClass001.A0h(c4ggA0e)));
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        C196799Oy c196799Oy2 = c154577Ju.A01;
        c196799Oy2.A05 = immutableListA01;
        BitSet bitSet = c154577Ju.A02;
        bitSet.set(5);
        c196799Oy2.A00 = c58o.A00;
        bitSet.set(4);
        c196799Oy2.A01 = pollingPublishedOption.A00;
        bitSet.set(6);
        c196799Oy2.A07 = pollingPublishedOption.A03;
        long id = c58o.getId();
        C196799Oy c196799Oy3 = c154577Ju.A01;
        c196799Oy3.A02 = id;
        BitSet bitSet2 = c154577Ju.A02;
        bitSet2.set(zA0Q ? 1 : 0);
        c196799Oy3.A04 = c58o.A01;
        bitSet2.set(3);
        AbstractC88894Cm.A05(bitSet2, c154577Ju.A03, 7);
        c154577Ju.A0D();
        C196799Oy c196799Oy4 = c154577Ju.A01;
        C24750yX.A0C(c196799Oy4);
        return c196799Oy4;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C58O.class;
    }
}
