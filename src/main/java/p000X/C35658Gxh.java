package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Gxh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35658Gxh implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C877146l A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C35658Gxh(C1070751e c1070751e, C877146l c877146l, Number number, Number number2, String str, int i, boolean z, boolean z2) {
        this.A02 = c877146l;
        this.A00 = i;
        this.A05 = str;
        this.A03 = number;
        this.A04 = number2;
        this.A06 = z;
        this.A07 = z2;
        this.A01 = c1070751e;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        MailboxSDKJNI.dispatchVOOOOZZ(19, obj, this.A05, this.A03, this.A04, this.A06, this.A07);
        this.A01.setResult(null);
    }
}
