package p000X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.60a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1277360a implements InterfaceC162507iq {
    public final C60S A00;
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();

    public C1277360a(C60S c60s) {
        this.A00 = c60s;
    }

    @Override // p000X.InterfaceC162507iq
    public /* bridge */ /* synthetic */ Object getValue() {
        C60S c60s = this.A00;
        return c60s.A05.A00((C60P) c60s.A03.getValue(), (C33901cz) c60s.A04.getValue());
    }
}
