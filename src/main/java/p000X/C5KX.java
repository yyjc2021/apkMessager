package p000X;

import android.content.Context;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.5KX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5KX implements InterfaceC50427OSf {
    public static final String A02 = C101804pE.A00("WorkProgressUpdater");
    public final WorkDatabase A00;
    public final InterfaceC161337gx A01;

    public C5KX(WorkDatabase workDatabase, InterfaceC161337gx taskExecutor) {
        this.A00 = workDatabase;
        this.A01 = taskExecutor;
    }

    @Override // p000X.InterfaceC50427OSf
    public ListenableFuture DIt(final Context context, final C101854pJ id, final UUID data) {
        ExecutorC102054pd executorC102054pd = ((C102044pc) this.A01).A01;
        Function0 function0 = new Function0() { // from class: X.OI4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C5KX c5kx = this;
                UUID uuid = data;
                C101854pJ c101854pJ = id;
                String string = uuid.toString();
                C101804pE.A01();
                String str = C5KX.A02;
                WorkDatabase workDatabase = c5kx.A00;
                workDatabase.A0A();
                try {
                    C101824pG c101824pGBP0 = workDatabase.A0M().BP0(string);
                    if (c101824pGBP0 == null) {
                        throw AnonymousClass001.A0P("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (c101824pGBP0.A0E == EnumC101844pI.RUNNING) {
                        int iA04 = AbstractC93754aD.A04(string, c101854pJ, 1);
                        C46780MPm c46780MPm = new C46780MPm();
                        c46780MPm.A01 = string;
                        c46780MPm.A00 = c101854pJ;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C103184s5 c103184s5 = (C103184s5) workDatabase.A0L();
                        DBUtil__DBUtil_androidKt.A02(c103184s5.A01, new C50239OHz(c46780MPm, c103184s5, iA04), false, true);
                    } else {
                        C101804pE.A01();
                        AbstractC44811L6q.A1P("Ignoring setProgressAsync(...). WorkSpec (", string, ") is not in a RUNNING state.", str);
                    }
                    workDatabase.A0B();
                    C79B.A01(workDatabase);
                    return null;
                } catch (Throwable th) {
                    try {
                        C101804pE.A01();
                        Log.e(str, "Error updating Worker progress", th);
                        throw th;
                    } catch (Throwable th2) {
                        C79B.A01(workDatabase);
                        throw th2;
                    }
                }
            }
        };
        C24750yX.A0G(executorC102054pd, 0);
        return AbstractC102974rb.A00(new C123865sL("updateProgress", executorC102054pd, function0));
    }
}
