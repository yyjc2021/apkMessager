package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Set;

/* renamed from: X.1VF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1VF implements C48v {
    public static final C1VF A00 = new C1VF();

    @Override // p000X.C48v
    public /* synthetic */ Set B6U() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set B8N() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public Set BKn() {
        return C18N.A13("thread_list_inbox");
    }

    @Override // p000X.C48v
    public Set BKo() {
        return AbstractC061004r.A0G(new Integer[]{1, Integer.valueOf(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS)});
    }

    @Override // p000X.C48v
    public String getTag() {
        return "DefaultColdStartTracking";
    }
}
