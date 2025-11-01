package p000X;

import android.graphics.Bitmap;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;

/* loaded from: classes7.dex */
public final class H60 implements InterfaceC44471KxD {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ SendTamXMAMessageParams A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public H60(C273418w c273418w, SendTamXMAMessageParams sendTamXMAMessageParams, String str, String str2, String str3, long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
        this.A04 = str;
        this.A03 = sendTamXMAMessageParams;
        this.A06 = str2;
        this.A05 = str3;
        this.A02 = c273418w;
    }

    private final void A00(String str, Bitmap bitmap) {
        Integer numValueOf;
        C0M4 c0m4 = this.A02.A00;
        C37781kC c37781kC = (C37781kC) c0m4.get();
        long j = this.A01;
        long j2 = this.A00;
        String str2 = this.A04;
        SendTamXMAMessageParams sendTamXMAMessageParams = this.A03;
        int i = sendTamXMAMessageParams.A01;
        int i2 = sendTamXMAMessageParams.A00;
        String str3 = sendTamXMAMessageParams.A07;
        String str4 = sendTamXMAMessageParams.A09;
        Long l = sendTamXMAMessageParams.A05;
        String str5 = sendTamXMAMessageParams.A0H;
        String str6 = sendTamXMAMessageParams.A0I;
        Integer num = sendTamXMAMessageParams.A03;
        Integer num2 = sendTamXMAMessageParams.A04;
        String strA00 = GM2.A00(Bitmap.CompressFormat.JPEG, bitmap, (C37781kC) c0m4.get(), 100);
        if (strA00 == null) {
            strA00 = "";
        }
        Integer numValueOf2 = null;
        if (bitmap != null) {
            numValueOf = Integer.valueOf(bitmap.getHeight());
            numValueOf2 = Integer.valueOf(bitmap.getWidth());
        } else {
            numValueOf = null;
        }
        c37781kC.A0L(null, l, num, num2, numValueOf, numValueOf2, null, str2, str3, str4, str4, str5, str6, "", strA00, str, null, this.A06, this.A05, null, i, i2, j, j2);
    }

    @Override // p000X.InterfaceC44471KxD
    public void BQH(Throwable th) {
        C18960nH.A0N("QuicksnapReplyMessageSendBinder", "Fail to fetch quicksnap preview.", ECH.A10(null, th));
        A00("image/jpeg", null);
    }

    @Override // p000X.InterfaceC44471KxD
    public void BR2(Bitmap bitmap, C2D2 c2d2, String str) {
        C24750yX.A0I(bitmap, str);
        A00(str, bitmap);
    }
}
