package p000X;

import android.app.PendingIntent;
import java.util.List;

/* renamed from: X.37H, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37H extends C3LD {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public PendingIntent A05;
    public List A06;
    public List A07;
    public List A08;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C3LD) {
                C37H c37h = (C37H) ((C3LD) obj);
                if (this.A00 == c37h.A00 && this.A01 == c37h.A01 && this.A02 == c37h.A02 && this.A03 == c37h.A03 && this.A04 == c37h.A04) {
                    List list = this.A06;
                    List list2 = c37h.A06;
                    if (list != null ? list.equals(list2) : list2 == null) {
                        List list3 = this.A07;
                        List list4 = c37h.A07;
                        if (list3 != null ? list3.equals(list4) : list4 == null) {
                            PendingIntent pendingIntent = this.A05;
                            PendingIntent pendingIntent2 = c37h.A05;
                            if (pendingIntent != null ? pendingIntent.equals(pendingIntent2) : pendingIntent2 == null) {
                                List list5 = this.A08;
                                List list6 = c37h.A08;
                                if (list5 != null ? list5.equals(list6) : list6 == null) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = ((((this.A00 ^ 1000003) * 1000003) ^ this.A01) * 1000003) ^ this.A02;
        long j = this.A03;
        long j2 = this.A04;
        int iA00 = ((((((((((i * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ AnonymousClass001.A00(this.A06)) * 1000003) ^ AnonymousClass001.A00(this.A07)) * 1000003) ^ AnonymousClass001.A00(this.A05)) * 1000003;
        List list = this.A08;
        return iA00 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        long j = this.A03;
        long j2 = this.A04;
        String strValueOf = String.valueOf(this.A06);
        String strValueOf2 = String.valueOf(this.A07);
        String strValueOf3 = String.valueOf(this.A05);
        String strValueOf4 = String.valueOf(this.A08);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SplitInstallSessionState{sessionId=");
        sbA0k.append(i);
        sbA0k.append(", status=");
        sbA0k.append(i2);
        sbA0k.append(", errorCode=");
        sbA0k.append(i3);
        sbA0k.append(", bytesDownloaded=");
        sbA0k.append(j);
        sbA0k.append(", totalBytesToDownload=");
        sbA0k.append(j2);
        sbA0k.append(", moduleNamesNullable=");
        sbA0k.append(strValueOf);
        sbA0k.append(", languagesNullable=");
        sbA0k.append(strValueOf2);
        sbA0k.append(", resolutionIntent=");
        sbA0k.append(strValueOf3);
        sbA0k.append(", splitFileIntents=");
        sbA0k.append(strValueOf4);
        return C18O.A0n(sbA0k);
    }
}
