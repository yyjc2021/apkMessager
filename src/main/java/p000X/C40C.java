package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Parcelable;
import android.os.Process;
import com.facebook.analytics2.logger.interfaces.DefaultFFDBProvider;
import com.facebook.analytics2.logger.interfaces.DefaultFalcoAcsProvider;
import com.facebook.analytics2.logger.legacy.uploader.PrivacyControlledUploader;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import com.facebook.media.attachment.Kaleidoscope;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.40C */
/* loaded from: classes3.dex */
public final class C40C extends Handler {
    public PrivacyControlledUploader A00;
    public C40U A01;
    public Iterator A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Context A06;
    public final C0SJ A07;
    public final C40E A08;
    public final AnonymousClass408 A09;
    public final C4Z6 A0A;
    public final HandlerThread A0B;
    public final boolean A0C;
    public static final AnonymousClass067 A0E = AnonymousClass067.A00();
    public static final C40D A0D = new C40D();

    public C40C(Context context, HandlerThread handlerThread, AnonymousClass408 anonymousClass408, C4Z6 c4z6) {
        super(handlerThread.getLooper());
        this.A07 = new C0SJ(2);
        this.A03 = false;
        this.A05 = false;
        this.A08 = new C40E(this);
        this.A06 = context;
        this.A0B = handlerThread;
        this.A09 = anonymousClass408;
        this.A0A = c4z6;
        this.A0C = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8, types: [android.app.PendingIntent] */
    private void A00() {
        Parcelable parcelable;
        String str;
        AbstractC12320Yq.A01("exitStateMachine");
        try {
            Context context = this.A06;
            AnonymousClass408 anonymousClass408 = this.A09;
            int i = anonymousClass408.A00;
            String str2 = anonymousClass408.A02;
            boolean z = this.A04;
            C0SJ c0sj = this.A07;
            if (i == -1) {
                throw AnonymousClass001.A0L("jobId = -1");
            }
            Intent intent = new Intent("com.facebook.analytics2.action.UPLOAD_JOB_RAN").setPackage(context.getPackageName());
            Bundle bundle = new Bundle();
            bundle.putInt("job_id", i);
            bundle.putString("hack_action", str2);
            bundle.putBoolean("will_retry", z);
            int size = c0sj.size();
            ArrayList arrayList = new ArrayList(size);
            ArrayList arrayList2 = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                File file = (File) c0sj.A06(i2);
                arrayList.add(c0sj.A04(i2));
                arrayList2.add(file != null ? file.getAbsolutePath() : null);
            }
            bundle.putStringArrayList("successful_processes", arrayList);
            bundle.putStringArrayList("newest_files_uploaded", arrayList2);
            Intent intentPutExtras = intent.putExtras(bundle);
            Intent intent2 = new Intent("com.facebook.analytics2.action.UPLOAD_JOB_RAN.token");
            intent2.setPackage(context.getPackageName());
            int broadcast = 0;
            try {
                int i3 = Build.VERSION.SDK_INT;
                int i4 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                if (i3 >= 30) {
                    i4 = 1140850688;
                }
                broadcast = PendingIntent.getBroadcast(context, 0, intent2, i4);
                parcelable = broadcast;
            } catch (SecurityException e) {
                PackageManager packageManager = context.getPackageManager();
                String packageName = context.getPackageName();
                int iMyUid = Process.myUid();
                String nameForUid = packageManager.getNameForUid(iMyUid);
                int callingUid = Binder.getCallingUid();
                String nameForUid2 = packageManager.getNameForUid(callingUid);
                Iterator<PackageInfo> it = packageManager.getInstalledPackages(broadcast).iterator();
                while (true) {
                    parcelable = null;
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    PackageInfo next = it.next();
                    if (next.applicationInfo.uid == iMyUid) {
                        str = next.packageName;
                        break;
                    }
                }
                C18960nH.A0O("UploadServiceBus", "%s, ctx_pm=%s, uid=%d, uid_pn=%s, calling_uid=%d, calling_uid_pn=%s, pi_pn=%s", e.getMessage(), packageName, Integer.valueOf(iMyUid), nameForUid, Integer.valueOf(callingUid), nameForUid2, str);
            }
            try {
                context.sendBroadcast(intentPutExtras.putExtra("uploader_service_broadcast_auth_token", parcelable));
            } catch (RuntimeException e2) {
                if (e2 instanceof SecurityException) {
                    C18960nH.A0J("UploadServiceBus", "Analytics2 not allowed in this application.", e2);
                } else {
                    Throwable cause = e2.getCause();
                    if (cause == null) {
                        throw e2;
                    }
                    while (cause.getCause() != null) {
                        cause = cause.getCause();
                    }
                    if (!(cause instanceof DeadObjectException)) {
                        throw e2;
                    }
                    C18960nH.A0H("UploadServiceBus", "Failed to send broadcast. Handler may have died", e2);
                }
            }
            this.A0A.C3v();
            if (this.A0C) {
                this.A0B.quit();
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    public synchronized void A01() {
        if (!this.A05) {
            this.A05 = true;
            sendMessage(obtainMessage(1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00c1 A[Catch: all -> 0x0179, TryCatch #1 {all -> 0x0179, blocks: (B:93:0x0021, B:95:0x0029, B:96:0x002c, B:100:0x0046, B:106:0x005b, B:108:0x0065, B:109:0x006a, B:111:0x0079, B:112:0x007f, B:114:0x008f, B:116:0x0093, B:117:0x009f, B:119:0x00a3, B:120:0x00af, B:122:0x00b3, B:125:0x00c6, B:127:0x00d3, B:128:0x00dc, B:131:0x00ea, B:134:0x0104, B:136:0x011b, B:137:0x0126, B:138:0x0144, B:133:0x00f8, B:140:0x014a, B:145:0x0178, B:124:0x00c1, B:130:0x00e7, B:144:0x0164), top: B:152:0x000b, inners: #0, #2, #3 }] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        C40D c40d;
        SamplingPolicyConfig samplingPolicyConfig;
        C44P defaultFalcoAcsProvider;
        if (this.A03) {
            return;
        }
        int i = message.what;
        try {
            if (i == 1) {
                AbstractC12320Yq.A01("doInit");
                AnonymousClass405 anonymousClass405 = this.A09.A01;
                String str = anonymousClass405.A0B;
                try {
                    Context context = this.A06;
                    C30081Mc c30081McA00 = C30081Mc.A00(context);
                    InterfaceC89934Hl interfaceC89934Hl = (InterfaceC89934Hl) C30081Mc.A01(c30081McA00, str, c30081McA00.A05);
                    if (interfaceC89934Hl != null) {
                        String str2 = anonymousClass405.A07;
                        if (str2 != null) {
                            C30081Mc c30081McA002 = C30081Mc.A00(context);
                            c40d = (C40D) C30081Mc.A02(c30081McA002, str2, c30081McA002.A06);
                        } else {
                            c40d = A0D;
                        }
                        String str3 = anonymousClass405.A08;
                        if (str3 != null) {
                            C30081Mc c30081McA003 = C30081Mc.A00(context);
                            samplingPolicyConfig = (SamplingPolicyConfig) C30081Mc.A02(c30081McA003, str3, c30081McA003.A03);
                        } else {
                            samplingPolicyConfig = null;
                        }
                        String str4 = anonymousClass405.A05;
                        if (str4 != null) {
                            C30081Mc c30081McA004 = C30081Mc.A00(context);
                            C4JX defaultFFDBProvider = (C4JX) C30081Mc.A02(c30081McA004, str4, c30081McA004.A02);
                            if (defaultFFDBProvider == null) {
                                defaultFFDBProvider = new DefaultFFDBProvider();
                            }
                            C40F c40f = new C40F(context, A0E, samplingPolicyConfig, anonymousClass405.A06);
                            String str5 = anonymousClass405.A04;
                            if (str5 != null) {
                                C30081Mc c30081McA005 = C30081Mc.A00(context);
                                C30081Mc.A02(c30081McA005, str5, c30081McA005.A01);
                            }
                            File file = anonymousClass405.A02;
                            C40E c40e = this.A08;
                            int i2 = anonymousClass405.A01;
                            String str6 = anonymousClass405.A00;
                            try {
                                try {
                                    C30081Mc c30081McA006 = C30081Mc.A00(context);
                                    defaultFalcoAcsProvider = (C44P) C30081Mc.A01(c30081McA006, str6, c30081McA006.A00);
                                } catch (NullPointerException e) {
                                    C18960nH.A0J("UploadJobHandler", "ACS provider init failed", e);
                                    defaultFalcoAcsProvider = new DefaultFalcoAcsProvider();
                                }
                                C40I c40i = new C40I(defaultFalcoAcsProvider, c40f, c40e, file, defaultFFDBProvider.Ani(), i2, defaultFFDBProvider.BDw(), anonymousClass405.A0D);
                                this.A02 = c40i;
                                PrivacyControlledUploader privacyControlledUploader = this.A00;
                                if (privacyControlledUploader == null) {
                                    privacyControlledUploader = new PrivacyControlledUploader();
                                    privacyControlledUploader.A01 = interfaceC89934Hl;
                                    privacyControlledUploader.A00 = c40d;
                                    this.A00 = privacyControlledUploader;
                                } else {
                                    privacyControlledUploader.A00 = c40d;
                                    privacyControlledUploader.A01 = interfaceC89934Hl;
                                }
                                C4JX c4jx = defaultFFDBProvider;
                                this.A01 = new C40U(new C4Z7() { // from class: X.40T
                                    @Override // p000X.C4Z7
                                    public void C4Z(IOException iOException) {
                                        C40C c40c = this.A00;
                                        c40c.sendMessage(c40c.obtainMessage(5, iOException));
                                    }

                                    @Override // p000X.C4Z7
                                    public void onSuccess() {
                                        C40C c40c = this.A00;
                                        c40c.sendMessage(c40c.obtainMessage(2));
                                    }
                                }, privacyControlledUploader, c4jx, samplingPolicyConfig, anonymousClass405.A03, c40i);
                                c40i.hasNext();
                                sendMessage(obtainMessage(2));
                            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                                this.A0A.Ceb(false);
                                A00();
                            }
                        }
                    }
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                    this.A0A.Ceb(false);
                    A00();
                    throw new RuntimeException(AbstractC10760Rg.A0Z("Failed to create instance of ", str), e3);
                }
            } else {
                if (i != 2) {
                    if (i == 3) {
                        this.A03 = true;
                    } else if (i == 4) {
                        AbstractC12320Yq.A01("doNoMoreInput");
                        this.A0A.Ceb(false);
                    } else {
                        if (i != 5) {
                            throw AbstractC10760Rg.A03(AbstractC93724aA.A00(119), i);
                        }
                        Object obj = message.obj;
                        AbstractC12320Yq.A01("doUploadFailure");
                        if (C18960nH.A01.BYv(3)) {
                            obj.toString();
                        }
                        this.A04 = true;
                        this.A0A.Ceb(true);
                    }
                    A00();
                    return;
                }
                AbstractC12320Yq.A01("doMaybeUploadNext");
                C40U c40u = this.A01;
                if (c40u.A00.hasNext()) {
                    c40u.A00();
                } else {
                    sendMessage(obtainMessage(4));
                }
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
