package p000X;

import android.content.res.Resources;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65002wy implements C4FL {

    /* renamed from: $t */
    public final int f284$t;
    public final Object A00;

    @NeverInline
    public C65002wy(Object obj, int i) {
        this.f284$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4FL
    public void Br1() throws Resources.NotFoundException {
        switch (this.f284$t) {
            case 0:
                C34491e2 c34491e2 = (C34491e2) this.A00;
                if (c34491e2.A08 != null) {
                    C34491e2.A0A(c34491e2, c34491e2.A0F.A00().A01, false);
                    break;
                }
                break;
            case 1:
                C33891cx c33891cx = (C33891cx) this.A00;
                if (c33891cx.A0B != null) {
                    C33891cx.A0G(c33891cx);
                    break;
                }
                break;
            default:
                MessageRequestsHomeFragment.A06((MessageRequestsHomeFragment) this.A00);
                break;
        }
    }
}
