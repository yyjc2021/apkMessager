package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.EMs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30429EMs extends MutableLiveData {
    public long A00;
    public FbUserSession A01;
    public C273418w A02;
    public C30396ELf A03;
    public InterfaceC76223ei A04;
    public C23K A05;
    public AtomicBoolean A06;
    public Function1 A07;
    public Function1 A08;

    public static final void A00(C30429EMs c30429EMs) {
        if (c30429EMs.A06.getAndSet(true)) {
            return;
        }
        C30396ELf c30396ELf = c30429EMs.A03;
        long j = c30429EMs.A00;
        C2BG c2bg = C2BG.A00;
        C24750yX.A0G(c2bg, 1);
        C1E6.A0D(ED8.A00(c30429EMs.A08, c30429EMs.A07, 18), new ELZ(c2bg, c30396ELf.A00, j).A00());
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        this.A05.A00(this.A04);
        A00(this);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        this.A05.A01(this.A04);
        this.A06.set(false);
    }
}
