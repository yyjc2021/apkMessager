package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import java.io.File;

/* renamed from: X.4g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96804g6 implements C45X, C4H3 {
    public int A00;
    public int A01;
    public Context A02;
    public FbUserSession A03;
    public Process A04;
    public File A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.4g6) */
    public static final synchronized void A00(C96804g6 c96804g6) {
        synchronized (c96804g6) {
            if (c96804g6.A04 == null && !c96804g6.A08) {
                c96804g6.A08 = true;
                new Thread(new RunnableC49982O7c(c96804g6), "logcat-manager").start();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.4g6) */
    public static final synchronized void A01(C96804g6 c96804g6) {
        synchronized (c96804g6) {
            c96804g6.A07 = false;
            Process process = c96804g6.A04;
            if (process != null) {
                process.destroy();
                c96804g6.A04 = null;
            }
        }
    }

    @Override // p000X.C4H3
    public synchronized void AG0() {
        A01(this);
    }

    @Override // p000X.C45X
    public String BEC() {
        return this.A06;
    }

    @Override // p000X.C45X
    public synchronized void init() {
        int iA03 = C0DX.A03(-568789814);
        final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        interfaceC90164IoA08.A5Y(new C4EA() { // from class: X.4g8
            @Override // p000X.C4EA
            public int Afn() {
                return 77189;
            }

            @Override // p000X.C4EA
            public void Bx0() {
                C96804g6 c96804g6 = this.A00;
                boolean zA1V = C18N.A1V(C1DO.A07, interfaceC90164IoA08, 36324269294114264L);
                c96804g6.A07 = zA1V;
                if (zA1V) {
                    C96804g6.A00(c96804g6);
                } else {
                    C96804g6.A01(c96804g6);
                }
            }
        });
        boolean zA1P = C18P.A1P(114739);
        this.A07 = zA1P;
        if (zA1P) {
            A00(this);
        } else {
            A01(this);
        }
        C0DX.A09(1729313102, iA03);
    }
}
