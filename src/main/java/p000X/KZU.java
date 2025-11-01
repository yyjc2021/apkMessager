package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KZU implements Runnable {
    public static final String __redex_internal_original_name = "LmsPerfLogger$imageSendStart$scheduledJob$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C207739tU A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KZU(FbUserSession fbUserSession, C207739tU c207739tU, String str, String str2, int i, long j) {
        this.A03 = c207739tU;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A04 = str;
        this.A05 = str2;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C207739tU c207739tU = this.A03;
        int i = this.A00;
        String str = this.A04;
        String str2 = this.A05;
        long j = this.A01;
        if (JJ3.A00.remove(Integer.valueOf(i)) != null) {
            c207739tU.A01.markerEnd(592451285, i, (short) 113);
            AbstractC78323kT.A00(EnumC78313kS.A10, null, str, str2, AbstractC93754aD.A0y("timeout_seconds", String.valueOf(j), C18N.A17("user_unique_media_id", String.valueOf(i))));
        }
    }
}
