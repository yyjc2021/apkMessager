package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.service.model.SendMessageParams;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GQN {
    public Context A00;
    public FbUserSession A01;
    public C77713jH A02;
    public FbNetworkManager A03;
    public C0Js A04;
    public C02P A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public AggregatedReliabilityLogger A0B;
    public C1OF A0C;
    public C35231fb A0D;
    public C868442g A0E;
    public C82823sl A0F;
    public C34109G5v A0G;
    public C100884nR A0H;
    public HOL A0I;
    public C126245wp A0J;
    public C48321MzF A0K;
    public C177588Vv A0L;

    public static Message A00(C5QF c5qf, GB0 gb0, C34355GJq c34355GJq) {
        Set set = C34355GJq.A01;
        Long lValueOf = Long.valueOf(c34355GJq.A00.now());
        gb0.A01 = lValueOf == null ? -1L : lValueOf.longValue();
        c5qf.A07(new SendError(gb0));
        return new Message(c5qf);
    }

    public static GB0 A01(C5QF c5qf, EnumC114265Ym enumC114265Ym, C2A9 c2a9, C5QL c5ql, String str) {
        c5qf.A05(c2a9);
        c5qf.A04(enumC114265Ym);
        GB0 gb0 = new GB0();
        gb0.A02 = c5ql;
        gb0.A04 = str;
        return gb0;
    }

    private void A02(SendMessageParams sendMessageParams) {
        ParticipantInfo participantInfo;
        String str = ((FbUserSessionImpl) this.A01).A00;
        if (C18N.A1X(C18N.A0N(this.A08), 18298927209258007L) || (participantInfo = sendMessageParams.A05.A0L) == null) {
            return;
        }
        Preconditions.checkArgument(Objects.equal(participantInfo.A0G.f3830id, str));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:584:0x046e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:505:0x02d8, B:809:0x02e2], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:513:0x02f5, B:516:0x030a], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:548:0x038d, B:791:0x0388], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:817:0x02bd, B:502:0x02cb], limit reached: 397 */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x042d A[Catch: all -> 0x0465, TRY_ENTER, TryCatch #5 {all -> 0x0465, blocks: (B:555:0x039f, B:557:0x03c1, B:560:0x03c9, B:562:0x0417, B:564:0x042d, B:566:0x0441, B:568:0x0447), top: B:784:0x0368 }] */
    /* JADX WARN: Removed duplicated region for block: B:633:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0554 A[PHI: r0 r29 r30 r32
      0x0554: PHI (r0v69 java.lang.Exception) = (r0v66 java.lang.Exception), (r0v87 java.lang.Exception), (r0v94 java.lang.Exception) binds: [B:626:0x0529, B:621:0x0512, B:630:0x053e] A[DONT_GENERATE, DONT_INLINE]
      0x0554: PHI (r29v1 java.lang.String) = (r29v0 java.lang.String), (r29v4 java.lang.String), (r29v6 java.lang.String) binds: [B:626:0x0529, B:621:0x0512, B:630:0x053e] A[DONT_GENERATE, DONT_INLINE]
      0x0554: PHI (r30v1 java.lang.String) = (r30v0 java.lang.String), (r30v4 java.lang.String), (r30v6 java.lang.String) binds: [B:626:0x0529, B:621:0x0512, B:630:0x053e] A[DONT_GENERATE, DONT_INLINE]
      0x0554: PHI (r32v1 int) = (r32v0 int), (r32v4 int), (r32v6 int) binds: [B:626:0x0529, B:621:0x0512, B:630:0x053e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x06c4 A[PHI: r9 r11 r13 r23
      0x06c4: PHI (r9v19 ??) = (r9v3 ??), (r9v20 ??) binds: [B:636:0x055a, B:734:0x06c7] A[DONT_GENERATE, DONT_INLINE]
      0x06c4: PHI (r11v19 ??) = (r11v3 ??), (r11v20 ??) binds: [B:636:0x055a, B:734:0x06c7] A[DONT_GENERATE, DONT_INLINE]
      0x06c4: PHI (r13v13 int) = (r13v1 int), (r13v14 int) binds: [B:636:0x055a, B:734:0x06c7] A[DONT_GENERATE, DONT_INLINE]
      0x06c4: PHI (r23v7 X.0Js) = (r23v2 X.0Js), (r23v8 X.0Js) binds: [B:636:0x055a, B:734:0x06c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:739:0x0719 A[Catch: all -> 0x08a0, TryCatch #1 {all -> 0x08a0, blocks: (B:737:0x0715, B:739:0x0719, B:740:0x0734, B:742:0x0739, B:745:0x074a, B:747:0x0774, B:748:0x077b, B:749:0x077c, B:754:0x078d, B:756:0x0791, B:758:0x0795, B:759:0x07a3, B:761:0x0840, B:762:0x0843, B:763:0x088a), top: B:778:0x0715 }] */
    /* JADX WARN: Removed duplicated region for block: B:754:0x078d A[Catch: all -> 0x08a0, TryCatch #1 {all -> 0x08a0, blocks: (B:737:0x0715, B:739:0x0719, B:740:0x0734, B:742:0x0739, B:745:0x074a, B:747:0x0774, B:748:0x077b, B:749:0x077c, B:754:0x078d, B:756:0x0791, B:758:0x0795, B:759:0x07a3, B:761:0x0840, B:762:0x0843, B:763:0x088a), top: B:778:0x0715 }] */
    /* JADX WARN: Type inference failed for: r0v126, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [long] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [long] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [long] */
    /* JADX WARN: Type inference failed for: r15v5, types: [X.3sl] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v15, types: [long] */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r49v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14, types: [X.GLH] */
    /* JADX WARN: Type inference failed for: r4v15, types: [X.GLH] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.GLH] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.facebook.messaging.model.messages.Message] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.facebook.messaging.model.messages.Message] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.facebook.messaging.model.messages.Message] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [X.3pv] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [X.3pv] */
    /* JADX WARN: Type inference failed for: r8v9, types: [X.3pv] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:501:0x02c7 -> B:799:0x0477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:591:0x0475 -> B:799:0x0477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:633:0x054f -> B:487:0x026a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:636:0x055a -> B:487:0x026a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:636:0x055a -> B:733:0x06c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:784:0x0368 -> B:571:0x0456). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.facebook.messaging.service.model.NewMessageResult A03(com.facebook.messaging.service.model.SendMessageParams r56) {
        /*
            Method dump skipped, instructions count: 2296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.GQN.A03(com.facebook.messaging.service.model.SendMessageParams):com.facebook.messaging.service.model.NewMessageResult");
    }
}
