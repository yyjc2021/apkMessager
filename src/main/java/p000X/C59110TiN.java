package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.List;

/* renamed from: X.TiN */
/* loaded from: classes11.dex */
public final class C59110TiN implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C1070651d A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Object A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ boolean A0F;
    public final /* synthetic */ boolean A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;
    public final /* synthetic */ boolean A0J;
    public final /* synthetic */ boolean A0K;
    public final /* synthetic */ boolean A0L;
    public final /* synthetic */ boolean A0M;
    public final /* synthetic */ boolean A0N;
    public final /* synthetic */ boolean A0O;
    public final /* synthetic */ boolean A0P;
    public final /* synthetic */ boolean A0Q;
    public final /* synthetic */ boolean A0R;
    public final /* synthetic */ boolean A0S;
    public final /* synthetic */ boolean A0T;
    public final /* synthetic */ boolean A0U;

    public C59110TiN(C1070751e c1070751e, C1070651d c1070651d, Number number, Object obj, String str, String str2, List list, double d, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
        this.A04 = c1070651d;
        this.A02 = i;
        this.A03 = c1070751e;
        this.A00 = d;
        this.A01 = i2;
        this.A07 = str;
        this.A06 = obj;
        this.A09 = list;
        this.A05 = number;
        this.A08 = str2;
        this.A0O = z;
        this.A0N = z2;
        this.A0T = z3;
        this.A0P = z4;
        this.A0R = z5;
        this.A0U = z6;
        this.A0M = z7;
        this.A0Q = z8;
        this.A0E = z9;
        this.A0H = z10;
        this.A0L = z11;
        this.A0B = z12;
        this.A0J = z13;
        this.A0C = z14;
        this.A0D = z15;
        this.A0K = z16;
        this.A0I = z17;
        this.A0G = z18;
        this.A0S = z19;
        this.A0A = z20;
        this.A0F = z21;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A02);
        C1070751e c1070751e = this.A03;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 99);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 0, "MCAMailboxSearch", "SdkQuerySearchAndroidMessengerUniversal", c56229RydA00);
    }
}
