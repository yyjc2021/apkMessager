package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31949EwF extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C4EY A02;
    public C45761zk A03;
    public C26938Cm1 A04;
    public EnumC143056mU A05;
    public G0f A06;
    public MigColorScheme A07;
    public Integer A08;
    public Long A09;
    public Long A0A;
    public Function0 A0B;
    public Function0 A0C;
    public boolean A0D;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22934Au6 c22934Au6A05;
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(C0RG.A00, 100.0f, zA1b ? 1 : 0));
        C4EY c4ey = this.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA0d, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, Double.doubleToRawLongBits(c4ey.DBY(r3))), zA1b ? 1 : 0, Double.doubleToRawLongBits(c4ey.DBY(C0RG.A01)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A01;
        Integer num = this.A08;
        MigColorScheme migColorScheme = this.A07;
        C45761zk c45761zk = this.A03;
        AbstractC22363AkO.A1U(fbUserSession, num, migColorScheme, c45761zk);
        C31918Evk c31918Evk = new C31918Evk();
        c31918Evk.A00 = fbUserSession;
        c31918Evk.A04 = num;
        c31918Evk.A03 = migColorScheme;
        c31918Evk.A02 = c45761zk;
        c31918Evk.A01 = c4ey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A00.A00(c31918Evk);
        if (num != C0RG.A0N && num != C0RG.A0Y) {
            if (num == C0RG.A0C) {
                G0f g0f = this.A06;
                if (!g0f.A00) {
                    C26938Cm1 c26938Cm1 = this.A04;
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(this.A05, this.A0A, this.A09, null, this.A00, zA1b);
                    C34351GJl c34351GJl = (C34351GJl) C273418w.A0D(c26938Cm1.A00);
                    C2KN c2kn = C2KN.A05;
                    C2KO c2ko = C2KO.A05;
                    C2KS c2ks = C2KS.A11;
                    C23277B0j c23277B0j = new C23277B0j();
                    c23277B0j.A01(FNh.IN_PROGRESS, "upload_status");
                    C34351GJl.A00(null, c2kn, c2ko, c2ks, c23277B0j, c34351GJl, messengerStoryViewerLoggerData);
                    g0f.A00 = true;
                }
                if (!this.A0D) {
                    c22934Au6A05 = C22933Au5.A05(c2h4A00.A00);
                    c22934Au6A05.A2R(migColorScheme);
                    c22934Au6A05.A2T(AbstractC480029j.A08(c2h4A00, 2132027361));
                    c22934Au6A05.A2L(AbstractC480029j.A08(c2h4A00, 2132027360));
                    i = 99;
                }
            }
            return C2H5.A0X(c41681s6, c2h4A00, c29xA0L);
        }
        G0f g0f2 = this.A06;
        if (!g0f2.A01) {
            C26938Cm1 c26938Cm12 = this.A04;
            MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2 = new MessengerStoryViewerLoggerData(this.A05, this.A0A, this.A09, null, this.A00, zA1b);
            C34351GJl c34351GJl2 = (C34351GJl) C273418w.A0D(c26938Cm12.A00);
            C2KN c2kn2 = C2KN.A05;
            C2KO c2ko2 = C2KO.A05;
            C2KS c2ks2 = C2KS.A11;
            C23277B0j c23277B0j2 = new C23277B0j();
            c23277B0j2.A01(FNh.FAILURE, "upload_status");
            C34351GJl.A00(null, c2kn2, c2ko2, c2ks2, c23277B0j2, c34351GJl2, messengerStoryViewerLoggerData2);
            g0f2.A01 = true;
        }
        c22934Au6A05 = C22933Au5.A05(c2h4A00.A00);
        c22934Au6A05.A2R(migColorScheme);
        c22934Au6A05.A2T(AbstractC480029j.A08(c2h4A00, 2132027395));
        c22934Au6A05.A2L(AbstractC480029j.A08(c2h4A00, 2132027394));
        i = 98;
        c22934Au6A05.A2Q(ViewOnClickListenerC34510Gai.A00(this, i));
        c2h4A00.A00(c22934Au6A05.A2N());
        return C2H5.A0X(c41681s6, c2h4A00, c29xA0L);
    }
}
