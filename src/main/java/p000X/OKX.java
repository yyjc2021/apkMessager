package p000X;

import android.content.Context;
import android.os.RemoteException;
import com.facebook.browser.lite.extensions.autofill.base.actionhandler.datafetch.DataFetchActionHandler$fetchContactEntries$1;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public final class OKX extends Thread {
    public static final String __redex_internal_original_name = "AutofillControllerBase$4";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ LV2 A01;

    public OKX(Context context, LV2 lv2) {
        this.A01 = lv2;
        this.A00 = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (NDW.A06 == null) {
            C48138MuQ c48138MuQ = (C48138MuQ) C272118f.A01(131607);
            ((FBPayMessengerConfig) C273418w.A0D(c48138MuQ.A00)).A01();
            MT9 mt9 = (MT9) c48138MuQ.A04.getValue();
            C24750yX.A0G(mt9, 0);
            String str = "managerInstance";
            if (NDW.A06 != null) {
                NDW ndw = NDW.A06;
                if (ndw != null) {
                    MT9 mt92 = ndw.A00;
                    if (mt92 == null) {
                        str = "appConfig";
                    } else if (mt92 != mt9) {
                        throw AnonymousClass001.A0P(" W3CConfig is already initialized for the app");
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            ReentrantLock reentrantLock = NDW.A05;
            reentrantLock.lock();
            try {
                if (NDW.A06 == null) {
                    NDW.A06 = new NDW();
                    NDW ndw2 = NDW.A06;
                    if (ndw2 == null) {
                        C24750yX.A0O("managerInstance");
                        throw C0RU.createAndThrow();
                    }
                    ndw2.A00 = mt9;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        NG9 ng9 = this.A01.A00;
        Mb1.A00(ng9);
        C24750yX.A0G(ng9, 0);
        DataFetchActionHandler$fetchContactEntries$1 dataFetchActionHandler$fetchContactEntries$1 = new DataFetchActionHandler$fetchContactEntries$1(ng9);
        boolean zA1V = C18N.A1V(C1DO.A0A, ng9.A0D.A00, 36311727997259452L);
        NOT notA00 = NOT.A00();
        if (zA1V) {
            NOT.A01(new LUK(notA00, dataFetchActionHandler$fetchContactEntries$1), notA00);
            return;
        }
        BrowserLiteCallback browserLiteCallback = notA00.A04;
        if (browserLiteCallback != null) {
            try {
                browserLiteCallback.ATS(dataFetchActionHandler$fetchContactEntries$1);
            } catch (RemoteException e) {
                C18960nH.A0J("BrowserLiteCallbacker", "Error in fetchAutofillContactData", e);
            }
        }
    }
}
