package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1Dr */
/* loaded from: classes2.dex */
public final class C28301Dr implements C4EB {
    public boolean A00 = false;
    public final C63012tB A01;
    public final IntentFilter A02;
    public final Handler A03;
    public final /* synthetic */ C4DX A04;

    public C28301Dr(IntentFilter intentFilter, Handler handler, C4DX c4dx, Map map) {
        this.A04 = c4dx;
        this.A01 = new C63012tB(map.entrySet().iterator()) { // from class: X.1Ds
            public final /* synthetic */ C4DX A01;
            public final /* synthetic */ Class A02;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C28311Ds(C4DX c4dx2, Class cls, Iterator it) {
                super(it);
                c4dx = c4dx2;
                cls = cls;
            }

            @Override // p000X.AbstractC09500La
            public String A03() {
                return AbstractC10760Rg.A0x(cls.getName(), " (making use of ", AnonymousClass001.A0Y(this), ")");
            }

            @Override // p000X.AbstractC09500La
            public boolean A05(Context context, Intent intent) {
                return this.A00.BaV();
            }
        };
        this.A02 = intentFilter;
        this.A03 = handler;
    }

    @Override // p000X.C4EB
    public synchronized boolean BaV() {
        return this.A00;
    }

    @Override // p000X.C4EB
    public synchronized void Cm1() {
        C4DX c4dx;
        C63012tB c63012tB;
        Handler handler;
        if (!this.A00) {
            IntentFilter intentFilter = this.A02;
            if (intentFilter == null) {
                C63012tB c63012tB2 = this.A01;
                synchronized (c63012tB2) {
                    intentFilter = ((C0ym) c63012tB2).A00;
                    if (intentFilter == null) {
                        intentFilter = new IntentFilter();
                        C0SJ c0sj = ((C0ym) c63012tB2).A01;
                        if (c0sj == null) {
                            C24750yX.A0O("actionMap");
                            throw C0RU.createAndThrow();
                        }
                        int size = c0sj.size() - 1;
                        if (size >= 0) {
                            int i = 0;
                            while (true) {
                                intentFilter.addAction((String) c0sj.A04(i));
                                if (i == size) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                        ((C0ym) c63012tB2).A00 = intentFilter;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 >= intentFilter.countActions()) {
                    break;
                }
                if (!intentFilter.getAction(i2).contains("com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP")) {
                    i2++;
                } else if (this.A03 == null) {
                    c4dx = this.A04;
                    c63012tB = this.A01;
                    handler = c4dx.A00;
                }
            }
            c4dx = this.A04;
            c63012tB = this.A01;
            handler = this.A03;
            c4dx.A01(c63012tB, intentFilter, handler);
            this.A00 = true;
        }
    }

    @Override // p000X.C4EB
    public synchronized void DGl() {
        try {
            if (this.A00) {
                this.A04.A00(this.A01);
                this.A00 = false;
            }
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("BaseFbBroadcastManager", "Attempting to unregister broadcast receiver which was not registered", e);
        }
    }
}
