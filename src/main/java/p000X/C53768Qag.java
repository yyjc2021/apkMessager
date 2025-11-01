package p000X;

import android.os.Handler;
import android.util.Log;
import java.util.List;
import java.util.UUID;

/* renamed from: X.Qag */
/* loaded from: classes10.dex */
public final class C53768Qag {
    public InterfaceC55691Rms A00;
    public C8F9 A01;
    public C53786QbC A02;
    public String A03;
    public volatile UUID A04;
    public volatile boolean A05;
    public volatile boolean A06;

    private void A00(final String str, final String str2) {
        Log.e("SessionManager", AbstractC10760Rg.A0x(str, " has been evicted. ", str2, " now owns the camera device"));
        int i = AbstractC54007Qlg.A00;
        AbstractC54007Qlg.A00(27, 0, AbstractC36435HSq.A0e(str, str2));
        C8F9 c8f9 = this.A01;
        List list = c8f9.A00;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            final InterfaceC55691Rms interfaceC55691Rms = (InterfaceC55691Rms) list.get(i2);
            C53786QbC c53786QbC = this.A02;
            Runnable runnable = new Runnable() { // from class: X.RTa
                public static final String __redex_internal_original_name = "SessionManager$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC55691Rms.CD8(str, str2);
                }
            };
            synchronized (c53786QbC) {
                Handler handler = c53786QbC.A00;
                if (handler != null) {
                    handler.post(runnable);
                } else {
                    C53958Qju.A00(runnable);
                }
            }
        }
        c8f9.A00();
        this.A00 = null;
    }

    private boolean A01(boolean z) {
        boolean zHasMessages;
        boolean zHasMessages2;
        if (this.A04 != null) {
            C53786QbC c53786QbC = this.A02;
            UUID uuid = this.A04;
            synchronized (c53786QbC) {
                if (uuid.equals(c53786QbC.A01)) {
                    Handler handler = c53786QbC.A03;
                    boolean zHasMessages3 = handler.hasMessages(0, uuid);
                    handler.removeCallbacksAndMessages(uuid);
                    Handler handler2 = c53786QbC.A00;
                    if (handler2 != null) {
                        zHasMessages = zHasMessages3 | handler2.hasMessages(0, uuid);
                        c53786QbC.A00.removeCallbacksAndMessages(uuid);
                    } else {
                        synchronized (C53958Qju.class) {
                            Handler handler3 = C53958Qju.A00;
                            zHasMessages2 = handler3.hasMessages(0, uuid);
                            handler3.removeCallbacksAndMessages(uuid);
                        }
                        zHasMessages = zHasMessages3 | zHasMessages2;
                    }
                } else {
                    zHasMessages = false;
                }
            }
        } else {
            zHasMessages = false;
        }
        this.A04 = UUID.randomUUID();
        this.A06 = z;
        C53786QbC c53786QbC2 = this.A02;
        UUID uuid2 = this.A04;
        synchronized (c53786QbC2) {
            c53786QbC2.A01 = uuid2;
        }
        return zHasMessages;
    }

    public UUID A02(Handler handler, String str, boolean z) {
        UUID uuid;
        C53786QbC c53786QbC = this.A02;
        synchronized (c53786QbC) {
            boolean z2 = this.A06;
            if (this.A05 && !z2) {
                A00(this.A03, str);
            }
            if (A01(z) && !z2) {
                A00(this.A03, str);
            }
            c53786QbC.A00 = handler;
            this.A03 = str;
            this.A05 = true;
            uuid = this.A04;
        }
        return uuid;
    }

    public void A03() {
        synchronized (this.A02) {
        }
    }

    public void A04(InterfaceC55691Rms interfaceC55691Rms) {
        synchronized (this.A02) {
            InterfaceC55691Rms interfaceC55691Rms2 = this.A00;
            if (interfaceC55691Rms2 != null) {
                this.A01.A02(interfaceC55691Rms2);
            }
            this.A00 = interfaceC55691Rms;
            this.A01.A01(interfaceC55691Rms);
        }
    }

    public boolean A05(UUID uuid) {
        C53786QbC c53786QbC = this.A02;
        synchronized (c53786QbC) {
            if (uuid != null) {
                if (this.A04 != null && uuid.equals(this.A04)) {
                    A01(false);
                    c53786QbC.A00 = null;
                    this.A00 = null;
                    this.A05 = false;
                    return true;
                }
            }
            return false;
        }
    }
}
