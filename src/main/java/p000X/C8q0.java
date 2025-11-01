package p000X;

import androidx.room.ObservedTableVersions;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.inbox.jewel.data.fetch.MSGRJewelNotificationsGraphqlUtil;

/* renamed from: X.8q0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8q0 extends C0M7 {

    /* renamed from: $t */
    public final int f424$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8q0(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f424$t = i;
        this.A02 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.f424$t;
        this.A01 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((ObservedTableVersions) this.A02).A00(this, null);
            case 1:
                Object objA01 = ((AvatarConfigRepository) this.A02).A01(this);
                return objA01 == C0AY.A02 ? objA01 : new C0AW(objA01);
            default:
                return ((MSGRJewelNotificationsGraphqlUtil) this.A02).A00(null, null, null, this, 0);
        }
    }
}
