package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6sD */
/* loaded from: classes4.dex */
public final class C146226sD implements InterfaceC163937lJ {
    @Override // p000X.InterfaceC163937lJ
    public Function0 AOz(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities, C137236bs c137236bs, C1511871q c1511871q, C60X c60x, CharSequence charSequence, int i, boolean z, boolean z2) {
        ImmutableList immutableListM410of;
        C24750yX.A0G(fbUserSession, 2);
        if (c60x != null && z && capabilities.A00(43) && (threadKey.A1C() || threadKey.A14())) {
            ImmutableList immutableList = c60x.A04;
            C24750yX.A0C(immutableList);
            String strA01 = C1511871q.A01(fbUserSession, c1511871q, charSequence, i, false, false);
            if (strA01 != null) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                String strA04 = c1511871q.A04(strA01);
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    C5W0 c5w0 = (C5W0) c4ggA0e.next();
                    String str = c5w0.A08;
                    if (C1511871q.A03(c1511871q, c5w0.A07, strA04) || C1511871q.A03(c1511871q, str, strA04)) {
                        builderA0x.add((Object) c5w0);
                    }
                }
                immutableListM410of = builderA0x.build();
            } else {
                immutableListM410of = ImmutableList.m410of();
            }
            C24750yX.A0C(immutableListM410of);
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        ImmutableList immutableListA00 = AbstractC167467sZ.A00(fbUserSession, threadKey, capabilities, c1511871q, charSequence, i, z2);
        C24750yX.A0F(immutableListM410of);
        AbstractC167517se.A02(c137236bs, new DataSourceComposerEvent(new C186318pn(immutableListM410of, immutableListA00), false, false));
        return C167527sf.A00;
    }

    @Override // p000X.InterfaceC163937lJ
    public boolean D8W(C60X c60x, C60X c60x2) {
        return !C24750yX.areEqual(c60x.A04, c60x2.A04);
    }
}
