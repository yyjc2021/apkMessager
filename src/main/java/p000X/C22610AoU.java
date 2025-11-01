package p000X;

import androidx.lifecycle.SavedStateHandle;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.AoU */
/* loaded from: classes6.dex */
public final class C22610AoU implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f988$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C22610AoU(String str, Object obj, int i) {
        this.f988$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0037  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA03;
        Object next;
        switch (this.f988$t) {
            case 0:
                if (C24750yX.areEqual(obj, C141376jT.A00) && (objA03 = AbstractC22357AkI.A0H(((AvatarCoinFlipRepository) this.A00).A01).A03(DIK.A00, this.A01, null, interfaceC09350Kg, new String[0])) == C0AY.A02) {
                    return objA03;
                }
                break;
            case 15:
                ((C4C0) this.A00).A05(new C42271tO(AnonymousClass001.A01(obj), this.A01));
                break;
            case 16:
                if (C43307Kcp.A01(8, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp = (C43307Kcp) interfaceC09350Kg;
                    int i = c43307Kcp.A00;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c43307Kcp.A00 = i - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 8);
                    }
                    Object obj2 = c43307Kcp.A02;
                    C0AY c0ay = C0AY.A02;
                    int i2 = c43307Kcp.A00;
                    if (i2 == 0) {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        Iterator itA10 = AbstractC22353AkE.A10(obj);
                        while (true) {
                            if (itA10.hasNext()) {
                                next = itA10.next();
                                if (C24750yX.areEqual(((BQK) next).A04, this.A01)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        c43307Kcp.A00 = 1;
                        if (interfaceC17470kT.emit(next, c43307Kcp) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                        break;
                    }
                }
                break;
            default:
                ((SavedStateHandle) this.A00).set(this.A01, obj);
                break;
        }
        return C0Es.A00;
    }
}
