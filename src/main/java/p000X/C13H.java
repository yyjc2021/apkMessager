package p000X;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.13H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C13H {
    public final C14F A00;
    public final boolean A01;
    public final /* synthetic */ C13J A02;

    public C13H(C13J c13j, C14F c14f, boolean z) {
        this.A02 = c13j;
        this.A00 = c14f;
        this.A01 = z;
    }

    public static void A00(C13H c13h) throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
        C13J c13j = c13h.A02;
        if (c13j.A13 == c13h.A00) {
            C18960nH.A0F(c13j.A0d, "Preemptive connection succeeded, switch to new connection");
            c13j.A0A(c13j.A12, C14T.A0B, C0RG.A0j);
            C13J.A04(c13j);
        }
    }
}
