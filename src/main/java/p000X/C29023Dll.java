package p000X;

import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dll, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29023Dll extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1443$t = 1;
    public int A00;
    public Object A01;
    public final int A02;
    public final long A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29023Dll(EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, int i, long j) {
        super(2, interfaceC09350Kg);
        this.A04 = ebOneTimeCodeRestoreViewModel;
        this.A03 = j;
        this.A02 = i;
        this.A01 = c4d0;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f1443$t;
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A04;
        if (i != 0) {
            C29023Dll c29023Dll = new C29023Dll(ebOneTimeCodeRestoreViewModel, interfaceC09350Kg, this.A02, this.A03);
            c29023Dll.A01 = obj;
            return c29023Dll;
        }
        long j = this.A03;
        return new C29023Dll(ebOneTimeCodeRestoreViewModel, interfaceC09350Kg, (C4D0) this.A01, this.A02, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC09350Kg interfaceC09350KgCreate;
        if (this.f1443$t != 0) {
            interfaceC09350KgCreate = AbstractC22353AkE.A13(obj2, obj, this);
        } else {
            interfaceC09350KgCreate = create(Integer.valueOf(AnonymousClass001.A01(obj)), (InterfaceC09350Kg) obj2);
        }
        return ((C29023Dll) interfaceC09350KgCreate).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x004f A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA01;
        int i = this.f1443$t;
        C0AY c0ay = C0AY.A02;
        int i2 = this.A00;
        if (i != 0) {
            if (i2 == 0) {
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A04;
                ebOneTimeCodeRestoreViewModel.A0F.updateAndGet(new C28918Dit(c4d0));
                int i3 = this.A02;
                AnonymousClass189 anonymousClass189 = new AnonymousClass189(new C22372AkY(ebOneTimeCodeRestoreViewModel, c4d0, null, 7), AbstractC22355AkG.A0c(new C29023Dll(ebOneTimeCodeRestoreViewModel, null, c4d0, i3, this.A03), new C18A(new C09710Mg(i3, 0, -1), 0)), 0);
                C28967Djl c28967Djl = C28967Djl.A00;
                this.A00 = 1;
                objA01 = anonymousClass189.collect(c28967Djl, this);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            }
            C0AX.A01(obj);
        } else {
            if (i2 == 0) {
                C0AX.A01(obj);
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = (EbOneTimeCodeRestoreViewModel) this.A04;
                int iA00 = (int) (((this.A03 + (this.A02 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)) - C273418w.A00(ebOneTimeCodeRestoreViewModel2.A06)) / 1000);
                if (iA00 >= 0) {
                    AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel2.A0T, AbstractC22352AkD.A0k(iA00));
                } else {
                    ebOneTimeCodeRestoreViewModel2.A0T.D60(null);
                    AbstractC42831uN.A04(null, (C4D0) this.A01);
                }
                this.A00 = 1;
                objA01 = AbstractC43451vZ.A01(this, 1000L);
                if (objA01 == c0ay) {
                }
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29023Dll(EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.A04 = ebOneTimeCodeRestoreViewModel;
        this.A02 = i;
        this.A03 = j;
    }
}
