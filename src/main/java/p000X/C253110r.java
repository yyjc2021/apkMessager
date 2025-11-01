package p000X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.10r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C253110r implements C10V {
    public static final ExecutorC253910z A0F = ExecutorC253910z.A00();
    public Context A00;
    public Handler A01;
    public C251810b A02;
    public C251910c A03;
    public C252010d A04;
    public C252310g A05;
    public C11T A06;
    public C10l A07;
    public C265915u A08;
    public Runnable A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Queue A0D;
    public AtomicBoolean A0E;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.OutputStreamWriter, java.io.Writer] */
    public static void A00(C253110r c253110r) {
        if (c253110r.A02.A07.isEmpty()) {
            return;
        }
        C251910c c251910c = c253110r.A03;
        C251810b c251810b = c253110r.A02;
        String str = "failed to close writer";
        C252310g c252310g = c251910c.A00;
        c252310g.A00(new C10Y("log_event_attempted", 1L));
        File file = c251910c.A01;
        if (!file.exists() && !file.mkdir()) {
            C18960nH.A0E("AnalyticsStorage", "Unable to open analytics storage.");
        }
        File file2 = c251910c.A01;
        UUID uuidRandomUUID = c251810b.A08;
        if (uuidRandomUUID == null) {
            uuidRandomUUID = UUID.randomUUID();
            c251810b.A08 = uuidRandomUUID;
        }
        ?? A0F2 = AnonymousClass001.A0F(file2, AnonymousClass002.A08("%s_%d.batch", AnonymousClass001.A1a(uuidRandomUUID.toString(), c251810b.A00)));
        if (A0F2.exists() && !A0F2.delete()) {
            C18960nH.A0O("AnalyticsStorage", "File %s was not deleted", A0F2);
        }
        c251810b.A01 = System.currentTimeMillis();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream((File) A0F2);
            try {
                try {
                    A0F2 = new OutputStreamWriter(fileOutputStream, "UTF8");
                    try {
                        A0F2.write(c251810b.toString());
                        c252310g.A00(new C10Y("log_event_file_size_in_bytes", r0.length()));
                        c252310g.A00(new C10Y("log_event_succeeded", 1L));
                    } catch (IOException e) {
                        C18960nH.A0R("AnalyticsStorage", e, "failed to write session to file");
                    }
                    try {
                        A0F2.close();
                    } catch (IOException e2) {
                        e = e2;
                        C18960nH.A0R("AnalyticsStorage", e, str);
                        C251810b c251810b2 = c253110r.A02;
                        c251810b2.A07.clear();
                        c251810b2.A00++;
                    }
                } catch (Throwable th) {
                    try {
                        A0F2.close();
                        throw th;
                    } catch (IOException e3) {
                        C18960nH.A0R("AnalyticsStorage", e3, "failed to close writer");
                        throw th;
                    }
                }
            } catch (UnsupportedEncodingException e4) {
                C18960nH.A0R("AnalyticsStorage", e4, "UTF8 encoding is not supported");
                try {
                    fileOutputStream.close();
                } catch (IOException e5) {
                    e = e5;
                    str = "failed to close output stream";
                    C18960nH.A0R("AnalyticsStorage", e, str);
                    C251810b c251810b22 = c253110r.A02;
                    c251810b22.A07.clear();
                    c251810b22.A00++;
                }
            }
        } catch (FileNotFoundException e6) {
            C18960nH.A0L("AnalyticsStorage", "Batch file creation failed %s", e6, A0F2);
        }
        C251810b c251810b222 = c253110r.A02;
        c251810b222.A07.clear();
        c251810b222.A00++;
    }

    public static void A01(C253110r c253110r, Runnable runnable) {
        c253110r.A0D.add(runnable);
        if (c253110r.A0E.compareAndSet(false, true)) {
            A0F.execute(c253110r.A09);
        }
    }

    @Override // p000X.C10V
    public void Cqe(final C10U c10u) {
        boolean z;
        C265915u c265915u = this.A08;
        Map map = c10u.A07;
        if (!map.containsKey(OG9.__redex_internal_original_name)) {
            C11T c11t = c265915u.A00;
            C0Q7[] c0q7Arr = C0Q7.A00;
            if (!((C07920Cv) c11t).getBoolean("LOG_ANALYTICS_EVENTS", false)) {
                C11T c11t2 = c265915u.A00;
                String str = C0Q7.A02.mPrefKey;
                C24750yX.A0G(str, 0);
                z = ((C07920Cv) c11t2).getBoolean(str, false);
            }
            A01(this, new Runnable(c10u, this) { // from class: X.10o
                public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$EventRunnable";
                public C10U A00;
                public final /* synthetic */ C253110r A01;

                {
                    this.A01 = this;
                    this.A00 = c10u;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C253110r c253110r = this.A01;
                    C10U c10u2 = this.A00;
                    ExecutorC253910z executorC253910z = C253110r.A0F;
                    AtomicReference atomicReference = new AtomicReference("");
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    atomicReference.set(((C07920Cv) c253110r.A06).getString("user_id", ""));
                    countDownLatch.countDown();
                    try {
                        AnonymousClass002.A0I(countDownLatch);
                    } catch (InterruptedException e) {
                        C18960nH.A0Q("DefaultAnalyticsLogger", e, "Waiting for user id interrupted");
                    }
                    String str2 = (String) atomicReference.get();
                    if (TextUtils.isEmpty(str2)) {
                        str2 = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    c10u2.A03(str2);
                    c253110r.A02.A07.add(c10u2);
                    Handler handler = c253110r.A01;
                    handler.removeMessages(1);
                    if (c253110r.A02.A07.size() >= 50) {
                        C253110r.A00(c253110r);
                    } else {
                        handler.sendEmptyMessageDelayed(1, 300000L);
                    }
                }
            });
        }
        z = Boolean.parseBoolean(AnonymousClass001.A0c(OG9.__redex_internal_original_name, map));
        if (!z) {
            return;
        }
        A01(this, new Runnable(c10u, this) { // from class: X.10o
            public static final String __redex_internal_original_name = "DefaultAnalyticsLogger$EventRunnable";
            public C10U A00;
            public final /* synthetic */ C253110r A01;

            {
                this.A01 = this;
                this.A00 = c10u;
            }

            @Override // java.lang.Runnable
            public void run() {
                C253110r c253110r = this.A01;
                C10U c10u2 = this.A00;
                ExecutorC253910z executorC253910z = C253110r.A0F;
                AtomicReference atomicReference = new AtomicReference("");
                CountDownLatch countDownLatch = new CountDownLatch(1);
                atomicReference.set(((C07920Cv) c253110r.A06).getString("user_id", ""));
                countDownLatch.countDown();
                try {
                    AnonymousClass002.A0I(countDownLatch);
                } catch (InterruptedException e) {
                    C18960nH.A0Q("DefaultAnalyticsLogger", e, "Waiting for user id interrupted");
                }
                String str2 = (String) atomicReference.get();
                if (TextUtils.isEmpty(str2)) {
                    str2 = ConstantsKt.CAMERA_ID_FRONT;
                }
                c10u2.A03(str2);
                c253110r.A02.A07.add(c10u2);
                Handler handler = c253110r.A01;
                handler.removeMessages(1);
                if (c253110r.A02.A07.size() >= 50) {
                    C253110r.A00(c253110r);
                } else {
                    handler.sendEmptyMessageDelayed(1, 300000L);
                }
            }
        });
    }
}
