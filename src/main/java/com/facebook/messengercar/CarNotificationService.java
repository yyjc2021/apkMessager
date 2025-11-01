package com.facebook.messengercar;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.concurrent.Executor;
import p000X.A6P;
import p000X.AbstractC272018e;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C117575fp;
import p000X.C180528eM;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C272118f;
import p000X.C273618z;
import p000X.C28231Dh;
import p000X.C36611i3;
import p000X.C45E;
import p000X.C5QQ;
import p000X.HDI;
import p000X.InterfaceC90234Iy;
import p000X.L9B;

/* loaded from: classes4.dex */
public class CarNotificationService extends L9B {
    public C45E A00;
    public C117575fp A01;
    public A6P A02;
    public C5QQ A03;
    public Executor A04;
    public C273618z A05;

    public CarNotificationService() {
        super("CarNotificationService");
    }

    @Override // p000X.L9B
    public void A02() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(this, 65552);
        this.A05 = (C273618z) C272118f.A01(67309);
        this.A00 = (C45E) AbstractC272018e.A07(this, 66317);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A01 = (C117575fp) C1C7.A04(fbUserSessionA06, 49297);
        this.A02 = (A6P) C28231Dh.A01(this, 69572);
        this.A03 = (C5QQ) C1C7.A04(fbUserSessionA06, 49653);
        this.A04 = (Executor) C272118f.A01(16398);
    }

    @Override // p000X.L9B
    public void A03(Intent intent) {
        int iA04 = C0DX.A04(-1950282224);
        this.A05.A02();
        AnonymousClass066.A00(intent);
        ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("thread_key");
        String action = intent.getAction();
        if (action.equals("read_thread")) {
            C117575fp c117575fp = this.A01;
            ThreadSummary threadSummaryA05 = ((C36611i3) c117575fp.A02.get()).A05(threadKey);
            if (threadSummaryA05 != null) {
                C117575fp.A01(threadSummaryA05, c117575fp, true, true);
            } else {
                ((C180528eM) c117575fp.A04.get()).A06(threadKey);
            }
            this.A00.AFz(threadKey, "ReadThreadCarNotification");
        } else if (action.equals("reply")) {
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            this.A04.execute(new HDI(this.A02.A0J(C18O.A0C().A02(), threadKey, (resultsFromIntent != null ? resultsFromIntent.getCharSequence("voice_reply") : null).toString()), this));
        }
        C0DX.A0A(1438500761, iA04);
    }
}
