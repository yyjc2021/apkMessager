package p000X;

import com.facebook.spm.SentencePieceModel;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public final class NN2 {
    public static final ReentrantLock A05 = new ReentrantLock();
    public final InterfaceC50838Of8 A00;
    public final InterfaceC50838Of8 A01;
    public final C48231Mwm A02;
    public final SentencePieceModel A03;
    public final C46777MPj A04;

    public /* synthetic */ NN2(InterfaceC50838Of8 interfaceC50838Of8, InterfaceC50838Of8 interfaceC50838Of82, C48231Mwm c48231Mwm, SentencePieceModel sentencePieceModel, C46777MPj c46777MPj) {
        this(interfaceC50838Of8, interfaceC50838Of82, c48231Mwm, sentencePieceModel, c46777MPj, false);
    }

    public static final C46107LqW A00(C5GU c5gu, NN2 nn2, List list) {
        try {
            c5gu.A01("prediction_start");
            AbstractC47255Mf3.A00(nn2.A01, c5gu, "");
            AbstractC47255Mf3.A00(nn2.A00, c5gu, "spm");
            if (list.isEmpty() || list.size() > 1) {
                c5gu.A01("prediction_end");
                return AbstractC44810L6p.A0P(C17700kr.A00, "Currently, only 1 example is supported", false);
            }
            C46107LqW c46107LqWA00 = nn2.A02.A00(c5gu, nn2.A03, list, nn2.A04);
            c5gu.A01("prediction_end");
            return c46107LqWA00;
        } catch (Exception e) {
            c5gu.A01("prediction_end");
            return AbstractC44812L6r.A0f(C17700kr.A00, e);
        }
    }

    public NN2(InterfaceC50838Of8 interfaceC50838Of8, InterfaceC50838Of8 interfaceC50838Of82, C48231Mwm c48231Mwm, SentencePieceModel sentencePieceModel, C46777MPj c46777MPj, boolean z) {
        AbstractC22360AkL.A1O(c46777MPj, sentencePieceModel);
        this.A01 = interfaceC50838Of8;
        this.A00 = interfaceC50838Of82;
        this.A04 = c46777MPj;
        this.A03 = sentencePieceModel;
        this.A02 = c48231Mwm;
    }
}
