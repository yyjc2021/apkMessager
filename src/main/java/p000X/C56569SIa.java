package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.SIa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56569SIa extends C7M1 {
    public static final Set A08 = AbstractC23750vr.A07("orca_temp_message_list", "orca_temp_message_attachment_list", "orca_temp_message_attachment_item_list", "orca_temp_message_reaction_list", "orca_temp_message_reactions_summary");
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final C112225Nn A05;
    public final AtomicBoolean A06 = new AtomicBoolean();
    public volatile TL5 A07 = TL5.A03;
    public final C58990TgN A04 = new C58990TgN(this, 0);

    public C56569SIa(FbUserSession fbUserSession, ThreadKey threadKey, C112225Nn c112225Nn) {
        this.A05 = c112225Nn;
        this.A03 = threadKey;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 98354);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68037);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C56569SIa c56569SIa, Long l, Long l2, String str, boolean z, boolean z2) {
        boolean z3;
        C37771kB c37771kB = (C37771kB) C273418w.A0D(c56569SIa.A01);
        C112225Nn c112225Nn = c56569SIa.A05;
        Integer numValueOf = Integer.valueOf(c112225Nn.A02);
        ThreadKey threadKey = c56569SIa.A03;
        String strA10 = threadKey.A10();
        Long lValueOf = Long.valueOf(c112225Nn.A04);
        Long lValueOf2 = Long.valueOf(threadKey.A01);
        Integer numValueOf2 = Integer.valueOf(z ? 20 : 0);
        Integer numValueOf3 = Integer.valueOf(z2 ? 20 : 0);
        boolean z4 = c112225Nn.A0G;
        boolean z5 = c112225Nn.A0D;
        int i = c112225Nn.A03;
        if (!C5OR.A03(i)) {
            z3 = i == 26;
        }
        boolean z6 = c112225Nn.A08;
        boolean z7 = c112225Nn.A0C;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("loadMessageList", "mca");
        c1070751e.A00 = iA00;
        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59102TiF(c1070751e, c37771kB, numValueOf, lValueOf, lValueOf2, l, l2, numValueOf2, numValueOf3, strA10, str, iA00, z4, z5, z3, z6, z7), false), iA00);
        c1070751e.addResultCallback((Executor) ((C1CN) C273418w.A0D(c56569SIa.A02)).A03.getValue(), new C58992TgP(0, c56569SIa, z));
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        int i;
        C02M.A05("MessageListDataSourceImpl.start", -403236775);
        try {
            if (this.A06.getAndSet(true)) {
                i = 265271214;
            } else {
                A00(this, null, null, null, true, false);
                ((C4GJ) C273418w.A0D(this.A00)).A08(new C56244Ryt(this, 15));
                i = -966402881;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-374755596);
            throw th;
        }
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        C02M.A05("MessageListDataSourceImpl.stop", 742555715);
        try {
            this.A06.set(false);
            this.A07 = TL5.A03;
            ((C4GJ) C273418w.A0D(this.A00)).A08(new C56244Ryt(this, 16));
            C02M.A00(956139705);
        } catch (Throwable th) {
            C02M.A00(-1600342045);
            throw th;
        }
    }

    @Override // p000X.InterfaceC22134AgK
    public void AFN(boolean z) {
        if (z || this.A07.A00.A00 != 4) {
            A00(this, null, null, null, true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d A[PHI: r7
      0x002d: PHI (r7v1 boolean) = (r7v0 boolean), (r7v3 boolean) binds: [B:9:0x0027, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC163107ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CrH(int i) {
        boolean z;
        if (i != 3) {
            String strA00 = AbstractC130696Cx.A00(i);
            TL5 tl5 = this.A07;
            if (i == 2) {
                A09(tl5.A00);
                return;
            }
            Long l = tl5.A02;
            Long l2 = tl5.A01;
            C02M.A05(AbstractC10760Rg.A0k("MessageListDataSource.LoadMessageList [REQUEST_FETCH(", strA00, ")]"), -671780004);
            boolean z2 = true;
            if (i != 1) {
                z2 = false;
                z = i == 0;
            }
            try {
                A00(this, l, l2, null, z2, z);
                C02M.A00(1548574140);
            } catch (Throwable th) {
                C02M.A00(-175644817);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC22134AgK
    public void DHY(String str) {
        C24750yX.A0G(str, 0);
        A00(this, null, null, str, true, true);
    }
}
