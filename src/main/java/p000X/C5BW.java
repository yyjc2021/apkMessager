package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BW implements InterfaceC165347no {
    public int A00;
    public int A01;
    public C89744Gn A02;
    public C29T A03;
    public MigColorScheme A04;
    public CharSequence A05;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!(interfaceC162277iT instanceof C5BW)) {
            return false;
        }
        C5BW c5bw = (C5BW) interfaceC162277iT;
        return this.A04.equals(c5bw.A04) && this.A03.equals(c5bw.A03) && this.A02.equals(c5bw.A02) && this.A00 == c5bw.A00 && this.A01 == c5bw.A01;
    }
}
