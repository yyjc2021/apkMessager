package p000X;

import android.os.DeadObjectException;
import android.os.Message;
import android.os.RemoteException;
import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.5rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC123585rl implements Runnable {
    public static final String __redex_internal_original_name = "PeerProcessManagerImpl$5";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C104434us A01;

    public RunnableC123585rl(Message message, C104434us c104434us) {
        this.A01 = c104434us;
        this.A00 = message;
    }

    @Override // java.lang.Runnable
    public void run() throws RemoteException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C104434us c104434us = this.A01;
        Iterator itA0u = C18O.A0u(c104434us.A0B);
        while (itA0u.hasNext()) {
            C104454uu c104454uu = (C104454uu) itA0u.next();
            try {
                c104454uu.A00.send(this.A00);
            } catch (RemoteException e) {
                if (e instanceof DeadObjectException) {
                    arrayListA0t.add(c104454uu);
                } else {
                    C0NH c0nhA0I = C18N.A0I(c104434us.A06);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("RemoteException occurred when sending the message to peer ");
                    sbA0k.append(c104454uu.A02);
                    sbA0k.append("; message: ");
                    Message message = this.A00;
                    sbA0k.append(message);
                    sbA0k.append("; data keys: ");
                    sbA0k.append(new Joiner(", ").join(message.getData().keySet()));
                    sbA0k.append("; peer info: ");
                    c0nhA0I.softReport("PeerProcessManager", AnonymousClass001.A0b(c104434us.A07, sbA0k), e);
                }
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C104434us.A02((C104454uu) it.next(), c104434us);
        }
    }
}
