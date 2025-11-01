package p000X;

import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.EIp */
/* loaded from: classes7.dex */
public final class C30333EIp {
    public static final C30333EIp A07;
    public static final C30333EIp A08;
    public static final C30333EIp A09;
    public static final C30333EIp A0A;
    public static final C30333EIp A0B;
    public static final C30333EIp A0C;
    public static final C30333EIp A0D;
    public final MediaUploadResult A00;
    public final ListenableFuture A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final Throwable A06;

    static {
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A0Y;
        A0D = new C30333EIp(null, null, num, num2, null, null);
        Integer num3 = C0RG.A01;
        A08 = new C30333EIp(null, null, num3, num, null, null);
        A0B = new C30333EIp(null, null, num3, num3, null, null);
        A07 = new C30333EIp(null, null, num3, C0RG.A0C, null, null);
        Integer num4 = C0RG.A0N;
        A0C = new C30333EIp(null, null, num3, num4, null, null);
        A0A = new C30333EIp(null, null, num4, num2, null, null);
        A09 = new C30333EIp(null, null, num2, num2, null, null);
    }

    public C30333EIp(MediaUploadResult mediaUploadResult, ListenableFuture listenableFuture, Integer num, Integer num2, String str, Throwable th) {
        this.A03 = num;
        this.A00 = mediaUploadResult;
        this.A02 = num2;
        this.A01 = listenableFuture;
        this.A06 = th;
        this.A04 = str;
        this.A05 = mediaUploadResult != null ? mediaUploadResult.A08 : null;
    }
}
