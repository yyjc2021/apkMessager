package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AJd implements InterfaceC163937lJ {
    public volatile C186318pn A00;

    @Override // p000X.InterfaceC163937lJ
    public Function0 AOz(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities, C137236bs c137236bs, C1511871q c1511871q, C60X c60x, CharSequence charSequence, int i, boolean z, boolean z2) throws NumberFormatException {
        C1515873j c1515873j;
        C18O.A1O(fbUserSession, 2, charSequence);
        String strA01 = C1511871q.A01(fbUserSession, c1511871q, charSequence, i, false, false);
        String strA04 = strA01 != null ? c1511871q.A04(strA01) : null;
        C186318pn c186318pn = this.A00;
        ImmutableList immutableListM410of = c186318pn != null ? (ImmutableList) c186318pn.A01 : null;
        if (strA04 == null || immutableListM410of == null) {
            immutableListM410of = ImmutableList.m410of();
        }
        C24750yX.A0F(immutableListM410of);
        AbstractC167517se.A02(c137236bs, new DataSourceComposerEvent(new C186318pn(immutableListM410of, AbstractC167467sZ.A00(fbUserSession, threadKey, capabilities, c1511871q, charSequence, i, z2)), false, false));
        if (strA04 == null) {
            this.A00 = null;
        } else if (!threadKey.A1H()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CommunitiesMentionsMatcher used for thread of type ");
            C18960nH.A0E("CommunitiesMentionsMatcher", AnonymousClass001.A0b(threadKey.A06, sbA0k));
        } else if (z && capabilities.A00(43) && c60x != null && (c1515873j = (C1515873j) c60x.A00().A00(C1515873j.A03)) != null) {
            Long lValueOf = c1515873j.A02;
            Long l = c1515873j.A01;
            if (l == null ? lValueOf != null : (lValueOf = Long.valueOf(C1289065j.A00(l.longValue(), lValueOf))) != null) {
                if (lValueOf.longValue() > 0) {
                    SettableFuture settableFutureA01 = ((GKZ) C1C7.A02(null, fbUserSession, 99410)).A01(threadKey, lValueOf.toString(), strA04);
                    C1E6.A0E(new AOU(fbUserSession, this, threadKey, capabilities, c137236bs, c1511871q, charSequence, i, z2), settableFutureA01, AbstractC93734aB.A1F(16423));
                    return new C22592AoB(settableFutureA01, 4);
                }
            }
        }
        return AbstractC204469n5.A00;
    }

    @Override // p000X.InterfaceC163937lJ
    public boolean D8W(C60X c60x, C60X c60x2) {
        HeterogeneousMap heterogeneousMapA00 = c60x.A00();
        AnonymousClass289 anonymousClass289 = C1515873j.A03;
        return (C24750yX.areEqual(heterogeneousMapA00.A00(anonymousClass289), c60x2.A00().A00(anonymousClass289)) && C24750yX.areEqual(c60x.A04, c60x2.A04)) ? false : true;
    }
}
