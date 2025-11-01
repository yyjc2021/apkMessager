package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Gds */
/* loaded from: classes7.dex */
public final class C34700Gds implements C4EX {
    public static final long A07;
    public static final List A08;
    public Context A00;
    public C4G2 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public ListenableFuture A06;

    static {
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) "BASIC", (Object) "TIMESTAMP");
        C24750yX.A0C(immutableListM412of);
        A08 = immutableListM412of;
        A07 = TimeUnit.HOURS.toSeconds(2L);
    }

    @Override // p000X.C4EX
    public void AEA() {
        ListenableFuture listenableFuture = this.A06;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        if (c4g2 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
