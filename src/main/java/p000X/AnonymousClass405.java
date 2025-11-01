package p000X;

import android.os.Bundle;
import java.io.File;

/* renamed from: X.405, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass405 {
    public String A00;
    public final int A01;
    public final File A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;

    public AnonymousClass405(Bundle bundle) throws MLR {
        AnonymousClass406 anonymousClass406 = new AnonymousClass406(bundle);
        String strA00 = anonymousClass406.A00("uploader_class");
        if (strA00 == null) {
            throw new MLR("uploader_class is null or empty");
        }
        String strA002 = anonymousClass406.A00("flexible_sampling_updater");
        String strA003 = anonymousClass406.A00("acs_provider");
        String strA004 = anonymousClass406.A00("privacy_policy");
        String strA005 = anonymousClass406.A00("thread_handler_factory");
        String strA006 = anonymousClass406.A00("upload_job_instrumentation");
        String strA007 = anonymousClass406.A00("priority_dir");
        if (strA007 == null) {
            throw new MLR("priority_dir is null or empty");
        }
        Bundle bundle2 = anonymousClass406.A00;
        int i = bundle2.getInt("network_priority", 0);
        String strA008 = anonymousClass406.A00("marauder_tier");
        if (strA008 == null) {
            throw new MLR("marauder_tier is null or empty");
        }
        int i2 = bundle2.getInt("multi_batch_payload_size", 20000);
        anonymousClass406.A00("ffdb_token");
        String strA009 = anonymousClass406.A00("ffdb_provider");
        this.A0B = strA00;
        this.A08 = strA002;
        this.A07 = strA004;
        this.A09 = strA005;
        this.A0A = strA006;
        this.A02 = new File(strA007);
        this.A03 = C0RG.A00(2)[i];
        this.A06 = strA008;
        this.A01 = i2;
        this.A0C = bundle2.getInt("non_sticky_handling", 0) == 1;
        this.A0D = bundle2.getInt("use_fifo_uploads", 0) == 1;
        this.A04 = anonymousClass406.A00("batch_payload_iterator_factory");
        this.A00 = strA003;
        this.A05 = strA009;
    }

    public Bundle A00(AnonymousClass406 anonymousClass406) {
        String str = this.A0B;
        Bundle bundle = anonymousClass406.A00;
        bundle.putString("uploader_class", str);
        bundle.putString("flexible_sampling_updater", this.A08);
        bundle.putString("privacy_policy", this.A07);
        bundle.putString("thread_handler_factory", this.A09);
        bundle.putString("upload_job_instrumentation", this.A0A);
        bundle.putString("priority_dir", this.A02.getAbsolutePath());
        bundle.putInt("network_priority", this.A03.intValue());
        bundle.putString("marauder_tier", this.A06);
        bundle.putInt("multi_batch_payload_size", this.A01);
        bundle.putInt("non_sticky_handling", this.A0C ? 1 : 0);
        bundle.putInt("use_fifo_uploads", this.A0D ? 1 : 0);
        bundle.putString("batch_payload_iterator_factory", this.A04);
        bundle.putString("acs_provider", this.A00);
        bundle.putString("ffdb_provider", this.A05);
        return bundle;
    }

    public AnonymousClass405(C94964cV c94964cV, File file, int i) {
        String name;
        String name2;
        String name3;
        String name4;
        Class cls = c94964cV.A06;
        if (cls != null) {
            this.A00 = c94964cV.A00.getName();
            this.A0B = cls.getName();
            Class cls2 = c94964cV.A04;
            if (cls2 != null) {
                name = cls2.getName();
            } else {
                name = null;
            }
            this.A08 = name;
            Class cls3 = c94964cV.A03;
            if (cls3 != null) {
                name2 = cls3.getName();
            } else {
                name2 = null;
            }
            this.A07 = name2;
            this.A09 = c94964cV.A07.getName();
            Class cls4 = c94964cV.A05;
            if (cls4 != null) {
                name3 = cls4.getName();
            } else {
                name3 = null;
            }
            this.A0A = name3;
            this.A02 = file;
            this.A03 = c94964cV.A08;
            this.A06 = c94964cV.A09;
            this.A01 = i;
            this.A0C = c94964cV.A0A;
            this.A0D = c94964cV.A0B;
            Class cls5 = c94964cV.A01;
            if (cls5 != null) {
                name4 = cls5.getName();
            } else {
                name4 = null;
            }
            this.A04 = name4;
            Class cls6 = c94964cV.A02;
            this.A05 = cls6 != null ? cls6.getName() : null;
            return;
        }
        throw AnonymousClass001.A0L("uploader required");
    }
}
