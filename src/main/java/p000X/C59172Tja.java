package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Tja, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59172Tja implements InterfaceC50482OUt {
    public final /* synthetic */ SIP A00;

    public C59172Tja(SIP sip) {
        this.A00 = sip;
    }

    @Override // p000X.InterfaceC50482OUt
    public final void COL(ImmutableList immutableList) {
        SIP sip = this.A00;
        C1OF c1of = (C1OF) C273418w.A0D(sip.A07);
        if (sip.A02 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C1OF.A02(AnonymousClass001.A08("com.facebook.orca.ACTION_STICKER_SENT_FROM_STAR_TAB"), c1of);
    }
}
