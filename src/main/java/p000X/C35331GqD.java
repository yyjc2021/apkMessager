package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.GqD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35331GqD implements HNY {
    public Context A00;
    public FbUserSession A01;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    @Override // p000X.HNY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Bkr(ImmutableList immutableList) {
        ThreadKey threadKey;
        ImmutableList immutableListM411of;
        C24750yX.A0G(immutableList, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        FbUserSession fbUserSession = this.A01;
        C273418w c273418wA00 = AbstractC29061Hl.A00(this.A00, fbUserSession, 49244);
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            HPQ hpq = (HPQ) immutableList.get(i);
            if (hpq instanceof GsO) {
                ThreadSummary threadSummary = ((GsO) hpq).A02;
                ImmutableList immutableListA00 = C1072752b.A00((C1072752b) C273418w.A0D(c273418wA00), threadSummary, true);
                C24750yX.A0C(immutableListA00);
                if (threadSummary.A0i.A12()) {
                    mapA0w.put(immutableListA00.size() == 1 ? immutableListA00.get(0) : ((FbUserSessionImpl) fbUserSession).A00, hpq);
                }
            }
        }
        if (mapA0w.isEmpty()) {
            return immutableList;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.Builder builder = ImmutableList.builder();
        int size2 = immutableList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            HPQ hpq2 = (HPQ) immutableList.get(i2);
            if (hpq2 instanceof GsO) {
                GsO gsO = (GsO) hpq2;
                threadKey = gsO.A02.A0i;
                immutableListM411of = C1072752b.A00((C1072752b) C273418w.A0D(c273418wA00), gsO.A02, true);
            } else {
                if (hpq2 instanceof GsP) {
                    GsP gsP = (GsP) hpq2;
                    threadKey = gsP.A02;
                    immutableListM411of = ImmutableList.m411of((Object) gsP.A06.A17);
                }
                ECI.A1T(builder, hpq2, hashSetA0x);
            }
            if (immutableListM411of == null) {
                ECI.A1T(builder, hpq2, hashSetA0x);
            } else {
                Object obj = mapA0w.get(immutableListM411of.size() == 1 ? immutableListM411of.get(0) : ((FbUserSessionImpl) fbUserSession).A00);
                if (obj != null) {
                    if (hpq2 instanceof GsO) {
                        if (threadKey != null) {
                            if (ThreadKey.A0q(threadKey)) {
                                if (ThreadKey.A0q(threadKey) || threadKey.A1W()) {
                                }
                            }
                        }
                        ECI.A1T(builder, hpq2, hashSetA0x);
                        ECI.A1T(builder, obj, hashSetA0x);
                    } else if (threadKey == null) {
                        ECI.A1T(builder, hpq2, hashSetA0x);
                        ECI.A1T(builder, obj, hashSetA0x);
                    }
                }
            }
        }
        return C1C4.A01(builder);
    }
}
