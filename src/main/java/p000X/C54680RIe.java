package p000X;

/* renamed from: X.RIe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54680RIe implements InterfaceC55771Rp6 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public int A00() {
        int i = this.A04;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        AbstractC116545dq.A04("AviStreamHeaderChunk", AbstractC10760Rg.A0Z("Found unsupported streamType fourCC: ", Integer.toHexString(i)));
        return -1;
    }

    @Override // p000X.InterfaceC55771Rp6
    public int getType() {
        return 1752331379;
    }
}
