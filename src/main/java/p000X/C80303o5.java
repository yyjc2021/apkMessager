package p000X;

import android.os.Process;
import android.os.SystemClock;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.regex.Matcher;

/* renamed from: X.3o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80303o5 implements C4GS {
    public long A00;
    public long A01;
    public EnumC275319x A02;
    public String A03;
    public boolean A04 = true;
    public final C77933ji A05;

    @NeverInline
    public C80303o5(C77933ji c77933ji) {
        this.A05 = c77933ji;
    }

    public static void A00(C80303o5 c80303o5, String str, long j, long j2) {
        C77933ji c77933ji = c80303o5.A05;
        Integer num = C0RG.A0C;
        String name = Thread.currentThread().getName();
        Integer num2 = C0RG.A00;
        c77933ji.A01(c80303o5.A02, null, num, num2, num2, str, name, -1L, j, -1L, j2, -1L, -1L, -1L, -1L, 1L);
    }

    @Override // p000X.C4GS
    public void CEv(String str) throws NumberFormatException {
        String string;
        EnumC275319x enumC275319xA00;
        if (!this.A04) {
            String str2 = this.A03;
            if (str2 == null) {
                Preconditions.checkNotNull(str2);
                throw C0RU.createAndThrow();
            }
            A00(this, str2, System.nanoTime() - this.A01, SystemClock.currentThreadTimeMillis() - this.A00);
            this.A04 = true;
            this.A03 = null;
            return;
        }
        Matcher matcher = AbstractC80353oA.A00.matcher(str);
        if (matcher.matches()) {
            matcher.group(1);
            String strGroup = matcher.group(2);
            if (strGroup == null) {
                strGroup = "";
            }
            String strGroup2 = matcher.group(3);
            matcher.group(4);
            String strGroup3 = matcher.group(5);
            if (strGroup3 == null) {
                strGroup3 = "";
            }
            String strGroup4 = matcher.group(6);
            if (strGroup4 == null) {
                strGroup4 = "";
            }
            int i = Integer.parseInt(strGroup4);
            if (strGroup2 != null) {
                strGroup = strGroup2;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strGroup);
            sb.append("/");
            sb.append(strGroup3);
            sb.append("/");
            sb.append(i);
            string = sb.toString();
        } else {
            string = null;
        }
        this.A03 = string;
        if (string != null) {
            if (this.A02 == null) {
                try {
                    enumC275319xA00 = EnumC275319x.A00(Process.getThreadPriority(Process.myTid()));
                } catch (RuntimeException e) {
                    C3DA.A00(e, "Unable to get thread priority");
                    enumC275319xA00 = null;
                }
                this.A02 = enumC275319xA00;
            }
            this.A01 = System.nanoTime();
            this.A00 = SystemClock.currentThreadTimeMillis();
            this.A04 = false;
        }
    }
}
