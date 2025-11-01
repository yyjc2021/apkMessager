package com.facebook.messaging.quicksnap.usecase;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import java.util.List;
import p000X.AbstractC105354x7;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C101154nt;
import p000X.C105274wx;
import p000X.C105324x4;
import p000X.C105344x6;
import p000X.C24750yX;
import p000X.C27287Cs1;
import p000X.C27340Csz;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C38171l0;
import p000X.C62982t8;
import p000X.EnumC105264ww;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapMarkDeletedUsecase {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        MsgrQuicksnapMarkDeletedUsecase msgrQuicksnapMarkDeletedUsecase;
        if (C28995Dkl.A00(1, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 1);
            }
        }
        Object obj = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C27340Csz c27340Csz = (C27340Csz) C273418w.A0D(this.A02);
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            C27287Cs1 c27287Cs1 = (C27287Cs1) C273418w.A0D(c27340Csz.A03);
            C24750yX.A0G(list, 0);
            for (Object obj2 : list) {
                if (c27287Cs1.A01.containsKey(obj2)) {
                    c27287Cs1.A02.add(obj2);
                }
            }
            if (C27340Csz.A00(c27340Csz, c28995Dkl) == c0ay) {
                return c0ay;
            }
            msgrQuicksnapMarkDeletedUsecase = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            msgrQuicksnapMarkDeletedUsecase = (MsgrQuicksnapMarkDeletedUsecase) c28995Dkl.A01;
            C0AX.A01(obj);
        }
        MutationEngineImpl mutationEngineImpl = (MutationEngineImpl) C273418w.A0D(msgrQuicksnapMarkDeletedUsecase.A01);
        EnumC105264ww enumC105264ww = EnumC105264ww.A02;
        c28995Dkl.A01 = null;
        c28995Dkl.A00 = 2;
        DefaultMutationEngineQueue defaultMutationEngineQueueA00 = ((C105274wx) C273418w.A0D(mutationEngineImpl.A02)).A00(enumC105264ww);
        C105324x4 c105324x4 = (C105324x4) C273418w.A0D(defaultMutationEngineQueueA00.A00);
        EnumC105264ww enumC105264ww2 = defaultMutationEngineQueueA00.A02;
        C105344x6 c105344x6 = (C105344x6) C273418w.A0D(c105324x4.A00);
        C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0("queue_name", enumC105264ww2.toString()), new C38171l0("status", "COMPLETED"));
        SQLiteDatabase sQLiteDatabase = ((C62982t8) C273418w.A0D(c105344x6.A00)).get();
        C24750yX.A0C(sQLiteDatabase);
        sQLiteDatabase.delete(AbstractC93724aA.A00(1408), c101154ntA00.A01(), c101154ntA00.A02());
        return C0Es.A00;
    }
}
