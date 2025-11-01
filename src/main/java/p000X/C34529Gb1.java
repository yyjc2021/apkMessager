package p000X;

import android.content.Context;
import androidx.activity.result.ActivityResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettings.addmembersresult.AddMembersResultImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gb1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34529Gb1 implements C0NP {

    /* renamed from: $t */
    public final int f1801$t;
    public final Object A00;

    public C34529Gb1(Object obj, int i) {
        this.f1801$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3 A[Catch: Exception -> 0x00ad, all -> 0x00b3, TRY_ENTER, TryCatch #2 {Exception -> 0x00ad, blocks: (B:16:0x0047, B:18:0x004b, B:20:0x0051, B:23:0x005c, B:25:0x0071, B:27:0x0086, B:30:0x00a6, B:31:0x00aa, B:29:0x00a3, B:21:0x0056), top: B:61:0x0047, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9 A[Catch: all -> 0x0102, TRY_LEAVE, TryCatch #0 {all -> 0x0102, blocks: (B:13:0x0036, B:15:0x003b, B:28:0x009f, B:39:0x00c0, B:36:0x00b4, B:51:0x00fa, B:52:0x00fd, B:40:0x00c3, B:42:0x00c9, B:44:0x00e8, B:48:0x00ef, B:16:0x0047, B:18:0x004b, B:20:0x0051, B:23:0x005c, B:25:0x0071, B:27:0x0086, B:30:0x00a6, B:31:0x00aa, B:29:0x00a3, B:21:0x0056, B:33:0x00ae, B:34:0x00b2, B:43:0x00d1, B:46:0x00ed), top: B:60:0x0036, inners: #1, #4 }] */
    @Override // p000X.C0NP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
        String str;
        long j;
        int i;
        Object obj2;
        Boolean boolBZU;
        int i2 = this.f1801$t;
        ActivityResult activityResult = (ActivityResult) obj;
        Object obj3 = this.A00;
        if (i2 != 0) {
            int i3 = C30446ENl.A0E;
            FTJ ftj = ((C30446ENl) obj3).A02;
            if (ftj != null) {
                G67 g67 = ftj.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = g67.A0B;
                c1ye.A05("messaging.threadsettings.lifecycle.ThreadSettingsLifecycleInterfaceSpec", "onActivityResult");
                try {
                    if (g67.A0H != null) {
                        if (g67.A0H != C1Y5.A03) {
                        }
                        return;
                    }
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = g67.A0B;
                    c1ye2.A02("messaging.groups.core.threadsettings.addmembersresult.AddMembersResultImplementation");
                    try {
                        try {
                            C4H2 c4h2 = g67.A03;
                            if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye2, atomicIntegerA15) : boolBZU.booleanValue()) {
                                ThreadKey threadKey = g67.A08;
                                C24750yX.A0G(threadKey, 0);
                                G9S g9s = (G9S) C272118f.A01(99863);
                                if (threadKey.A1L()) {
                                    if (C18N.A1V(C1DO.A0A, (C4A5) C273418w.A0D(g9s.A00), 72341431246723987L)) {
                                        Context context = g67.A00;
                                        FbUserSession fbUserSession = g67.A02;
                                        C24750yX.A0H(context, 1, fbUserSession);
                                        AddMembersResultImplementation addMembersResultImplementation = new AddMembersResultImplementation();
                                        addMembersResultImplementation.A00 = context;
                                        addMembersResultImplementation.A01 = fbUserSession;
                                        addMembersResultImplementation.A02 = C273318u.A00(99864);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        g67.A06 = addMembersResultImplementation;
                                        obj2 = C1Y5.A02;
                                    } else {
                                        obj2 = C1Y5.A03;
                                    }
                                    g67.A0H = obj2;
                                    C18P.A17(c1ye2);
                                    if (g67.A0H != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.groups.core.threadsettings.addmembersresult.AddMembersResultImplementation", "onActivityResult");
                                        try {
                                            try {
                                                AddMembersResultImplementation addMembersResultImplementation2 = g67.A06;
                                                C24750yX.A0G(activityResult, 0);
                                                ((G7v) C273418w.A0D(addMembersResultImplementation2.A02)).A00(addMembersResultImplementation2.A00, activityResult.A01, addMembersResultImplementation2.A01);
                                                C18P.A18(c1ye);
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = 820237276;
                                        }
                                    }
                                    return;
                                }
                            }
                        } catch (Exception e2) {
                            g67.A0H = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
            }
            str = "lifecycleInterface";
        } else {
            EnumC35341fo enumC35341fo = C667430c.A0R;
            InterfaceC875945w interfaceC875945w = ((C667430c) obj3).A0G;
            if (interfaceC875945w != null) {
                C24750yX.A0F(activityResult);
                interfaceC875945w.Cjl(new OnActivityResult(activityResult));
                return;
            }
            str = "publisher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
