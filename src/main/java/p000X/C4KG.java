package p000X;

/* renamed from: X.4KG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4KG extends C0JW {
    public long A00;
    public long A01;
    public long A02;
    public C4QI A03;
    public Long A04;
    public Long A05;
    public Long A06;
    public Long A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MsysNotification(messageTimeStampMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadPk=");
        sbA0k.append(this.A07);
        sbA0k.append(", consistentThreadFbid=");
        sbA0k.append(this.A04);
        sbA0k.append(", messagePk=");
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC56223RyW.A00(0));
        sbA0k.append(this.A0B);
        sbA0k.append(", senderContactPk=");
        sbA0k.append(this.A06);
        sbA0k.append(", notificationId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", notificationType=");
        sbA0k.append(this.A02);
        sbA0k.append(", notifRenderType=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(14));
        sbA0k.append(this.A08);
        sbA0k.append(", isMention=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isEphemeral=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isSilentPush=");
        sbA0k.append(false);
        sbA0k.append(", isGroupThread=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isInteropThread=");
        sbA0k.append(this.A0F);
        sbA0k.append(", messageTraceId=");
        sbA0k.append(this.A09);
        sbA0k.append(", isDirectNotification=");
        sbA0k.append(this.A0C);
        sbA0k.append(", attachment=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
