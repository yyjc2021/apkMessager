package p000X;

import android.os.Handler;
import android.os.MessageQueue;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QXO {
    public Handler A00;
    public Handler A01;
    public MessageQueue.IdleHandler A02;
    public HeroPlayerSetting A03;
    public C116605dw A04;
    public Map A05;
    public ConcurrentLinkedQueue A06;
    public Executor A07;
    public AtomicReference A08;
    public volatile boolean A09;
    public volatile boolean A0A;

    public static QXO A00(Handler handler, HeroPlayerSetting heroPlayerSetting, C116605dw c116605dw, Executor executor) {
        Handler handlerA09 = AnonymousClass001.A09();
        QXO qxo = new QXO();
        qxo.A08 = new AtomicReference();
        qxo.A06 = new ConcurrentLinkedQueue();
        qxo.A05 = AbstractC44812L6r.A1D();
        qxo.A09 = false;
        qxo.A0A = true;
        qxo.A03 = heroPlayerSetting;
        qxo.A04 = c116605dw;
        qxo.A00 = handler;
        qxo.A01 = handlerA09;
        qxo.A07 = executor;
        if (heroPlayerSetting.enableStopWarmupSchedulerEmpty) {
            qxo.A02 = new C54141Qq4(qxo, 0);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qxo;
    }

    public static boolean A01(C115635cD c115635cD, QXO qxo) {
        if (qxo.A0A) {
            Map map = qxo.A05;
            C141926kT c141926kT = (C141926kT) (!map.isEmpty() ? map.remove(C18O.A0v(map).next()) : qxo.A06.poll());
            if (c141926kT != null) {
                AbstractC103564sq.A02("PlayerWarmupScheduler", "warm up with scheduler %s", c141926kT.A00.A0R);
                qxo.A04.A03(c115635cD, c141926kT);
                return true;
            }
            AbstractC103564sq.A02("PlayerWarmupScheduler", "warmup queue is empty", new Object[0]);
        }
        return false;
    }
}
