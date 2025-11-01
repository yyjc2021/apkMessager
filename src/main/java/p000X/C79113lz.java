package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.google.common.base.Preconditions;

/* renamed from: X.3lz */
/* loaded from: classes3.dex */
public final class C79113lz {
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public UserKey A0A;
    public WorkUserForeignEntityInfo A0B;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public C1CR A08 = C1CR.A0D;
    public C2MA A09 = C2MA.NOT_BLOCKED;
    public C1CS A0C = C1CS.A05;
    public int A01 = 0;
    public int A00 = 0;
    public long A07 = -1;

    public ParticipantInfo A00() {
        UserKey userKey = this.A0A;
        if (userKey == null) {
            Preconditions.checkNotNull(userKey, "userKey cannot be null");
            throw C0RU.createAndThrow();
        }
        String str = this.A0E;
        String str2 = this.A0D;
        String str3 = this.A0F;
        String str4 = this.A0H;
        String str5 = this.A0K;
        boolean z = this.A0M;
        C1CR c1cr = this.A08;
        WorkUserForeignEntityInfo workUserForeignEntityInfo = this.A0B;
        boolean z2 = this.A0O;
        C2MA c2ma = this.A09;
        C1CS c1cs = this.A0C;
        int i = this.A01;
        int i2 = this.A00;
        long j = this.A07;
        String str6 = this.A0L;
        String str7 = this.A0G;
        long j2 = this.A04;
        long j3 = this.A03;
        long j4 = this.A05;
        long j5 = this.A06;
        boolean z3 = this.A0N;
        boolean z4 = this.A0P;
        return new ParticipantInfo(c1cr, c2ma, userKey, workUserForeignEntityInfo, c1cs, str, str2, str3, str4, str5, str6, str7, this.A0J, this.A0I, i, i2, this.A02, j, j2, j3, j4, j5, z, z2, z3, z4);
    }

    public void A01(Number number) {
        this.A05 = Long.valueOf(number != null ? number.longValue() : 0L).longValue();
    }

    public void A02(Number number) {
        this.A06 = Long.valueOf(number != null ? number.longValue() : 0L).longValue();
    }
}
