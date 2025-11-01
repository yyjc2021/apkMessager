package p000X;

import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EIJ {
    public final C0SN A00 = AbstractC93744aC.A0A();
    public final ReadWriteLock A01 = new ReentrantReadWriteLock();
    public final UserKey A02 = (UserKey) ECF.A1B();

    public final ImmutableMultimap A00(MontageCard montageCard) {
        if (montageCard == null) {
            ImmutableMultimap immutableMultimapA00 = new C131236Fl().A00();
            C24750yX.A0C(immutableMultimapA00);
            return immutableMultimapA00;
        }
        Lock lock = this.A01.readLock();
        lock.lock();
        try {
            C131236Fl c131236Fl = new C131236Fl();
            C4G6 c4g6A04 = montageCard.A04();
            c131236Fl.A01(c4g6A04);
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                Fh1 fh1 = (Fh1) it.next();
                if (C24750yX.areEqual(fh1.A02, montageCard.A0G)) {
                    ImmutableMultimap immutableMultimapA08 = ImmutableMultimap.A08(c4g6A04);
                    UserKey userKey = this.A02;
                    ImmutableCollection<MontageMessageReaction> immutableCollectionAWR = immutableMultimapA08.AWR(userKey);
                    if (immutableCollectionAWR == null) {
                        C24750yX.A0F(immutableCollectionAWR);
                    }
                    String str = fh1.A03;
                    long j = fh1.A00;
                    long j2 = fh1.A01;
                    if (!(immutableCollectionAWR instanceof Collection) || !immutableCollectionAWR.isEmpty()) {
                        for (MontageMessageReaction montageMessageReaction : immutableCollectionAWR) {
                            if (!C24750yX.areEqual(montageMessageReaction.A02, str) || montageMessageReaction.A00 != j || montageMessageReaction.A01 != j2) {
                            }
                        }
                    }
                    c131236Fl.A02(userKey, new MontageMessageReaction(str, j, j2));
                }
            }
            ImmutableMultimap immutableMultimapA002 = c131236Fl.A00();
            if (immutableMultimapA002 == null) {
                C24750yX.A0F(immutableMultimapA002);
            }
            return immutableMultimapA002;
        } finally {
            lock.unlock();
        }
    }

    public final void A01(long j, String str, long j2, String str2) {
        C24750yX.A0G(str2, 1);
        if (str != null) {
            Lock lockWriteLock = this.A01.writeLock();
            lockWriteLock.lock();
            try {
                C0SN c0sn = this.A00;
                Fh1 fh1 = new Fh1();
                fh1.A02 = str;
                fh1.A03 = str2;
                fh1.A00 = j;
                fh1.A01 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0sn.add(fh1);
            } finally {
                lockWriteLock.unlock();
            }
        }
    }
}
