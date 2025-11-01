package p000X;

import java.io.IOException;

/* renamed from: X.OFm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50178OFm implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onSendPassThroughAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public RunnableC50178OFm(LID lid, String str, String str2, String str3, String str4, boolean z) {
        this.A00 = lid;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = str4;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.A00.A0L.A0N(this.A02, this.A03, this.A04, this.A01, this.A05);
    }
}
