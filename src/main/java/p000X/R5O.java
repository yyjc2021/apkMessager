package p000X;

import android.net.Uri;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes10.dex */
public final class R5O implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ C1290166a A03;
    public final /* synthetic */ InterfaceC164947n1 A04;
    public final /* synthetic */ InterfaceC55862RrG A05;
    public final /* synthetic */ C1290566f A06;
    public final /* synthetic */ C51763P0z A07;
    public final /* synthetic */ C4KV A08;
    public final /* synthetic */ Integer A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ ScheduledExecutorService A0C;

    public R5O(Uri uri, C1290166a c1290166a, InterfaceC164947n1 interfaceC164947n1, InterfaceC55862RrG interfaceC55862RrG, C1290566f c1290566f, C51763P0z c51763P0z, C4KV c4kv, Integer num, String str, String str2, ScheduledExecutorService scheduledExecutorService, int i, long j) {
        this.A01 = j;
        this.A0A = str;
        this.A0B = str2;
        this.A04 = interfaceC164947n1;
        this.A00 = i;
        this.A05 = interfaceC55862RrG;
        this.A06 = c1290566f;
        this.A07 = c51763P0z;
        this.A09 = num;
        this.A02 = uri;
        this.A08 = c4kv;
        this.A03 = c1290166a;
        this.A0C = scheduledExecutorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        Long lValueOf;
        String str;
        Integer numValueOf;
        byte[] bArr4;
        int i;
        int i2;
        String str2;
        String str3 = (String) ((MailboxNullable) obj).value;
        long j = this.A01;
        String str4 = this.A0A;
        String str5 = this.A0B;
        if (str3 != null) {
            InterfaceC164947n1 interfaceC164947n1 = this.A04;
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(this.A00, "metadata_optimistic_file_existed");
            }
            this.A05.CIf(str3);
            return;
        }
        C1290566f c1290566f = this.A06;
        C51763P0z c51763P0z = this.A07;
        Integer num = this.A09;
        InterfaceC164947n1 interfaceC164947n12 = this.A04;
        int i3 = this.A00;
        Long l = c51763P0z.A03;
        String strA00 = AbstractC93724aA.A00(61);
        String str6 = null;
        if (l == null) {
            C18960nH.A0E(strA00, "message pk is empty");
            if (interfaceC164947n12 != null) {
                str2 = "metadata_message_pk_empty";
                interfaceC164947n12.markerPoint(i3, str2);
            }
        } else {
            Integer num2 = c51763P0z.A00;
            if (num2 == null) {
                C18960nH.A0E(strA00, "attachment type is empty");
                if (interfaceC164947n12 != null) {
                    str2 = "metadata_attachment_type_empty";
                    interfaceC164947n12.markerPoint(i3, str2);
                }
            } else {
                Long l2 = c51763P0z.A02;
                if (l2 == null) {
                    C18960nH.A0E(strA00, "message age is empty");
                    if (interfaceC164947n12 != null) {
                        str2 = "metadata_message_age_empty";
                        interfaceC164947n12.markerPoint(i3, str2);
                    }
                } else {
                    String str7 = num == C0RG.A01 ? c51763P0z.A07 : c51763P0z.A06;
                    Map map = c51763P0z.A0C;
                    C51762P0y c51762P0y = map != null ? (C51762P0y) AbstractC93744aC.A0h(map, AbstractC1291566q.A00(num)) : null;
                    long jLongValue = l.longValue();
                    if (c51762P0y != null) {
                        bArr = c51762P0y.A09;
                        bArr2 = c51762P0y.A07;
                        bArr3 = c51762P0y.A08;
                        lValueOf = Long.valueOf(c51762P0y.A03);
                        str = c51762P0y.A04;
                        numValueOf = Integer.valueOf(c51762P0y.A00);
                        bArr4 = c51762P0y.A0A;
                        str6 = c51762P0y.A06;
                    } else {
                        bArr = null;
                        bArr2 = null;
                        bArr3 = null;
                        lValueOf = null;
                        str = null;
                        numValueOf = null;
                        bArr4 = null;
                    }
                    String str8 = c51763P0z.A09;
                    String str9 = c51763P0z.A08;
                    Long l3 = c51763P0z.A04;
                    int iA00 = AbstractC1291566q.A00(num);
                    int iIntValue = num2.intValue();
                    long jLongValue2 = l2.longValue();
                    Integer num3 = c51763P0z.A01;
                    String str10 = c51763P0z.A0B;
                    boolean z = c51763P0z.A0D;
                    if (c51762P0y != null) {
                        i = c51762P0y.A02;
                        i2 = c51762P0y.A01;
                    } else {
                        i = -1;
                        i2 = -1;
                    }
                    C1291466p c1291466p = new C1291466p(false, numValueOf, num3, lValueOf, l3, null, str, str6, str8, str9, str7, null, "", null, null, str10, bArr, bArr2, bArr3, bArr4, iA00, iIntValue, i, i2, jLongValue, jLongValue2, false, z);
                    str6 = c1291466p;
                    if (this.A02 != null) {
                        if (interfaceC164947n12 != null) {
                            interfaceC164947n12.markerPoint(i3, "metadata_convert_success");
                        }
                        this.A05.CEK(c1291466p);
                        return;
                    }
                }
            }
        }
        Uri uri = this.A02;
        if (str6 == null && interfaceC164947n12 != null) {
            interfaceC164947n12.markerPoint(i3, "metadata_convert_fail");
        }
        if (uri == null && interfaceC164947n12 != null) {
            interfaceC164947n12.markerPoint(i3, "metadata_destination_uri_empty");
        }
        c1290566f.A02(this.A03, interfaceC164947n12, this.A05, this.A08, str4, str5, this.A0C, j);
    }
}
