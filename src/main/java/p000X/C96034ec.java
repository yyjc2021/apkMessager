package p000X;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import java.io.File;

/* renamed from: X.4ec */
/* loaded from: classes4.dex */
public final class C96034ec implements InterfaceC164767mj {
    public int A00;
    public long A01;
    public Context A02;
    public InterfaceC88444Ad A03;
    public InterfaceC881148p A04;
    public AnonymousClass405 A05;
    public C1MW A06;
    public C1MW A07;
    public File A08;
    public File A09;
    public File A0A;
    public Class A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    private synchronized void A00(long j, long j2) {
        if (!this.A0F) {
            Context context = this.A02;
            AbstractC99044jx.A00(new BroadcastReceiver() { // from class: X.4k9
                /* JADX WARN: Removed duplicated region for block: B:72:0x00f6  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // android.content.BroadcastReceiver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onReceive(Context context2, Intent intent) {
                    int i;
                    String strA00;
                    int iA02;
                    int iA01 = C0DX.A01(953715279);
                    if (intent == null) {
                        i = 1926495679;
                    } else {
                        Parcelable parcelableExtra = intent.getParcelableExtra("uploader_service_broadcast_auth_token");
                        if (parcelableExtra != null) {
                            if (context2.getPackageName().equals(((PendingIntent) parcelableExtra).getCreatorPackage())) {
                                Bundle extras = intent.getExtras();
                                int i2 = extras.getInt("job_id", -1);
                                String string = extras.getString("hack_action");
                                boolean z = extras.getBoolean("will_retry");
                                C0SJ c0sjA00 = AbstractC100624mx.A00(extras.getStringArrayList("successful_processes"), extras.getStringArrayList("newest_files_uploaded"));
                                if (i2 == -1) {
                                    throw AnonymousClass001.A0L("jobId = -1");
                                }
                                C96034ec c96034ec = this.A00;
                                if (i2 != c96034ec.A00) {
                                    i = -1536705155;
                                } else if (string != null) {
                                    synchronized (c96034ec) {
                                        if (c96034ec.A0G && "com.facebook.analytics2.logger.UPLOAD_NOW".equals(string)) {
                                            C99174kE.A01().A04(c96034ec.A02, c96034ec.A0H);
                                        }
                                    }
                                    if (!z) {
                                        synchronized (c96034ec) {
                                            String str = c96034ec.A0C;
                                            if (str != null && str.equals(string)) {
                                                c96034ec.A0C = null;
                                            }
                                        }
                                        strA00 = AbstractC056202d.A00();
                                        if (strA00 != null && (iA02 = c0sjA00.A02(strA00)) >= 0) {
                                            File file = (File) c0sjA00.A06(iA02);
                                            try {
                                                synchronized (c96034ec) {
                                                    File file2 = c96034ec.A09;
                                                    if (file == null) {
                                                        if (file2 == null) {
                                                            File file3 = c96034ec.A0A;
                                                            if (file == null ? !(file3 == null || file3.compareTo(file) <= 0) : file3 != null) {
                                                                c96034ec.Blm();
                                                            }
                                                        }
                                                        c96034ec.Blh();
                                                    } else if (file2 == null || file2.compareTo(file) <= 0) {
                                                        File file32 = c96034ec.A0A;
                                                        if (file == null) {
                                                            c96034ec.Blm();
                                                        }
                                                    } else {
                                                        c96034ec.Blh();
                                                    }
                                                    c96034ec.A09 = null;
                                                    c96034ec.A0A = null;
                                                }
                                            } catch (NullPointerException e) {
                                                if (!e.getMessage().contains("Attempt to invoke virtual method 'int com.android.server.job.controllers.JobStatus.getUid()' on a null object reference")) {
                                                    C0DX.A0D(1548969024, iA01, intent);
                                                    throw e;
                                                }
                                                C18960nH.A0S("UploadManager", e, "system error while performing catch-up scheduling");
                                            }
                                        }
                                    }
                                    i = 1945895144;
                                } else {
                                    if (!z) {
                                        C96034ec.A01(c96034ec);
                                        strA00 = AbstractC056202d.A00();
                                        if (strA00 != null) {
                                            File file4 = (File) c0sjA00.A06(iA02);
                                            synchronized (c96034ec) {
                                            }
                                        }
                                    }
                                    i = 1945895144;
                                }
                            } else {
                                i = -1215372482;
                            }
                        }
                    }
                    C0DX.A0D(i, iA01, intent);
                }
            }, context, new Handler(C30081Mc.A00(context).A04(this.A0B.getName()).AJW("JobRanReceiver", this.A05.A03 == C0RG.A01 ? 18 : 19).getLooper()));
            this.A0F = true;
        }
        if (this.A0D && j == 0 && j2 == 0 && this.A0C == null) {
            A02();
        } else if (this.A0C == null) {
            if (!this.A0E) {
                this.A0E = true;
                this.A01 = AbstractC99064jz.A00(this.A02).A01(this.A00);
            }
            if (this.A01 > j) {
                if (j == 0 && j2 == 0) {
                    A02();
                } else {
                    AbstractC99064jz.A00(this.A02).A02(this.A05, null, this.A00, j, j2);
                    this.A01 = j;
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.4ec) */
    public static synchronized void A01(C96034ec c96034ec) {
        synchronized (c96034ec) {
            c96034ec.A01 = Long.MAX_VALUE;
        }
    }

    public synchronized void A02() {
        Context context = this.A02;
        AbstractC99064jz abstractC99064jzA00 = AbstractC99064jz.A00(context);
        int i = this.A00;
        ((C99074k0) abstractC99064jzA00).A01.cancel(i);
        A01(this);
        try {
            this.A0C = "com.facebook.analytics2.logger.UPLOAD_NOW";
            if (C95094ck.A00(context).A01()) {
                try {
                    C99174kE c99174kEA01 = C99174kE.A01();
                    AnonymousClass405 anonymousClass405 = this.A05;
                    c99174kEA01.A03(context, anonymousClass405, "com.facebook.analytics2.logger.UPLOAD_NOW", i, 300000L, this.A0H);
                    this.A0G = true;
                    C80383oE.A00(context).A06(new C99194kG(context, null, null, anonymousClass405, new C99184kF(0L, 0L, "com.facebook.analytics2.logger.UPLOAD_NOW"), "com.facebook.analytics2.logger.UPLOAD_NOW", i), "com.facebook.analytics2.logger.UPLOAD_NOW");
                } catch (IllegalArgumentException e) {
                    throw AnonymousClass001.A0U(e);
                }
            } else {
                C99174kE.A01().A02(context, null, this.A05, new C99184kF(0L, 0L, "com.facebook.analytics2.logger.UPLOAD_NOW"), "com.facebook.analytics2.logger.UPLOAD_NOW", i);
            }
        } catch (Throwable th) {
        }
    }

    @Override // p000X.InterfaceC164767mj
    public void Blh() {
        synchronized (this) {
            this.A09 = this.A08;
        }
        A00((this.A04.AWW() ? this.A06 : this.A07).A02, (this.A04.AWW() ? this.A06 : this.A07).A00);
    }

    @Override // p000X.InterfaceC164767mj
    public void Blm() {
        synchronized (this) {
            this.A0A = this.A08;
        }
        A00((this.A04.AWW() ? this.A06 : this.A07).A03, (this.A04.AWW() ? this.A06 : this.A07).A01);
    }

    @Override // p000X.InterfaceC164767mj
    public void Bln(C1UH c1uh) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164767mj
    public void Blo(C1UH[] c1uhArr, int i, int i2) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164767mj
    public synchronized void Bmo(String str) {
        try {
            this.A09 = null;
            this.A0A = null;
            Context context = this.A02;
            AbstractC99064jz abstractC99064jzA00 = AbstractC99064jz.A00(context);
            int i = this.A00;
            ((C99074k0) abstractC99064jzA00).A01.cancel(i);
            A01(this);
            this.A0C = "com.facebook.analytics2.logger.USER_LOGOUT";
            if (C95094ck.A00(context).A01()) {
                try {
                    C80383oE c80383oEA00 = C80383oE.A00(context);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("user_id", str);
                    c80383oEA00.A06(new C99194kG(context, bundleA0G, null, this.A05, null, "com.facebook.analytics2.logger.USER_LOGOUT", i), "com.facebook.analytics2.logger.USER_LOGOUT");
                } catch (IllegalArgumentException e) {
                    throw AnonymousClass001.A0U(e);
                }
            } else {
                C99174kE c99174kEA01 = C99174kE.A01();
                AnonymousClass405 anonymousClass405 = this.A05;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("user_id", str);
                c99174kEA01.A02(context, bundleA0G2, anonymousClass405, null, "com.facebook.analytics2.logger.USER_LOGOUT", i);
            }
        } catch (Throwable th) {
        }
    }

    @Override // p000X.InterfaceC164767mj
    public /* bridge */ /* synthetic */ void D0W(Object obj) {
        File file = (File) obj;
        synchronized (this) {
            this.A08 = file;
        }
    }

    @Override // p000X.InterfaceC164767mj
    public synchronized void DFy() {
        A02();
    }
}
