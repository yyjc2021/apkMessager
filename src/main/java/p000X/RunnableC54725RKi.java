package p000X;

import android.content.Context;
import com.facebook.common.dextricks.Constants;
import com.facebook.fury.context.ReqContext;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RKi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54725RKi implements Runnable {
    public static final String __redex_internal_original_name = "StackTraceFileUtils$FuryFileWriter";
    public Context A00;
    public List A01;
    public Map A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0018 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strA0Z;
        String str;
        BufferedOutputStream bufferedOutputStream;
        List<C23670vf> list = this.A01;
        Context context = this.A00;
        Map map = this.A02;
        boolean z = this.A03;
        File fileA0F = AnonymousClass001.A0F(context.getFilesDir(), "fury_events.txt");
        for (C23670vf c23670vf : list) {
            ReqContext reqContext = c23670vf.A04;
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) map.get(reqContext);
            C47P c47p = QBO.A00;
            try {
                Throwable th = new Throwable();
                if (stackTraceElementArr != null) {
                    th.setStackTrace(stackTraceElementArr);
                }
                long j = c23670vf.A03;
                int i = c23670vf.A01;
                ReqContext reqContext2 = c23670vf.A04;
                int i2 = c23670vf.A00;
                String str2 = c23670vf.A05;
                long j2 = c23670vf.A02;
                C23670vf c23670vf2 = new C23670vf();
                c23670vf2.A03 = j;
                c23670vf2.A01 = i;
                c23670vf2.A04 = reqContext2;
                c23670vf2.A00 = i2;
                c23670vf2.A06 = th;
                c23670vf2.A05 = str2;
                c23670vf2.A02 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                strA0Z = QBO.A00.A0T(c23670vf2);
            } catch (AbstractC79203mA e) {
                C18960nH.A0Q("StackTraceFileUtils", e, "Couldn't serialize fury event");
                strA0Z = "";
            }
            if (z) {
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, "\n");
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(this.A00.openFileOutput(fileA0F.getName(), Constants.LOAD_RESULT_PGO));
            } catch (FileNotFoundException e2) {
                e = e2;
                str = "fury_events.txt file not found";
                C18960nH.A0H("StackTraceFileUtils", str, e);
                if (c23670vf.A01 == 4) {
                }
            } catch (IOException e3) {
                e = e3;
                str = "Can't write contents to fury_events.txtfile";
                C18960nH.A0H("StackTraceFileUtils", str, e);
                if (c23670vf.A01 == 4) {
                }
            }
            try {
                C18960nH.A0E("StackTraceFileUtils", strA0Z);
                bufferedOutputStream.write(strA0Z.getBytes());
                bufferedOutputStream.close();
                if (c23670vf.A01 == 4) {
                    map.remove(reqContext);
                }
            } catch (Throwable th2) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
                throw th2;
            }
        }
    }
}
