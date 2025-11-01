package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143636nW {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final InterfaceC90164Io A04;
    public final InterfaceC22283Aj3 A05;
    public final InterfaceC163207k4 A06;
    public final C143596nS A07;
    public final Runnable A08;
    public final AtomicBoolean A09;
    public final AtomicReference A0A;
    public final AtomicReference A0B;

    public C143636nW(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22283Aj3 interfaceC22283Aj3, InterfaceC163207k4 interfaceC163207k4, C143596nS c143596nS, Runnable runnable) {
        C24750yX.A0G(c143596nS, 3);
        C24750yX.A0G(interfaceC163207k4, 4);
        C24750yX.A0G(interfaceC22283Aj3, 5);
        this.A00 = fbUserSession;
        this.A03 = threadKey;
        this.A07 = c143596nS;
        this.A06 = interfaceC163207k4;
        this.A05 = interfaceC22283Aj3;
        this.A08 = runnable;
        this.A02 = C273518x.A00(16424);
        this.A01 = C273518x.A00(147528);
        this.A09 = new AtomicBoolean();
        this.A0A = new AtomicReference();
        this.A0B = new AtomicReference();
        this.A04 = C1CO.A08();
    }

    public static final void A00(final FbUserSession fbUserSession, final C143636nW c143636nW, String str) {
        c143636nW.A0A.getAndSet(str);
        c143636nW.A05.Bgb("broadcast_message_seen_internal", str);
        ((InterfaceC88614Az) c143636nW.A01.A00.get()).DDo(C0RG.A0C, C0RG.A01, new Runnable() { // from class: X.7yF
            public static final String __redex_internal_original_name = "MailboxBroadcastSeenStateHandler$broadcastSeenOnIdle$1";

            @Override // java.lang.Runnable
            public final void run() {
                final C143636nW c143636nW2 = c143636nW;
                InterfaceC22283Aj3 interfaceC22283Aj3 = c143636nW2.A05;
                ThreadKey threadKey = c143636nW2.A03;
                interfaceC22283Aj3.Bgb("broadcast_seen_on_idle_runnable", threadKey.A0z());
                C143596nS c143596nS = c143636nW2.A07;
                ((C877146l) c143596nS.A00.A00.get()).A05(null, ((C112785Qg) c143596nS.A01.A00.get()).A01(threadKey)).addResultCallback(new C187358rd(interfaceC22283Aj3, 36));
                ((C1CI) c143636nW2.A02.A00.get()).A04(new Runnable() { // from class: X.7zx
                    public static final String __redex_internal_original_name = "MailboxBroadcastSeenStateHandler$broadcastSeenOnIdle$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c143636nW2.A08.run();
                    }
                });
            }
        }, "MARK_THREAD_AS_SEEN_JOB");
    }
}
