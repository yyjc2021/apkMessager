package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.os.PersistableBundle;
import android.util.Base64;
import com.facebook.location.platform.api.Location;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;

/* renamed from: X.TnA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59370TnA implements InterfaceC60113U8o {
    public Context A00;
    public SZe A01;
    public InterfaceC60209UDo A02;

    @Override // p000X.InterfaceC60113U8o
    public void Cts(AbstractC57228SjF abstractC57228SjF, int i, boolean z) {
        Context context = this.A00;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(this.A00.getPackageName().getBytes(Charset.forName("UTF-8")));
        SRC src = (SRC) abstractC57228SjF;
        adler32.update(src.A01.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(TKU.A00(src.A00));
        adler32.update(byteBufferAllocate.array());
        byte[] bArr = src.A02;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        return;
                    }
                }
            }
        }
        Cursor cursorRawQuery = C59371TnB.A00((C59371TnB) this.A02).rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{src.A01, String.valueOf(TKU.A00(src.A00))});
        try {
            Long lValueOf = Long.valueOf(cursorRawQuery.moveToNext() ? cursorRawQuery.getLong(0) : 0L);
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            SZe sZe = this.A01;
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            SU6 su6 = src.A00;
            SRF srf = (SRF) sZe;
            long jBJb = jLongValue - srf.A00.BJb();
            SRE sre = (SRE) ((AbstractC56861SZd) srf.A01.get(su6));
            long j = sre.A00;
            builder.setMinimumLatency(Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * r14))), jBJb), sre.A01));
            Set set = ((SRE) ((AbstractC56861SZd) srf.A01.get(su6))).A02;
            builder.setRequiredNetworkType(set.contains(SU7.NETWORK_UNMETERED) ? 2 : 1);
            if (set.contains(SU7.DEVICE_CHARGING)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(SU7.DEVICE_IDLE)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", src.A01);
            persistableBundle.putInt("priority", TKU.A00(su6));
            byte[] bArr2 = src.A02;
            if (bArr2 != null) {
                persistableBundle.putString(Location.EXTRAS, Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            srf.A00.BJb();
            srf.A01.get(su6);
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }
}
