package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.DUb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28307DUb implements InterfaceC30092E8e {
    public final /* synthetic */ BOE A00;
    public final /* synthetic */ E7V A01;
    public final /* synthetic */ C22709Aq9 A02;
    public final /* synthetic */ ImmutableList A03;

    public C28307DUb(BOE boe, E7V e7v, C22709Aq9 c22709Aq9, ImmutableList immutableList) {
        this.A02 = c22709Aq9;
        this.A00 = boe;
        this.A03 = immutableList;
        this.A01 = e7v;
    }

    @Override // p000X.InterfaceC30092E8e
    public final void CPe(boolean z, Throwable th) {
        C22709Aq9 c22709Aq9 = this.A02;
        if (!z) {
            C22709Aq9.A01(c22709Aq9, th);
            return;
        }
        C22709Aq9.A00(this.A00, this.A01, c22709Aq9, this.A03);
    }
}
