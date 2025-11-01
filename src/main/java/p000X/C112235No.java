package p000X;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5No, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112235No extends C7M2 implements InterfaceC112105Nb {
    public MailboxCallback A00;
    public MailboxOrca$ThreadViewDataObserverCallback A01;
    public C5OS A02;
    public C112265Nr A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C112135Ne A08;
    public final C112225Nn A09;
    public final ExecutorService A0A;
    public final AtomicBoolean A0B;
    public final boolean A0C;
    public final AnonymousClass289 A0D;

    public C112235No(FbUserSession fbUserSession, C112135Ne c112135Ne, C112225Nn c112225Nn, ExecutorService executorService) {
        C24750yX.A0G(executorService, 3);
        this.A04 = fbUserSession;
        this.A09 = c112225Nn;
        this.A0A = executorService;
        this.A08 = c112135Ne;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 98354);
        this.A07 = C273518x.A00(68032);
        this.A06 = C273518x.A00(65876);
        this.A03 = AbstractC112245Np.A00;
        this.A0B = new AtomicBoolean();
        this.A0C = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039266264L);
        this.A0D = AbstractC112245Np.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007c A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:3:0x0008, B:13:0x002c, B:15:0x0038, B:16:0x0043, B:18:0x0046, B:19:0x0047, B:63:0x010e, B:64:0x010f, B:23:0x0058, B:24:0x005a, B:26:0x005d, B:29:0x0061, B:31:0x0067, B:33:0x006b, B:40:0x007c, B:42:0x008f, B:45:0x00a2, B:49:0x00c4, B:53:0x00d1, B:54:0x00d2, B:56:0x00f0, B:57:0x00f9, B:34:0x006e, B:36:0x0074, B:38:0x0078, B:17:0x0044, B:25:0x005b, B:46:0x00a3, B:48:0x00a7, B:52:0x00cf), top: B:72:0x0008, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[Catch: all -> 0x010d, TRY_ENTER, TryCatch #2 {, blocks: (B:17:0x0044, B:25:0x005b, B:46:0x00a3, B:48:0x00a7, B:52:0x00cf), top: B:75:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C112235No c112235No, int i) {
        int i2;
        C112265Nr c112265Nr;
        C112415Ol c112415Ol;
        int i3;
        int i4;
        C112415Ol c112415Ol2;
        C112265Nr c112265Nr2;
        C02M.A05("MailboxThreadDataSource.requestFetchInternal", -706688593);
        try {
            try {
                String strA00 = AbstractC130696Cx.A00(i);
                if (i == 0) {
                    i2 = 1;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                C02M.A00(820586097);
                                i4 = -1478161514;
                            } else {
                                C02M.A00(-416179156);
                                i4 = 607545147;
                            }
                            C02M.A00(i4);
                            return;
                        }
                        C02M.A05("MailboxThreadSource#requestFetch_refresh_cache", -267862539);
                        if (!c112235No.A0C) {
                            c112235No.A08.A05(C0RG.A00, strA00, c112235No.A09.A00);
                        }
                        synchronized (c112235No) {
                            c112265Nr2 = c112235No.A03;
                        }
                        A01(c112235No, c112265Nr2);
                        C02M.A00(-1318874096);
                        i4 = -1247772897;
                        C02M.A00(i4);
                        return;
                    }
                    i2 = 0;
                }
                C112225Nn c112225Nn = c112235No.A09;
                synchronized (c112235No) {
                    c112265Nr = c112235No.A03;
                }
                if (i2 != 0) {
                    C5O7 c5o7 = (C5O7) c112265Nr.A04;
                    if (c5o7 != null && (c112415Ol2 = c5o7.A06) != null) {
                        i3 = c112415Ol2.A00;
                        if (i3 != 4) {
                            C02M.A05(AbstractC10760Rg.A0k("MailboxThreadSource#requestFetch_", strA00, "_cache"), -1404611520);
                            if (!c112235No.A0C) {
                                c112235No.A08.A05(C0RG.A0C, strA00, c112225Nn.A00);
                            }
                            C02M.A00(1947312459);
                            i4 = -962881445;
                        }
                        C02M.A00(i4);
                        return;
                    }
                    synchronized (c112235No) {
                        C5OS c5os = c112235No.A02;
                        if (c5os == null) {
                            C18960nH.A0F("MailboxThreadDataSource", "Fetch was requested before thread source was started");
                            C02M.A05(AbstractC10760Rg.A0k("MailboxThreadSource#requestFetch_", strA00, "_fail"), 834129965);
                            c112235No.A08.A05(C0RG.A0N, strA00, c112225Nn.A00);
                            C02M.A00(-2095603854);
                            i4 = -1824332057;
                        } else {
                            C112265Nr c112265Nr3 = c112235No.A03;
                            C02M.A05(AbstractC10760Rg.A0k("MailboxThreadSource#requestFetch_", strA00, "_cacheThenLoadMoreFromDB"), -1036211627);
                            A01(c112235No, new C112265Nr(c112265Nr3.A04, null, 1));
                            if (!c112235No.A0C) {
                                c112235No.A08.A05(C0RG.A01, strA00, c112225Nn.A00);
                            }
                            c5os.A02(i2);
                            C02M.A00(-763379807);
                            i4 = -701131914;
                        }
                    }
                    C02M.A00(i4);
                    return;
                }
                C5O7 c5o72 = (C5O7) c112265Nr.A04;
                if (c5o72 != null && (c112415Ol = c5o72.A06) != null) {
                    i3 = c112415Ol.A01;
                    if (i3 != 4) {
                    }
                    C02M.A00(i4);
                    return;
                }
                synchronized (c112235No) {
                }
            } catch (Throwable th) {
                C02M.A00(-870968173);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(328528936);
            throw th2;
        }
    }

    public static final void A01(C112235No c112235No, C112265Nr c112265Nr) {
        C02M.A05("MailboxThreadDataSource.setAndNotifyLastResponse", 1064324214);
        try {
            synchronized (c112235No) {
                c112235No.A03 = c112265Nr;
            }
            c112235No.A09(new C112255Nq(c112265Nr));
            C02M.A00(235280849);
        } catch (Throwable th) {
            C02M.A00(256853050);
            throw th;
        }
    }

    public static void A02(AnonymousClass794 anonymousClass794, C112225Nn c112225Nn, Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(", thread type: ");
        sb.append(c112225Nn.A03);
        sb.append(", thread key: ");
        sb.append(c112225Nn.A07);
        sb.append(", observer size : ");
        sb.append(anonymousClass794.A00.size());
        C18960nH.A0F("MailboxThreadDataSource", sb.toString());
    }

    @Override // p000X.AnonymousClass794, p000X.InterfaceC163977lN
    public void A6p(HOW how) {
        C24750yX.A0G(how, 0);
        super.A6p(how);
        C112225Nn c112225Nn = this.A09;
        if (c112225Nn.A0E) {
            A02(this, c112225Nn, how, "addObserver: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.InterfaceC22134AgK
    public void AFN(boolean z) {
        C5OS c5os;
        C112415Ol c112415Ol;
        if (!z) {
            synchronized (this) {
                C5O7 c5o7 = (C5O7) this.A03.A04;
                if (c5o7 == null || (c112415Ol = c5o7.A06) == null || c112415Ol.A00 != 4) {
                }
            }
            return;
        }
        synchronized (this) {
            c5os = this.A02;
            if (c5os == null) {
                C18960nH.A0F("MailboxThreadDataSource", "Clearing anchor was requested before the source was started.");
                return;
            }
        }
        c5os.A04(null);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0D;
    }

    @Override // p000X.AnonymousClass794, p000X.InterfaceC163977lN
    public void Cp8(HOW how) {
        C24750yX.A0G(how, 0);
        super.Cp8(how);
        C112225Nn c112225Nn = this.A09;
        if (c112225Nn.A0E) {
            A02(this, c112225Nn, how, "removeObserver: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(final int i) {
        if (!C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper()) || i == 2) {
            A00(this, i);
        } else {
            this.A0A.execute(new Runnable() { // from class: X.83p
                public static final String __redex_internal_original_name = "MailboxThreadDataSource$requestFetch$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C112235No.A00(this.A01, i);
                }
            });
        }
    }

    @Override // p000X.InterfaceC22134AgK
    public void DHY(String str) {
        C24750yX.A0G(str, 0);
        synchronized (this) {
            C5OS c5os = this.A02;
            if (c5os == null) {
                C18960nH.A0F("MailboxThreadDataSource", "Anchoring was requested before the source was started.");
            } else {
                c5os.A04(str);
            }
        }
    }
}
