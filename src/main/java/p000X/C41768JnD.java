package p000X;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.provider.Settings;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.JnD */
/* loaded from: classes8.dex */
public final class C41768JnD {
    public static C41768JnD A06;
    public int A00;
    public Context A01;
    public ContentObserver A02;
    public AudioManager A03;
    public List A04;
    public C0K4 A05;

    public static final void A00(C41768JnD c41768JnD) {
        boolean z;
        int streamVolume = c41768JnD.A03.getStreamVolume(3);
        if (!A01(c41768JnD)) {
            int i = c41768JnD.A00;
            if (i != -1 && streamVolume > i) {
                z = true;
                c41768JnD.A04(z);
            }
        } else if (streamVolume == c41768JnD.A03.getStreamMinVolume(3)) {
            z = false;
            c41768JnD.A04(z);
        }
        c41768JnD.A00 = streamVolume;
    }

    public static boolean A01(C41768JnD c41768JnD) {
        return ((AtomicBoolean) c41768JnD.A05.getValue()).get();
    }

    public final void A02(InterfaceC44390Kvt interfaceC44390Kvt) {
        this.A04.add(interfaceC44390Kvt);
        if (this.A04.isEmpty() || this.A02 != null) {
            return;
        }
        this.A02 = new C37037HhW(AnonymousClass001.A09(), this, 3);
        A00(this);
        ContentObserver contentObserver = this.A02;
        if (contentObserver != null) {
            this.A01.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, contentObserver);
        }
    }

    public final void A03(InterfaceC44390Kvt interfaceC44390Kvt) {
        ContentObserver contentObserver;
        C24750yX.A0G(interfaceC44390Kvt, 0);
        this.A04.remove(interfaceC44390Kvt);
        if (!this.A04.isEmpty() || (contentObserver = this.A02) == null) {
            return;
        }
        this.A01.getContentResolver().unregisterContentObserver(contentObserver);
        this.A02 = null;
    }

    public final void A04(boolean z) {
        if (z != A01(this)) {
            ((AtomicBoolean) this.A05.getValue()).set(z);
            if (z && this.A03.getStreamVolume(3) == this.A03.getStreamMinVolume(3)) {
                this.A03.setStreamVolume(3, this.A03.getStreamMinVolume(3) + 1, 0);
            }
            Iterator it = this.A04.iterator();
            while (it.hasNext()) {
                ((InterfaceC44390Kvt) it.next()).BqM(A01(this));
            }
        }
    }
}
