package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GqK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35338GqK implements HNY {
    public final C30247EEw A00 = C30247EEw.A00;
    public final C35392GrG A01;

    public C35338GqK(FbUserSession fbUserSession, Context context) {
        AbstractC272018e.A05(98621);
        C18P.A1I(fbUserSession, context);
        C35392GrG c35392GrG = new C35392GrG();
        c35392GrG.A01 = fbUserSession;
        c35392GrG.A00 = context;
        c35392GrG.A02 = C273318u.A01(context, 98617);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c35392GrG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    @Override // p000X.HNY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Bkr(ImmutableList immutableList) {
        Object obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < immutableList.size(); i++) {
            EEv eEv = (EEv) immutableList.get(i);
            ThreadSummary threadSummary = (ThreadSummary) eEv.A03(this.A00);
            Object objA03 = eEv.A03(this.A01);
            if (objA03 != null && threadSummary != null) {
                ThreadKey threadKey = threadSummary.A0i;
                if (threadKey.A12() || threadKey.A06 == C2M9.A0L) {
                    mapA0w.put(objA03, eEv);
                }
            }
        }
        if (mapA0w.isEmpty()) {
            return immutableList;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            EEv eEv2 = (EEv) immutableList.get(i2);
            if (!hashSetA0x.contains(eEv2)) {
                ThreadSummary threadSummary2 = (ThreadSummary) eEv2.A03(this.A00);
                User user = (User) eEv2.A03(EFE.A00);
                Object objA032 = eEv2.A03(this.A01);
                if (objA032 == null || (obj = mapA0w.get(objA032)) == null) {
                    ECI.A1T(builder, eEv2, hashSetA0x);
                } else if (threadSummary2 != null) {
                    ThreadKey threadKey2 = threadSummary2.A0i;
                    if (ThreadKey.A0q(threadKey2)) {
                        if (ThreadKey.A0q(threadKey2) || threadKey2.A1W()) {
                            ECI.A1T(builder, eEv2, hashSetA0x);
                            if (user == null || !(user.A08() || user.A09())) {
                                ECI.A1T(builder, obj, hashSetA0x);
                            } else {
                                hashSetA0x.add(obj);
                            }
                        }
                    }
                }
            }
        }
        return builder.build();
    }
}
