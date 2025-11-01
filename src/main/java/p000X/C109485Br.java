package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109485Br implements InterfaceC165347no {
    public int A00;
    public C29T A01;
    public MigColorScheme A02;
    public CharSequence A03;
    public String A04;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        if (!(interfaceC162277iT instanceof C109485Br)) {
            return false;
        }
        C109485Br c109485Br = (C109485Br) interfaceC162277iT;
        return C24750yX.areEqual(this.A04, c109485Br.A04) && C24750yX.areEqual(this.A02, c109485Br.A02) && this.A03 == c109485Br.A03;
    }
}
