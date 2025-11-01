package p000X;

/* renamed from: X.MYy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46978MYy {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A01, this.A04, this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MSGRetryEventData{");
        sbA0k.append("activityHandlerClass=");
        sbA0k.append(this.A01);
        sbA0k.append(", viewClass=");
        sbA0k.append(this.A04);
        sbA0k.append(", viewId=");
        sbA0k.append(this.A05);
        sbA0k.append(", eventModule=");
        sbA0k.append(this.A03);
        sbA0k.append(", eventClass=");
        sbA0k.append(this.A02);
        sbA0k.append(", eventTime=");
        sbA0k.append(this.A00);
        String strA0n = C18O.A0n(sbA0k);
        C24750yX.A0C(strA0n);
        return strA0n;
    }
}
