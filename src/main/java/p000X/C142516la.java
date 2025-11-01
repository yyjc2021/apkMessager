package p000X;

import android.content.ContentResolver;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* renamed from: X.6la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142516la implements InterfaceC30157EAr {
    public EB8 A00;
    public C7m4 A01;
    public ImmutableList A02;
    public boolean A03;
    public final ContentResolver A04;
    public final AnonymousClass469 A05;
    public final Callable A06 = new CallableC142526lb(this, null);

    public C142516la(ContentResolver contentResolver, AnonymousClass469 anonymousClass469) {
        this.A04 = contentResolver;
        this.A05 = anonymousClass469;
    }

    public static final void A00(C142516la c142516la) {
        C7m4 c7m4;
        synchronized (c142516la) {
            if (c142516la.A03) {
                return;
            }
            c142516la.A03 = true;
            ListenableFuture listenableFutureSubmit = c142516la.A05.submit(c142516la.A06);
            C24750yX.A0C(listenableFutureSubmit);
            synchronized (c142516la) {
                c7m4 = c142516la.A01;
            }
            if (c7m4 != null) {
                c7m4.CC0();
            }
            C1E6.A0D(new C188778v3(c142516la, 5), listenableFutureSubmit);
        }
    }

    public static final void A01(C142516la c142516la, ImmutableList immutableList, Throwable th) {
        C7m4 c7m4;
        synchronized (c142516la) {
            c7m4 = c142516la.A01;
        }
        if (th != null) {
            if (c7m4 != null) {
                c7m4.C4H(th);
            }
        } else if (c7m4 == null) {
            synchronized (c142516la) {
                c142516la.A02 = immutableList;
            }
        } else {
            if (immutableList == null) {
                immutableList = C18N.A0c();
            }
            c7m4.CY6(immutableList);
        }
    }

    @Override // p000X.InterfaceC30157EAr
    public void APA() {
        A00(this);
    }

    @Override // p000X.InterfaceC30157EAr
    public synchronized void BTQ(EB8 eb8) {
        this.A00 = eb8;
        this.A02 = null;
        this.A03 = false;
        this.A01 = null;
    }

    @Override // p000X.InterfaceC30157EAr
    public synchronized boolean BYK() {
        return !this.A03;
    }

    @Override // p000X.InterfaceC30157EAr
    public void Clo() {
        synchronized (this) {
            this.A03 = false;
        }
        A00(this);
    }

    @Override // p000X.InterfaceC30157EAr
    public void Cwu(C7m4 c7m4) {
        synchronized (this) {
            this.A01 = c7m4;
            if (c7m4 == null) {
                return;
            }
            ImmutableList immutableList = this.A02;
            this.A02 = null;
            if (immutableList != null) {
                c7m4.CY6(immutableList);
            }
        }
    }

    @Override // p000X.InterfaceC30157EAr
    public synchronized boolean Cy1(EB8 eb8) {
        EB8 eb82 = this.A00;
        if (eb82 != null && eb82.equals(eb8)) {
            return false;
        }
        BTQ(eb8);
        return true;
    }
}
