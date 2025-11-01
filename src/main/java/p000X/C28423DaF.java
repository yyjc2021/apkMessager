package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderActionClicked;

/* renamed from: X.DaF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28423DaF implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;

    public C28423DaF(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = C273318u.A00(147514);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -1991585123:
                if (AbstractC22353AkE.A1b(str)) {
                    OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                    C24750yX.A0G(onThreadOpened, 0);
                    C273418w.A0G(this.A00);
                    onThreadOpened.A02.A02(null, ThreadPreviewParams.class);
                    return;
                }
                break;
            case -1138082837:
                if (str.equals("com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderActionClicked")) {
                    OnThreadHeaderActionClicked onThreadHeaderActionClicked = (OnThreadHeaderActionClicked) interfaceC872644c;
                    C24750yX.A0G(onThreadHeaderActionClicked, 0);
                    int iOrdinal = onThreadHeaderActionClicked.A00.AX7().ordinal();
                    if (iOrdinal == 21) {
                        C22369AkV.A02(CO7.A0Y, AbstractC165607oQ.A12(this.A01), 10, 10, C22369AkV.A00());
                        return;
                    } else if (iOrdinal == 92) {
                        C22369AkV.A00.A0C(CO7.A0Y, AbstractC165607oQ.A12(this.A01));
                        return;
                    } else {
                        if (iOrdinal == 90) {
                            C22369AkV.A00.A0G(zA0Q, this.A01.A04);
                            return;
                        }
                        return;
                    }
                }
                break;
            case -586808813:
                if (str.equals("com.facebook.xapp.messaging.composer.broadcast.threadview.reactions.events.OnReactMutationSuccess")) {
                    C22369AkV.A02(CO7.A0S, Long.valueOf(this.A01.A04), 139, 80, 3);
                    return;
                }
                break;
            case -1074535:
                if (str.equals("com.facebook.xapp.messaging.composer.broadcast.threadview.reactions.events.OnEmptyReactorsListRendered")) {
                    C22369AkV.A02(CO7.A0S, AbstractC165607oQ.A12(this.A01), 141, 80, 3);
                    return;
                }
                break;
            case 193786778:
                if (str.equals("com.facebook.xapp.messaging.composer.broadcast.threadview.reactions.events.OnReactMutationFailure")) {
                    C22369AkV.A02(CO7.A0S, Long.valueOf(this.A01.A04), 140, 80, 3);
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
