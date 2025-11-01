package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.iid.zzm;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5IS, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5IS implements Runnable {
    public static final String __redex_internal_original_name = "zzaf";
    public final AnonymousClass413 A00;

    public C5IS(AnonymousClass413 anonymousClass413) {
        this.A00 = anonymousClass413;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        Throwable thA0P;
        final AnonymousClass413 anonymousClass413 = this.A00;
        while (true) {
            synchronized (anonymousClass413) {
                if (anonymousClass413.A00 != 2) {
                    break;
                }
                Queue queue = anonymousClass413.A04;
                if (queue.isEmpty()) {
                    anonymousClass413.A00();
                    break;
                }
                final C4NE c4ne = (C4NE) queue.poll();
                SparseArray sparseArray = anonymousClass413.A03;
                int i = c4ne.A01;
                sparseArray.put(i, c4ne);
                AnonymousClass412 anonymousClass412 = anonymousClass413.A05;
                anonymousClass412.A03.schedule(new Runnable(anonymousClass413, c4ne) { // from class: X.5IT
                    public static final String __redex_internal_original_name = "zzai";
                    public final AnonymousClass413 A00;
                    public final C4NE A01;

                    {
                        this.A00 = anonymousClass413;
                        this.A01 = c4ne;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass413 anonymousClass4132 = this.A00;
                        int i2 = this.A01.A01;
                        synchronized (anonymousClass4132) {
                            SparseArray sparseArray2 = anonymousClass4132.A03;
                            C4NE c4ne2 = (C4NE) sparseArray2.get(i2);
                            if (c4ne2 != null) {
                                StringBuilder sbA0l = AnonymousClass001.A0l(31);
                                sbA0l.append("Timing out request: ");
                                Log.w("MessengerIpcClient", AbstractC93734aB.A1A(sbA0l, i2));
                                sparseArray2.remove(i2);
                                C4SS c4ss = new C4SS("Timed out waiting for response");
                                c4ss.errorCode = 3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c4ne2.A01(c4ss);
                                anonymousClass4132.A00();
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    String.valueOf(String.valueOf(c4ne));
                }
                Context context = anonymousClass412.A02;
                Messenger messenger = anonymousClass413.A02;
                Message messageObtain = Message.obtain();
                messageObtain.what = c4ne.A00;
                messageObtain.arg1 = i;
                messageObtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", c4ne.A03());
                bundle.putString("pkg", context.getPackageName());
                bundle.putBundle("data", c4ne.A02);
                messageObtain.setData(bundle);
                try {
                    C5II c5ii = anonymousClass413.A01;
                    Messenger messenger2 = c5ii.A00;
                    if (messenger2 == null) {
                        zzm zzmVar = c5ii.A01;
                        if (zzmVar != null) {
                            messenger2 = zzmVar.A00;
                            if (messenger2 == null) {
                                thA0P = AnonymousClass001.A0R("send");
                            }
                        } else {
                            thA0P = AnonymousClass001.A0P("Both messengers are null");
                        }
                        throw thA0P;
                    }
                    messenger2.send(messageObtain);
                } catch (RemoteException e) {
                    anonymousClass413.A01(2, e.getMessage());
                }
            }
        }
    }
}
