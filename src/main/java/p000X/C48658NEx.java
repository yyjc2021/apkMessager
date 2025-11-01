package p000X;

import com.facebook.payments.auth.dynamicdescriptor.DynamicDescriptorMainActivity;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.NEx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48658NEx {
    public static volatile C48658NEx A02;
    public MG2 A00 = MG2.FLOW_START_STEP;
    public final List A01 = AnonymousClass001.A0t();

    public static C48658NEx A00() {
        if (A02 == null) {
            synchronized (C48658NEx.class) {
                if (A02 == null) {
                    A02 = new C48658NEx();
                }
            }
        }
        return A02;
    }

    public synchronized void A01(MG2 mg2) {
        if (mg2 != this.A00) {
            this.A00 = mg2;
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                DynamicDescriptorMainActivity dynamicDescriptorMainActivity = ((C47789MoI) it.next()).A00;
                dynamicDescriptorMainActivity.A0C = mg2;
                DynamicDescriptorMainActivity.A1D(dynamicDescriptorMainActivity);
                DynamicDescriptorMainActivity.A1A(dynamicDescriptorMainActivity);
                DynamicDescriptorMainActivity.A1E(dynamicDescriptorMainActivity, AbstractC93744aC.A1X(dynamicDescriptorMainActivity.A0C, MG2.INPUT_CODE_STEP));
                DynamicDescriptorMainActivity.A1B(dynamicDescriptorMainActivity);
                DynamicDescriptorMainActivity.A1C(dynamicDescriptorMainActivity);
            }
        }
    }
}
