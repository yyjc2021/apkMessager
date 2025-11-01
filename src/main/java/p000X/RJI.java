package p000X;

/* loaded from: classes10.dex */
public final class RJI implements InterfaceC55894Rrv {
    public int A00;
    public int A01;
    public int A02;
    public QS1 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final InterfaceC55947Rt1 A0A;
    public final C133336Oj A09 = new C133336Oj(new byte[10]);
    public int A03 = 0;

    public RJI(InterfaceC55947Rt1 interfaceC55947Rt1) {
        this.A0A = interfaceC55947Rt1;
    }

    private boolean A00(C6OJ c6oj, byte[] bArr, int i) {
        int iA05 = c6oj.A05();
        int i2 = this.A00;
        int iA07 = AbstractC50863Ofy.A07(i, i2, iA05);
        if (iA07 <= 0) {
            return true;
        }
        if (bArr == null) {
            c6oj.A0Y(iA07);
        } else {
            c6oj.A0a(bArr, i2, iA07);
        }
        int i3 = this.A00 + iA07;
        this.A00 = i3;
        return i3 == i;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:102:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0061 -> B:98:0x0032). Please report as a decompilation issue!!! */
    @Override // p000X.InterfaceC55894Rrv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHu(p000X.C6OJ r13, int r14) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.RJI.AHu(X.6OJ, int):void");
    }

    @Override // p000X.InterfaceC55894Rrv
    public void BTE(QS1 qs1, InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A04 = qs1;
        this.A0A.AM5(interfaceC56085Rva, c53979QkH);
    }

    @Override // p000X.InterfaceC55894Rrv
    public void CuS() {
        this.A03 = 0;
        this.A00 = 0;
        this.A08 = false;
        this.A0A.CuS();
    }
}
