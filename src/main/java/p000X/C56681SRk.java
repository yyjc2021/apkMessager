package p000X;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import java.util.UUID;

/* renamed from: X.SRk */
/* loaded from: classes11.dex */
public final class C56681SRk extends AbstractC56687SRq {
    public static C56681SRk A00;

    public static String A00(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(AnonymousClass001.A01(obj));
        }
        if (!(obj instanceof Long)) {
            return obj instanceof Boolean ? String.valueOf(obj) : obj instanceof Throwable ? obj.getClass().getCanonicalName() : "-";
        }
        long jAbs = Math.abs(AnonymousClass001.A07(obj));
        if (jAbs < 100) {
            return String.valueOf(obj);
        }
        String str = String.valueOf(obj).charAt(0) != '-' ? "" : "-";
        String strValueOf = String.valueOf(jAbs);
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        int length = strValueOf.length();
        sbA0n.append(Math.round(Math.pow(10.0d, length - 1)));
        sbA0n.append("...");
        sbA0n.append(str);
        return AbstractC50863Ofy.A0u(sbA0n, Math.round(Math.pow(10.0d, length) - 1.0d));
    }

    public final void A0O(TMI tmi, String str) {
        String string = tmi != null ? tmi.toString() : "no hit data";
        String strValueOf = String.valueOf(str);
        A0J(AbstractC44812L6r.A10(strValueOf.length(), "Discarding hit. ", strValueOf), string);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A0P(Object obj, Object obj2, Object obj3, String str, int i) {
        SharedPreferences.Editor editorEdit;
        C1ZW.A02(str);
        C57262Sju c57262Sju = ((TVA) this).A00.A09;
        if (c57262Sju.A03 == null) {
            synchronized (c57262Sju) {
                try {
                    if (c57262Sju.A03 == null) {
                        TRs tRs = c57262Sju.A00;
                        ApplicationInfo applicationInfo = tRs.A00.getApplicationInfo();
                        String processName = C3AH.A01;
                        if (processName == null) {
                            processName = Application.getProcessName();
                            C3AH.A01 = processName;
                        }
                        if (applicationInfo != null) {
                            String str2 = applicationInfo.processName;
                            if (str2 != null) {
                                boolean z = str2.equals(processName);
                                c57262Sju.A03 = Boolean.valueOf(z);
                            }
                        }
                        if ((c57262Sju.A03 == null || !c57262Sju.A03.booleanValue()) && "com.google.android.gms.analytics".equals(processName)) {
                            c57262Sju.A03 = Boolean.TRUE;
                        }
                        if (c57262Sju.A03 == null) {
                            c57262Sju.A03 = Boolean.TRUE;
                            C56681SRk c56681SRk = tRs.A0C;
                            TRs.A01(c56681SRk);
                            TVA.A0F(c56681SRk, "My process not in the list of running processes", 6);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        char c = c57262Sju.A03.booleanValue() ? 'C' : 'c';
        char cCharAt = "01VDIWEA?".charAt(i);
        String str3 = T97.A00;
        String strA0D = TVA.A0D(str, A00(obj), A00(obj2), A00(obj3));
        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str3) + 4 + C18O.A04(strA0D));
        sbA0l.append("3");
        sbA0l.append(cCharAt);
        sbA0l.append(c);
        sbA0l.append(str3);
        String strA0n = C18P.A0n(":", strA0D, sbA0l);
        if (strA0n.length() > 1024) {
            strA0n = strA0n.substring(0, 1024);
        }
        C56678SRh c56678SRh = ((TVA) this).A00.A0D;
        if (c56678SRh != null && ((AbstractC56687SRq) c56678SRh).A00) {
            TL0 tl0 = c56678SRh.A02;
            C56678SRh c56678SRh2 = tl0.A01;
            if (c56678SRh2.A01.getLong(String.valueOf("monitoring").concat(":start"), 0L) == 0) {
                TL0.A00(tl0);
            }
            if (strA0n == null) {
                strA0n = "";
            }
            synchronized (tl0) {
                try {
                    long j = c56678SRh2.A01.getLong(String.valueOf("monitoring").concat(":count"), 0L);
                    if (j <= 0) {
                        editorEdit = c56678SRh2.A01.edit();
                        editorEdit.putString(String.valueOf("monitoring").concat(":value"), strA0n);
                        editorEdit.putLong(String.valueOf("monitoring").concat(":count"), 1L);
                    } else {
                        long j2 = j + 1;
                        boolean zA1S = AbstractC93754aD.A1S(((UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) > (Long.MAX_VALUE / j2) ? 1 : ((UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) == (Long.MAX_VALUE / j2) ? 0 : -1)));
                        editorEdit = c56678SRh2.A01.edit();
                        if (zA1S) {
                            editorEdit.putString(String.valueOf("monitoring").concat(":value"), strA0n);
                        }
                        editorEdit.putLong(String.valueOf("monitoring").concat(":count"), j2);
                    }
                    editorEdit.apply();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
