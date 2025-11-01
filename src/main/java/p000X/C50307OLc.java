package p000X;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.mfa.platform.MfaPlatformCreateCredentialHandler;

/* renamed from: X.OLc */
/* loaded from: classes9.dex */
public final class C50307OLc extends C0M7 {

    /* renamed from: $t */
    public final int f3041$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50307OLc(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f3041$t = 0;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C50307OLc) && ((C50307OLc) obj).f3041$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f3041$t) {
            case 0:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return TapGestureDetectorKt.A02(null, null, this, false);
            case 1:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((SearchPersistentStoreSync) this.A03).A05(this, false);
            case 2:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((SearchPersistentStoreSync) this.A03).A06(this, false);
            case 3:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((TaskRepository) this.A03).A07(null, this, false);
            default:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((MfaPlatformCreateCredentialHandler) this.A03).A03(this, false, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50307OLc(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f3041$t = i;
        this.A03 = obj;
    }
}
