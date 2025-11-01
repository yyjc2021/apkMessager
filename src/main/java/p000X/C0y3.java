package p000X;

import android.os.Process;
import android.util.Log;
import java.nio.MappedByteBuffer;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.0y3 */
/* loaded from: classes.dex */
public final class C0y3 implements InterfaceC17040jX {
    public static int A00 = 2;
    public static int A01 = 5;
    public static int A02 = 30;
    public static int A03 = 40;
    public static int A04 = 45000;
    public static int A05 = -1;
    public static int A06 = -1;
    public static boolean A07;
    public static int A08;
    public static int A09;
    public static int A0A;
    public static int A0B;
    public static long A0C;
    public static C16940jN A0D;
    public static C16940jN A0E;
    public static C0y3 A0F;
    public static C24550y8 A0G;
    public static C24550y8 A0H;

    /* JADX WARN: Removed duplicated region for block: B:106:0x00d5 A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #2 {all -> 0x00dd, blocks: (B:93:0x0070, B:95:0x0074, B:97:0x00a2, B:98:0x00aa, B:100:0x00b0, B:102:0x00bc, B:103:0x00c6, B:106:0x00d5, B:104:0x00d0), top: B:118:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x004b A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:72:0x0020, B:74:0x0027, B:76:0x002d, B:77:0x0030, B:78:0x0034, B:82:0x003f, B:84:0x004b, B:89:0x005b, B:90:0x005e, B:79:0x0035, B:81:0x003b), top: B:117:0x0020 }] */
    @Override // p000X.InterfaceC17040jX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BR5(Thread thread, Throwable th) {
        List listA0p;
        C16940jN c16940jN;
        int i;
        int i2;
        C24750yX.A0G(th, 1);
        if (th instanceof C17010jU) {
            return;
        }
        if ((A0B & 2) != 0) {
            try {
                if (System.currentTimeMillis() - A0C > A04) {
                    c16940jN = A0D;
                    if (c16940jN == null) {
                        C24750yX.A0O("crashLog");
                        throw C0RU.createAndThrow();
                    }
                    MappedByteBuffer mappedByteBuffer = c16940jN.A03;
                    i = c16940jN.A01;
                    int i3 = -1;
                    long j = -1;
                    for (i2 = 0; i2 < i; i2++) {
                        int i4 = i2 * 8;
                        long j2 = mappedByteBuffer.getLong(i4);
                        if (j == -1 || j2 < j) {
                            i3 = i4;
                            j = j2;
                        }
                    }
                    mappedByteBuffer.putLong(i3, c16940jN.A00.now());
                } else {
                    c16940jN = A0E;
                    if (c16940jN == null) {
                        C24750yX.A0O("instaCrashLog");
                        throw C0RU.createAndThrow();
                    }
                    MappedByteBuffer mappedByteBuffer2 = c16940jN.A03;
                    i = c16940jN.A01;
                    int i32 = -1;
                    long j3 = -1;
                    while (i2 < i) {
                    }
                    mappedByteBuffer2.putLong(i32, c16940jN.A00.now());
                }
            } catch (Throwable th2) {
                try {
                    Log.e("CatchMeIfYouCan", "unable to record crash in crash log!", th2);
                } catch (Throwable unused) {
                }
            }
        }
        try {
            if (A07) {
                Log.e("CatchMeIfYouCan", AbstractC10760Rg.A0k("Uncaught exception in '", C17890lF.A00().A03(), "':"));
                String stackTraceString = Log.getStackTraceString(th);
                C24750yX.A0C(stackTraceString);
                List listA04 = new C03L("\n").A04(stackTraceString, 0);
                if (listA04.isEmpty()) {
                    listA0p = C17700kr.A00;
                    while (i < r1) {
                    }
                } else {
                    ListIterator listIterator = listA04.listIterator(listA04.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listA0p = C17700kr.A00;
                    for (String str : (String[]) listA0p.toArray(new String[0])) {
                        Log.e("CatchMeIfYouCan", str);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        if ((A0a() & 1) == 0) {
            Log.e("CatchMeIfYouCan", "Not killing process because SILENT_EXIT flag is not set.");
        } else {
            Log.e("CatchMeIfYouCan", "CatchMeIfYouCan is killing this process");
            Process.killProcess(Process.myPid());
            System.exit(10);
            while (true) {
            }
        }
    }

    public static final /* synthetic */ int A06() {
        return 5;
    }

    public static final /* synthetic */ int A08() {
        return 10;
    }

    public static final /* synthetic */ int A0A() {
        return 40;
    }

    private /* synthetic */ int A0a() {
        return 0;
    }

    public static final int A00() {
        return A08;
    }
}
