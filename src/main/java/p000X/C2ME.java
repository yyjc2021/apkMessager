package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2ME */
/* loaded from: classes2.dex */
public final class C2ME {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public ParticipantInfo A05;
    public C2MG A06;
    public C2LD A07;
    public UserKey A08;
    public HeterogeneousMap A09;
    public Integer A0A;
    public String A0B;
    public String A0C;
    public Set A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public C2ME(ThreadParticipant threadParticipant) {
        this.A0D = AnonymousClass001.A0x();
        C2N6.A06(threadParticipant);
        if (threadParticipant == null) {
            throw AnonymousClass001.A0R("getAdminType");
        }
        this.A06 = threadParticipant.A06;
        this.A0E = threadParticipant.A0E;
        this.A0A = threadParticipant.A0A;
        this.A08 = threadParticipant.A08;
        this.A0F = threadParticipant.A0F;
        this.A0G = threadParticipant.A0G;
        this.A0H = threadParticipant.A0H;
        this.A0I = threadParticipant.A0I;
        this.A0B = threadParticipant.A0B;
        this.A01 = threadParticipant.A01;
        this.A02 = threadParticipant.A02;
        this.A03 = threadParticipant.A03;
        this.A09 = threadParticipant.A09;
        this.A04 = threadParticipant.A04;
        this.A05 = threadParticipant.A05;
        this.A07 = threadParticipant.A07;
        this.A00 = threadParticipant.A00;
        this.A0C = threadParticipant.A0C;
        this.A0D = C18N.A0y(threadParticipant.A0D);
    }

    public static void A00(C2ME c2me, String str) {
        if (c2me.A0D.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c2me.A0D);
        c2me.A0D = hashSet;
        hashSet.add(str);
    }

    public void A01(ParticipantInfo participantInfo) {
        this.A05 = participantInfo;
        if (participantInfo != null) {
            return;
        }
        C2N6.A07(participantInfo, "participantInfo");
        throw C0RU.createAndThrow();
    }

    public void A02(C2MG c2mg) {
        this.A06 = c2mg;
        if (c2mg != null) {
            A00(this, "adminType");
        } else {
            C2N6.A07(c2mg, "adminType");
            throw C0RU.createAndThrow();
        }
    }

    public void A03(C2LD c2ld) {
        this.A07 = c2ld;
        A00(this, "reachabilityStatusType");
    }

    @NeverInline
    public void A04(Integer num) {
        this.A0A = num;
        A00(this, "groupParticipantJoinState");
    }

    public C2ME() {
        this.A0D = new HashSet();
        this.A0E = true;
        this.A04 = -1L;
        this.A00 = -1;
    }
}
