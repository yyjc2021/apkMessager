package p000X;

import com.facebook.messaging.encryptedbackups.passkey.util.EbApiResultExtensionsKt;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableKt;

/* renamed from: X.Dkk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28994Dkk extends C0M7 {

    /* renamed from: $t */
    public final int f1414$t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28994Dkk(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1414$t = i;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C28994Dkk) && ((C28994Dkk) obj).f1414$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1414$t;
        this.A01 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return EbApiResultExtensionsKt.A00(null, this);
            case 1:
                return RepositoryHelperKt.A03(null, null, this);
            case 2:
                return AnchoredDraggableKt.A00(this, null, null);
            default:
                return AbstractC43451vZ.A03(this);
        }
    }
}
