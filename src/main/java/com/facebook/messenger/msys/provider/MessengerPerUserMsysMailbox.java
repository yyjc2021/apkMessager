package com.facebook.messenger.msys.provider;

import android.net.ConnectivityManager;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NotificationCenter;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1RO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C29931Lm;
import p000X.C2UB;
import p000X.C2UJ;
import p000X.C30761Pn;
import p000X.C30821Pt;
import p000X.C31381Sn;
import p000X.C4EB;
import p000X.C4GJ;
import p000X.C62912sz;
import p000X.InterfaceC76223ei;

/* loaded from: classes2.dex */
public final class MessengerPerUserMsysMailbox extends C4GJ {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C0M4 A06;
    public final C0M4 A08;
    public final String A09;
    public final boolean A0C;
    public volatile C31381Sn A0D;
    public volatile boolean A0E;
    public volatile boolean A0F;
    public volatile NotificationCenter mOldNotificationCenter;
    public final C0M4 A04 = new C271818c(68371);
    public final C0M4 A05 = new C271818c(66093);
    public final C0M4 A03 = new C271818c(67801);
    public final C0M4 A02 = new C271818c(67820);
    public final List A0B = new ArrayList();
    public final List A0A = new ArrayList();
    public volatile boolean A0G = true;
    public final C0M4 A07 = new C271918d(67523);

    public MessengerPerUserMsysMailbox(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A0C = fbUserSession == C19p.A07;
        Integer num = C1C7.A00;
        this.A06 = new C29931Lm(fbUserSession, 65851);
        this.A08 = new C29931Lm(fbUserSession, 66711);
        this.A09 = ((FbUserSessionImpl) fbUserSession).A02;
        this.A01 = new C29931Lm(fbUserSession, 67950);
    }

    public static void A00(MessengerPerUserMsysMailbox messengerPerUserMsysMailbox, Runnable runnable) {
        synchronized (messengerPerUserMsysMailbox) {
            messengerPerUserMsysMailbox.mOldNotificationCenter = null;
        }
        C30761Pn c30761Pn = (C30761Pn) messengerPerUserMsysMailbox.A06.get();
        synchronized (c30761Pn) {
            C30821Pt c30821Pt = (C30821Pt) C1C7.A04(c30761Pn.A02, 16600);
            synchronized (c30821Pt) {
                C1RO c1ro = (C1RO) c30821Pt.A02.get();
                synchronized (c1ro) {
                    c1ro.A00 = null;
                }
                c30821Pt.A00 = null;
            }
            c30761Pn.A00 = null;
        }
        messengerPerUserMsysMailbox.A02.get();
        synchronized (MPLSyncMonitor.class) {
            MPLSyncMonitor.mailbox = null;
        }
        C2UB c2ub = (C2UB) messengerPerUserMsysMailbox.A04.get();
        synchronized (c2ub) {
            if (!C2UB.A02(C1BN.A08(AbstractC272018e.A05(65552)), c2ub)) {
                if (c2ub.A0D != null) {
                    Object systemService = c2ub.A00.getSystemService("connectivity");
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    try {
                        ConnectivityManager.NetworkCallback networkCallback = c2ub.A0D;
                        C24750yX.A0F(networkCallback);
                        connectivityManager.unregisterNetworkCallback(networkCallback);
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        c2ub.A0D = null;
                        throw th;
                    }
                    c2ub.A0D = null;
                }
                if (c2ub.A0E != null) {
                    Execution.executeOnNetworkContext(new C2UJ(MqttNetworkSessionPlugin.get()), 0, 0L, false);
                    C4EB c4eb = c2ub.A0E;
                    C24750yX.A0F(c4eb);
                    c4eb.DGl();
                    c2ub.A0E = null;
                    if (c2ub.A0G != null) {
                        C4EB c4eb2 = c2ub.A0G;
                        C24750yX.A0F(c4eb2);
                        c4eb2.DGl();
                        c2ub.A0G = null;
                    }
                    if (c2ub.A0F != null) {
                        C4EB c4eb3 = c2ub.A0F;
                        C24750yX.A0F(c4eb3);
                        c4eb3.DGl();
                        c2ub.A0F = null;
                    }
                }
            }
        }
        runnable.run();
    }

    @NeverInline
    public static void A01(String str) {
        C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "%s cancelled for empty session", str);
    }

    @Override // p000X.C4GJ
    public String A04() {
        C31381Sn c31381Sn = this.A0D;
        if (c31381Sn == null) {
            return null;
        }
        return c31381Sn.A04();
    }

    @Override // p000X.C4GJ
    public boolean A05() {
        C31381Sn c31381Sn;
        if (this.A0C) {
            A01("isMailboxValid");
        } else {
            synchronized (this) {
                c31381Sn = this.A0D;
            }
            if (c31381Sn != null && c31381Sn.A05()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C4GJ
    public boolean A06(MailboxCallback mailboxCallback) {
        return A07(mailboxCallback);
    }

    @Override // p000X.C4GJ
    public boolean A07(MailboxCallback mailboxCallback) {
        if (this.A0C) {
            A01("runWithSlimMailboxSerialized");
            return false;
        }
        synchronized (this) {
            if (this.A0E) {
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "Ignore slim mailbox call after cleanup started. Stack: %s", Log.getStackTraceString(new RuntimeException()));
                return false;
            }
            C31381Sn c31381Sn = this.A0D;
            if (c31381Sn != null) {
                return c31381Sn.A07(mailboxCallback);
            }
            synchronized (this) {
                List list = this.A0B;
                list.add(mailboxCallback);
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "slim mailbox not ready, wait for init finish, size: %d", Integer.valueOf(list.size()));
            }
            return true;
        }
    }

    @Override // p000X.C4GJ
    public boolean A08(MailboxCallback mailboxCallback) {
        if (this.A0C) {
            A01("runWithMailbox");
            return false;
        }
        synchronized (this) {
            if (this.A0E) {
                C18960nH.A0F("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "Ignore mailbox call after cleanup started.");
                return false;
            }
            C31381Sn c31381Sn = this.A0D;
            if (c31381Sn != null) {
                return c31381Sn.A08(new C62912sz(this, mailboxCallback, 13));
            }
            synchronized (this) {
                List list = this.A0A;
                list.add(mailboxCallback);
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "mailbox not ready, wait for init finish, size: %d", Integer.valueOf(list.size()));
            }
            return true;
        }
    }

    @Override // p000X.C4GJ
    public boolean A09(MailboxCallback mailboxCallback) {
        if (this.A0C) {
            A01("runWithMailbox");
            return false;
        }
        synchronized (this) {
            if (this.A0E) {
                C18960nH.A0F("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "Ignore mailbox call after cleanup started.");
                return false;
            }
            C31381Sn c31381Sn = this.A0D;
            if (c31381Sn != null) {
                return c31381Sn.A09(new C62912sz(this, mailboxCallback, 13));
            }
            synchronized (this) {
                List list = this.A0A;
                list.add(mailboxCallback);
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "mailbox not ready, wait for init finish, size: %d", Integer.valueOf(list.size()));
            }
            return true;
        }
    }

    public void A0A(InterfaceC76223ei interfaceC76223ei) {
        if (this.A0C) {
            A01("addStoredProcedureChangedListener");
        } else {
            A09(new C62912sz(this, interfaceC76223ei, 14));
        }
    }
}
