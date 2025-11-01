package p000X;

import com.facebook.bpf.BpfCounters;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1Rd */
/* loaded from: classes2.dex */
public final class C31091Rd extends AbstractC882549g {
    public static final C06P A00 = new C06P(AbstractC15440fG.A00);

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        C06P c06p = A00;
        HashMap map = new HashMap();
        int i = c06p.A00;
        if (i > -1 && BpfCounters.A00) {
            BpfCounters.getBpfCountersImpl(map, i);
        }
        C31141Ri c31141Ri = new C31141Ri();
        c31141Ri.A00 = map;
        return c31141Ri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C31141Ri c31141Ri = (C31141Ri) obj;
        C31141Ri c31141Ri2 = (C31141Ri) obj2;
        if (c31141Ri != null && c31141Ri2 != null && quickEventImpl.A0C == null && AbstractC15440fG.A00.length() != 0) {
            Map map = c31141Ri.A00;
            int size = map.size();
            String[] strArr = new String[size];
            long[] jArr = new long[size];
            Iterator itA12 = AnonymousClass001.A12(map);
            int i = 0;
            int i2 = 0;
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                strArr[i2] = entryA13.getKey();
                jArr[i2] = AnonymousClass001.A07(entryA13.getValue());
                i2++;
            }
            quickEventImpl.B04().A06("bpf_field_names_start", strArr);
            quickEventImpl.B04().A06("bpf_field_values_start", jArr);
            Map map2 = c31141Ri2.A00;
            int size2 = map2.size();
            String[] strArr2 = new String[size2];
            long[] jArr2 = new long[size2];
            Iterator itA122 = AnonymousClass001.A12(map2);
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                strArr2[i] = entryA132.getKey();
                jArr2[i] = AnonymousClass001.A07(entryA132.getValue());
                i++;
            }
            quickEventImpl.B04().A06("bpf_field_names_stop", strArr2);
            quickEventImpl.B04().A06("bpf_field_values_stop", jArr2);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "bpf_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 32;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C31141Ri.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
