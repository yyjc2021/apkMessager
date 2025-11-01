package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Future;

/* renamed from: X.Ffp */
/* loaded from: classes7.dex */
public final class C32949Ffp {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C41331rM A03;
    public C35326Gq8 A04;
    public Future A05;
    public Future A06;
    public volatile ImmutableList A07;
    public volatile ImmutableList A08;
    public volatile boolean A09;
    public volatile boolean A0A;
    public volatile G65 A0B;

    public final synchronized void A00(G65 g65) {
        Future future = this.A05;
        if (future != null) {
            future.cancel(true);
        }
        Future future2 = this.A06;
        if (future2 != null) {
            future2.cancel(true);
        }
        this.A0B = g65;
        if (!this.A07.isEmpty()) {
            this.A08 = this.A07;
        }
        this.A07 = ImmutableList.m410of();
        this.A09 = false;
        this.A0A = false;
    }
}
