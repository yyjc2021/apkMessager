package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Gdo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34696Gdo implements C4G2 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C34679GdX A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C34696Gdo(C34679GdX c34679GdX, SettableFuture settableFuture, String str, int i, boolean z, boolean z2) {
        this.A01 = c34679GdX;
        this.A00 = i;
        this.A04 = z;
        this.A05 = z2;
        this.A03 = str;
        this.A02 = settableFuture;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        C29R c29r = (C29R) obj2;
        C24750yX.A0G(c29r, 1);
        this.A02.setException(c29r.A00);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        C37091iv c37091iv = (C37091iv) obj2;
        C24750yX.A0G(c37091iv, 1);
        ImmutableList immutableList = c37091iv.A02.A01;
        C34679GdX c34679GdX = this.A01;
        int i = this.A00;
        boolean z = this.A04;
        boolean z2 = this.A05;
        C34679GdX.A00(c34679GdX, immutableList, this.A02, this.A03, i, z, z2);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
    }
}
