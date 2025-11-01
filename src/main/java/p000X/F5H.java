package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.HashMultimap;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;

/* loaded from: classes7.dex */
public final class F5H extends AbstractC35722Gzq {
    public C0M4 A00;
    public C101144ns A01;
    public C101054ni A02;
    public C32840Fd7 A03;
    public C34589Gc0 A04;
    public UserKey A05;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String string = bundle.getString("message_id");
        if (string != null) {
            ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle);
            Parcelable parcelable = bundle.getParcelable("user");
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("reactions");
            C101074nl c101074nl = this.A01.A03;
            C101104no c101104noA05 = C101074nl.A05(c101074nl);
            try {
                C101124nq c101124nq = c101074nl.A0A;
                Message messageA02 = c101124nq.A02(string);
                if (messageA02 != null) {
                    MessagesCollection messagesCollectionBJ1 = c101074nl.BJ1(messageA02.A0V);
                    int iIndexOf = messagesCollectionBJ1.A01.indexOf(messageA02);
                    if (iIndexOf != -1) {
                        HashMultimap hashMultimap = new HashMultimap();
                        hashMultimap.Cjy(messageA02.A0A().A00);
                        hashMultimap.CqK(parcelableArrayList, parcelable);
                        C5QF c5qfA0k = ECF.A0k(messageA02);
                        c5qfA0k.A0B(hashMultimap);
                        ECL.A0M(c101124nq, AbstractC93734aB.A0g(c5qfA0k), messagesCollectionBJ1, iIndexOf);
                    }
                }
                if (c101104noA05 != null) {
                    c101104noA05.close();
                }
                if (parcelable != null && parcelable.equals(this.A05)) {
                    EIJ eij = (EIJ) this.A00.get();
                    Lock lockWriteLock = eij.A01.writeLock();
                    lockWriteLock.lock();
                    try {
                        Iterator it = eij.A00.iterator();
                        while (it.hasNext()) {
                            if (C24750yX.areEqual(((Fh1) it.next()).A02, string)) {
                                it.remove();
                            }
                        }
                    } finally {
                        lockWriteLock.unlock();
                    }
                }
                C34589Gc0.A00(threadKeyA0T, this.A04);
            } catch (Throwable th) {
                if (c101104noA05 != null) {
                    try {
                        c101104noA05.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }
}
