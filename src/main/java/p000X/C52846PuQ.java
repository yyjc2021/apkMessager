package p000X;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.PuQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52846PuQ {
    public C51956PPr A00;

    public synchronized C53890Qi6 A00() {
        C53890Qi6 c53890Qi6;
        PQH pqh = (PQH) this.A00.A04();
        C53890Qi6.A02(pqh);
        List listA01 = C53890Qi6.A01(pqh);
        c53890Qi6 = new C53890Qi6();
        c53890Qi6.A01 = pqh;
        c53890Qi6.A02 = listA01;
        c53890Qi6.A00 = QQY.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53890Qi6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void A01(int keyId) throws GeneralSecurityException {
        int i = 0;
        while (true) {
            C51956PPr c51956PPr = this.A00;
            if (i >= ((PQH) c51956PPr.A00).key_.size()) {
                throw AbstractC50864Ofz.A19("key not found: ", keyId);
            }
            C51969PQe c51969PQe = (C51969PQe) ((PQH) c51956PPr.A00).key_.get(i);
            if (c51969PQe.keyId_ != keyId) {
                i++;
            } else {
                if (!c51969PQe.A0H().equals(PjH.ENABLED)) {
                    throw AbstractC50864Ofz.A19("cannot set key as primary because it's not enabled: ", keyId);
                }
                ((PQH) PPJ.A00(c51956PPr)).primaryKeyId_ = keyId;
            }
        }
    }

    public synchronized void A02(C52409Pmq keyTemplate) {
        C51967PQc c51967PQcA00;
        AbstractC52736PsU abstractC52736PsU = keyTemplate.A00;
        C51968PQd c51968PQd = (abstractC52736PsU instanceof C51934POv ? ((C51934POv) abstractC52736PsU).A00 : (C54618REa) C54042Qmq.A01.A07(abstractC52736PsU)).A00;
        synchronized (C53842Qh8.class) {
            try {
                C53907QiP c53907QiP = C53907QiP.A02;
                QO1 qo1A00 = C53907QiP.A00(c53907QiP, c51968PQd.typeUrl_);
                if (!AnonymousClass001.A1U(c53907QiP.A01.get(c51968PQd.typeUrl_))) {
                    throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0Z("newKey-operation not permitted for key type ", c51968PQd.typeUrl_));
                }
                c51967PQcA00 = qo1A00.A00(c51968PQd.value_);
            } catch (Throwable th) {
                throw th;
            }
        }
        PjK pjKA0H = c51968PQd.A0H();
        try {
            int iA00 = AbstractC53963Qjz.A00();
            loop0: while (true) {
                Iterator it = Collections.unmodifiableList(((PQH) this.A00.A00).key_).iterator();
                while (it.hasNext()) {
                    if (((C51969PQe) it.next()).keyId_ == iA00) {
                        break;
                    }
                }
                try {
                    break loop0;
                } catch (Throwable th2) {
                    throw th2;
                }
                iA00 = AbstractC53963Qjz.A00();
            }
            if (pjKA0H == PjK.UNKNOWN_PREFIX) {
                throw AbstractC44810L6p.A0w("unknown output prefix type");
            }
            C51957PPs c51957PPs = (C51957PPs) AbstractC54628REk.A0C(C51969PQe.DEFAULT_INSTANCE);
            C51969PQe c51969PQe = (C51969PQe) PPJ.A00(c51957PPs);
            c51967PQcA00.getClass();
            c51969PQe.keyData_ = c51967PQcA00;
            c51969PQe.bitField0_ |= 1;
            ((C51969PQe) PPJ.A00(c51957PPs)).keyId_ = iA00;
            ((C51969PQe) PPJ.A00(c51957PPs)).status_ = PjH.ENABLED.value;
            ((C51969PQe) PPJ.A00(c51957PPs)).outputPrefixType_ = pjKA0H.A01();
            C51969PQe c51969PQe2 = (C51969PQe) c51957PPs.A04();
            PQH pqh = (PQH) PPJ.A00(this.A00);
            c51969PQe2.getClass();
            Ry8 ry8Bkn = pqh.key_;
            if (!((AbstractC55217Rch) ry8Bkn).A00) {
                int size = ry8Bkn.size();
                int i = size * 2;
                if (size == 0) {
                    i = 10;
                }
                ry8Bkn = ry8Bkn.Bkn(i);
                pqh.key_ = ry8Bkn;
            }
            ry8Bkn.add(c51969PQe2);
        } catch (Throwable th3) {
        }
    }
}
