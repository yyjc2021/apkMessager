package p000X;

/* renamed from: X.0bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC13350bh {
    public InterfaceC13250bX[] A00;

    public void A00(C13320be c13320be) {
        if (c13320be.A0C) {
            for (InterfaceC13250bX interfaceC13250bX : this.A00) {
                interfaceC13250bX.BkD(c13320be);
            }
            c13320be.A0C = false;
            return;
        }
        if (c13320be.A0B) {
            for (InterfaceC13250bX interfaceC13250bX2 : this.A00) {
                interfaceC13250bX2.Bk8(c13320be);
            }
            c13320be.A0B = false;
        }
    }
}
