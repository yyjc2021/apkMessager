package p000X;

import android.util.Pair;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Gwr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35642Gwr implements MailboxCallback {

    /* renamed from: $t */
    public final int f1960$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C35642Gwr(C89764Gp c89764Gp, C4ZF c4zf, Integer num, Map map, int i) {
        this.f1960$t = i;
        this.A03 = c89764Gp;
        this.A02 = c4zf;
        this.A01 = map;
        this.A00 = num;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.f1960$t;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        C89764Gp c89764Gp = (C89764Gp) this.A03;
        C4ZF c4zf = (C4ZF) this.A02;
        ArrayList arrayListA01 = GFF.A01(mailboxNullable, (Map) this.A01);
        Integer num = (Integer) this.A00;
        C32268F8t c32268F8t = (C32268F8t) mailboxNullable.value;
        if (i != 0) {
            if (c32268F8t == null || c32268F8t.mResultSet.getCount() < 1) {
                return;
            }
            Iterator it = arrayListA01.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj2 = pair.second;
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C4KG c4kgB2S = c4zf.B2S(AnonymousClass001.A01(obj2));
                C32847FdH c32847FdH = (C32847FdH) C273418w.A0D(c89764Gp.A0E);
                Object obj3 = pair.first;
                C24750yX.A0B(obj3);
                SettableFuture settableFutureA00 = c32847FdH.A00(c4kgB2S, c32268F8t, AnonymousClass001.A01(obj3));
                C273418w.A0J(c89764Gp.A03, new C30430EMt(pair, c89764Gp, c4kgB2S, c32268F8t, num, 8), settableFutureA00);
            }
            return;
        }
        if (c32268F8t == null || c32268F8t.mResultSet.getCount() < 1) {
            return;
        }
        Iterator it2 = arrayListA01.iterator();
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            Object obj4 = pair2.second;
            if (obj4 == null) {
                throw AnonymousClass001.A0O();
            }
            C4KG c4kgB2S2 = c4zf.B2S(AnonymousClass001.A01(obj4));
            C32847FdH c32847FdH2 = (C32847FdH) C273418w.A0D(c89764Gp.A0E);
            Object obj5 = pair2.first;
            C24750yX.A0B(obj5);
            SettableFuture settableFutureA002 = c32847FdH2.A00(c4kgB2S2, c32268F8t, AnonymousClass001.A01(obj5));
            C273418w.A0J(c89764Gp.A03, new C30430EMt(pair2, c89764Gp, c4kgB2S2, c32268F8t, num, 7), settableFutureA002);
        }
    }
}
