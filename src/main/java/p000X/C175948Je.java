package p000X;

import com.google.common.base.Absent;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.8Je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175948Je {
    public Optional A00;
    public Optional A01 = Absent.INSTANCE;
    public Optional A02;
    public Optional A03;
    public Optional A04;
    public Optional A05;
    public Optional A06;
    public Optional A07;
    public Collection A08;
    public Collection A09;
    public Collection A0A;
    public Map A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C175948Je c175948Je = (C175948Je) obj;
                if (!Objects.equal(this.A05, c175948Je.A05) || !Objects.equal(this.A0A, c175948Je.A0A) || !Objects.equal(this.A08, c175948Je.A08) || !Objects.equal(this.A00, c175948Je.A00) || !Objects.equal(this.A07, c175948Je.A07) || !Objects.equal(this.A04, c175948Je.A04) || !Objects.equal(this.A0B, c175948Je.A0B) || !Objects.equal(this.A09, c175948Je.A09) || !Objects.equal(this.A02, c175948Je.A02) || !Objects.equal(this.A06, c175948Je.A06) || !Objects.equal(this.A03, c175948Je.A03) || !Objects.equal(this.A01, c175948Je.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A0A, this.A08, this.A00, this.A07, this.A04, this.A0B, this.A09, this.A02, this.A06, this.A03, this.A01});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JoinParams{serverInfoData=");
        sbA0k.append(this.A05);
        sbA0k.append(", usersToCall=");
        sbA0k.append(this.A0A);
        sbA0k.append(", dataMessages=");
        sbA0k.append(this.A08);
        sbA0k.append(", stateSyncMessages=");
        sbA0k.append(this.A0B);
        sbA0k.append(", collisionKey=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A07);
        sbA0k.append(", linkUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", usersToApproveFromWaitingRoom=");
        sbA0k.append(this.A09);
        sbA0k.append(", isE2eeMandated=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(93));
        sbA0k.append(this.A06);
        sbA0k.append(", isMicrophoneOn=");
        sbA0k.append(this.A03);
        sbA0k.append(", isCameraEnabled=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
