package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.7uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168577uS implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final EnumC28021Bz A03;

    public C168577uS(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 4);
        this.A00 = context;
        this.A02 = threadKey;
        this.A03 = enumC28021Bz;
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        EnumC28021Bz enumC28021Bz;
        final String string;
        ThreadKey threadKey;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        Context context = this.A00;
        if (!AbstractC31971Xk.A00(context)) {
            EnumC28021Bz enumC28021Bz2 = this.A03;
            if (enumC28021Bz2 == null || (string = enumC28021Bz2.toString()) == null) {
                enumC28021Bz = EnumC28021Bz.A1r;
            }
            final C273418w c273418wA00 = C273318u.A00(67786);
            threadKey = this.A02;
            if (threadKey.A1F()) {
                ((C139736gO) C273418w.A0D(c273418wA00)).A0C(this.A01, threadKey, false, null, string);
                return;
            }
            final C273418w c273418wA02 = AbstractC29061Hl.A02(this.A01, 16774);
            C113085Ry c113085RyA02 = ((C5Rw) C273318u.A05(context, 99300)).A02(threadKey);
            c113085RyA02.A02 = true;
            c113085RyA02.A03(new InterfaceC36287HMn() { // from class: X.7uT
                @Override // p000X.InterfaceC36287HMn
                public final void CQJ(ThreadSummary threadSummary) {
                    Object obj;
                    Object next;
                    Capabilities capabilities;
                    C168577uS c168577uS;
                    ThreadKey threadKey2;
                    if (threadSummary == null) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("threadKey=");
                        c168577uS = this;
                        threadKey2 = c168577uS.A02;
                        sbA0n.append(threadKey2);
                        C18960nH.A0F("ThreadImpressionLogger", AnonymousClass001.A0e(", unable to fetch threadSummary", sbA0n));
                    } else {
                        User user = (User) AbstractC272018e.A05(66265);
                        c273418wA02.A00.get();
                        ImmutableList immutableListA06 = C2NJ.A06(threadSummary.A1B, false);
                        C24750yX.A0C(immutableListA06);
                        Iterator<E> it = immutableListA06.iterator();
                        while (true) {
                            obj = null;
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (AbstractC18140lj.A0c(((ParticipantInfo) next).A0G.f3830id, user.A0l.getId(), false)) {
                                    break;
                                }
                            }
                        }
                        ParticipantInfo participantInfo = (ParticipantInfo) next;
                        Iterator<E> it2 = immutableListA06.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (!AbstractC18140lj.A0c(((ParticipantInfo) next2).A0G.f3830id, user.A0l.getId(), false)) {
                                obj = next2;
                                break;
                            }
                        }
                        ParticipantInfo participantInfo2 = (ParticipantInfo) obj;
                        if (immutableListA06.size() == 1 && participantInfo2 == null) {
                            if (participantInfo != null) {
                                capabilities = participantInfo.A0I;
                                capabilities.A00(83);
                            }
                            c168577uS = this;
                            threadKey2 = c168577uS.A02;
                        } else {
                            if (participantInfo != null && participantInfo.A0I.A00(80) && participantInfo2 != null) {
                                capabilities = participantInfo2.A0I;
                                capabilities.A00(83);
                            }
                            c168577uS = this;
                            threadKey2 = c168577uS.A02;
                        }
                    }
                    ((C139736gO) c273418wA00.A00.get()).A0C(c168577uS.A01, threadKey2, false, null, string);
                }
            });
            return;
        }
        enumC28021Bz = EnumC28021Bz.A0Y;
        string = enumC28021Bz.toString();
        final C273418w c273418wA002 = C273318u.A00(67786);
        threadKey = this.A02;
        if (threadKey.A1F()) {
        }
    }
}
