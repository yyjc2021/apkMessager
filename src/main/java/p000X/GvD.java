package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.presence.plugins.core.threadsettingssubtitledata.ThreadSettingsSubtitleData;
import com.facebook.messaging.presence.plugins.core.threadsubtitledata.ThreadSubtitleData;
import com.facebook.user.model.UserKey;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GvD implements InterfaceC162637j3 {

    /* renamed from: $t */
    public final int f1931$t;
    public final Object A00;

    public GvD(Object obj, int i) {
        this.f1931$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162637j3
    public void CWI(C56K c56k, UserKey userKey) {
        switch (this.f1931$t) {
            case 0:
                EGS egs = (EGS) this.A00;
                if (egs.A07 != c56k) {
                    egs.A07 = c56k;
                    return;
                }
                return;
            case 1:
                B6A.A04((B6A) this.A00);
                return;
            case 2:
                C24750yX.A0G(c56k, 1);
                ((ThreadSettingsSubtitleData) this.A00).A02.A00(c56k, null);
                return;
            case 3:
                C24750yX.A0G(c56k, 1);
                ThreadSubtitleData threadSubtitleData = (ThreadSubtitleData) this.A00;
                if (C24750yX.areEqual(threadSubtitleData.A00, c56k)) {
                    return;
                }
                if (c56k.A07) {
                    C56K c56k2 = threadSubtitleData.A00;
                    Integer num = c56k2.A06;
                    Integer num2 = C0RG.A00;
                    if (num != num2) {
                        ThreadKey threadKey = threadSubtitleData.A05;
                        if (!c56k2.A00(threadKey) && (c56k.A06 == num2 || c56k.A00(threadKey))) {
                            ((C1Z9) C273418w.A0D(threadSubtitleData.A02)).A09();
                        }
                    }
                }
                threadSubtitleData.A06.A02(threadSubtitleData.A00);
                threadSubtitleData.A00 = c56k;
                return;
            case 4:
                C24750yX.A0G(c56k, 1);
                FFS ffs = (FFS) this.A00;
                C1CI c1ci = ffs.A03;
                if (c1ci == null) {
                    C24750yX.A0O("androidThreadUtil");
                    throw C0RU.createAndThrow();
                }
                c1ci.A06(new HDB(ffs, c56k));
                return;
            case 5:
                boolean zA0V = C24750yX.A0V(userKey, c56k);
                C34224GDh c34224GDh = (C34224GDh) this.A00;
                ThreadKey threadKey2 = c34224GDh.A00;
                if (threadKey2 != null) {
                    if (threadKey2.A1L() == zA0V || threadKey2.A1P() == zA0V) {
                        Map map = c34224GDh.A05;
                        C56K c56k3 = (C56K) map.get(userKey);
                        if (c56k3 != null && c56k3.A06 == c56k.A06) {
                            long jAbs = Math.abs(c56k.A03 - c56k3.A03);
                            C273418w.A0G(c34224GDh.A04);
                            if (jAbs <= TimeUnit.SECONDS.toMillis(C18N.A0A(C1DO.A0A, C1CO.A08(), 36596737725107692L))) {
                                return;
                            }
                        }
                        map.put(userKey, c56k);
                        InterfaceC162637j3 interfaceC162637j3 = c34224GDh.A01;
                        if (interfaceC162637j3 != null) {
                            interfaceC162637j3.CWI(c56k, userKey);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }
}
