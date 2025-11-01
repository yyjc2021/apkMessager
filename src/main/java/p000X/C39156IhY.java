package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.IhY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39156IhY extends AbstractC36482HUz {
    public static final PlayerOrigin A0C = new PlayerOrigin(EnumC131616Hn.A0H, "media_sync");
    public int A00;
    public int A01;
    public C273418w A02;
    public JXC A03;
    public C40676JNt A04;
    public AbstractC1521779z A05;
    public AbstractC1521779z A06;
    public AbstractC1521779z A07;
    public AbstractC1521779z A08;
    public AbstractC1521779z A09;
    public AbstractC1521779z A0A;
    public boolean A0B;

    public static final int A00(C39156IhY c39156IhY) {
        String str;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39156IhY).A09;
        if (anonymousClass899 != null && (str = ((AbstractC36482HUz) c39156IhY).A0A) != null) {
            return anonymousClass899.A02(A0C, str);
        }
        L6Q l6q = ((AbstractC36482HUz) c39156IhY).A08;
        if (l6q != null) {
            return l6q.Ahp();
        }
        return -1;
    }

    public static final void A01(C39156IhY c39156IhY, long j) {
        String str;
        C167327sI c167327sIA05;
        L6Q l6q = ((AbstractC36482HUz) c39156IhY).A08;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39156IhY).A09;
        if (anonymousClass899 == null || (str = ((AbstractC36482HUz) c39156IhY).A0A) == null) {
            if (l6q != null) {
                long jBND = l6q.BND();
                if (1 <= jBND && jBND < j) {
                    j %= jBND;
                }
                if (Math.abs(l6q.Ahp() - j) > 1000) {
                    l6q.Cub(EnumC105054wK.A1n, (int) j);
                    return;
                }
                return;
            }
            return;
        }
        PlayerOrigin playerOrigin = A0C;
        long jA03 = anonymousClass899.A03(playerOrigin, str);
        if (1 <= jA03 && jA03 < j) {
            j %= jA03;
        }
        if (Math.abs(anonymousClass899.A02(playerOrigin, ((AbstractC36482HUz) c39156IhY).A0A) - j) <= 1000 || (c167327sIA05 = anonymousClass899.A05(playerOrigin, ((AbstractC36482HUz) c39156IhY).A0A)) == null) {
            return;
        }
        c167327sIA05.Cub(EnumC105054wK.A1n, (int) j);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        this.A03.A01();
    }
}
