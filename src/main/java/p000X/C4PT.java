package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import com.facebook.analytics2.logger.GooglePlayUploadService;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.gcmcompat.OneoffTask;
import redex.C$StoreFenceHelper;

/* renamed from: X.4PT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4PT extends AbstractC99064jz {
    public ComponentName A00;
    public Context A01;

    @Override // p000X.AbstractC99064jz
    public long A01(int i) {
        return Long.MAX_VALUE;
    }

    @Override // p000X.AbstractC99064jz
    public void A02(AnonymousClass405 anonymousClass405, String str, int i, long j, long j2) {
        Context context = this.A01;
        synchronized (GooglePlayUploadService.class) {
            GooglePlayUploadService.A01(context);
            long j3 = j / 1000;
            long j4 = j2 / 1000;
            if (j2 < j) {
                C18960nH.A0P("GooglePlay-MaxDelay", "MaxDelayms(%d) < MinDelayms(%d)", Long.valueOf(j2), Long.valueOf(j));
            }
            if (j3 >= j4) {
                j4 = 1 + j3;
            }
            Bundle bundleA0G = C18N.A0G();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (str != null) {
                bundleA0G.putString("action", str);
            }
            bundleA0G.putInt("__VERSION_CODE", BuildConstants.A01());
            String name = GooglePlayUploadService.class.getName();
            String strA0V = AbstractC10760Rg.A0V("analytics2-gcm-", i);
            String str2 = anonymousClass405.A0B;
            if (str2 != null) {
                bundleA0G.putString("uploader_class", str2);
            }
            String str3 = anonymousClass405.A08;
            if (str3 != null) {
                bundleA0G.putString("flexible_sampling_updater", str3);
            }
            String str4 = anonymousClass405.A07;
            if (str4 != null) {
                bundleA0G.putString("privacy_policy", str4);
            }
            String str5 = anonymousClass405.A09;
            if (str5 != null) {
                bundleA0G.putString("thread_handler_factory", str5);
            }
            String str6 = anonymousClass405.A0A;
            if (str6 != null) {
                bundleA0G.putString("upload_job_instrumentation", str6);
            }
            String absolutePath = anonymousClass405.A02.getAbsolutePath();
            if (absolutePath != null) {
                bundleA0G.putString("priority_dir", absolutePath);
            }
            bundleA0G.putInt("network_priority", anonymousClass405.A03.intValue());
            String str7 = anonymousClass405.A06;
            if (str7 != null) {
                bundleA0G.putString("marauder_tier", str7);
            }
            bundleA0G.putInt("multi_batch_payload_size", anonymousClass405.A01);
            bundleA0G.putInt("non_sticky_handling", anonymousClass405.A0C ? 1 : 0);
            bundleA0G.putInt("use_fifo_uploads", anonymousClass405.A0D ? 1 : 0);
            String str8 = anonymousClass405.A04;
            if (str8 != null) {
                bundleA0G.putString("batch_payload_iterator_factory", str8);
            }
            String str9 = anonymousClass405.A00;
            if (str9 != null) {
                bundleA0G.putString("acs_provider", str9);
            }
            String str10 = anonymousClass405.A05;
            if (str10 != null) {
                bundleA0G.putString("ffdb_provider", str10);
            }
            boolean z = GooglePlayUploadService.A01;
            if (name == null) {
                throw AnonymousClass001.A0L("Must provide an endpoint for this task by calling setService(ComponentName).");
            }
            OneoffTask.A01(strA0V);
            OneoffTask.A00(bundleA0G);
            if (j3 == -1 || j4 == -1) {
                throw AnonymousClass001.A0L("Must specify an execution window using setExecutionWindow.");
            }
            if (j3 < 0 || j4 < 0) {
                throw AnonymousClass001.A0L("Window start and end cannot be negative.");
            }
            if (j3 >= j4) {
                throw AnonymousClass001.A0L("Window start must be shorter than window end.");
            }
            OneoffTask oneoffTask = new OneoffTask();
            oneoffTask.A03 = bundleA0G;
            oneoffTask.A00 = 0;
            oneoffTask.A07 = false;
            oneoffTask.A04 = name;
            oneoffTask.A05 = strA0V;
            oneoffTask.A06 = true;
            oneoffTask.A08 = z;
            oneoffTask.A02 = j3;
            oneoffTask.A01 = j4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            GooglePlayUploadService.A03(context, oneoffTask, i);
            GooglePlayUploadService.A01 = true;
        }
    }
}
