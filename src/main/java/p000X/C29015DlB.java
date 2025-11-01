package p000X;

import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DlB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29015DlB extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1435$t;
    public int A00;
    public final int A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29015DlB(Object obj, String str, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f1435$t = i2;
        this.A02 = obj;
        this.A03 = str;
        this.A01 = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C29015DlB(this.A02, this.A03, interfaceC09350Kg, this.A01, AbstractC22358AkJ.A1Z(this.f1435$t) ? 1 : 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29015DlB) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0WC c0wc;
        C28090DLk c28090DLk;
        if (this.f1435$t == 0) {
            C0AY c0ay = C0AY.A02;
            int i = this.A00;
            if (i == 0) {
                C0AX.A01(obj);
                C23142Axt c23142Axt = (C23142Axt) this.A02;
                InteropAppRepository interopAppRepository = c23142Axt.A03;
                String str = this.A03;
                int i2 = this.A01;
                List list = c23142Axt.A05;
                this.A00 = 1;
                obj = ((CuckooApiManager) C273418w.A0D(interopAppRepository.A01)).A02(str, list, this, i2);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else if (i == 1) {
                C0AX.A01(obj);
            } else if (i != 2) {
                C0AX.A01(obj);
            } else {
                C0AX.A01(obj);
                c0wc = ((C23142Axt) this.A02).A06;
                c28090DLk = C28090DLk.A00;
                this.A00 = 3;
                if (c0wc.emit(c28090DLk, this) == c0ay) {
                    return c0ay;
                }
            }
            if (AnonymousClass001.A1U(obj)) {
                C0WC c0wc2 = ((C23142Axt) this.A02).A06;
                C28091DLl c28091DLl = C28091DLl.A00;
                this.A00 = 2;
                if (c0wc2.emit(c28091DLl, this) == c0ay) {
                    return c0ay;
                }
                c0wc = ((C23142Axt) this.A02).A06;
                c28090DLk = C28090DLk.A00;
                this.A00 = 3;
                if (c0wc.emit(c28090DLk, this) == c0ay) {
                }
            }
        } else {
            if (this.A00 != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            C27600CyN c27600CyN = ((MetaAiRsysSdkRealTimeSession) this.A02).A04;
            String str2 = this.A03;
            if (str2 == null) {
                str2 = "";
            }
            C22385Akl c22385Akl = new C22385Akl(str2, this.A01, 1);
            InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
            if (interfaceC186928qq != null) {
                c22385Akl.invoke(interfaceC186928qq);
            } else {
                C27600CyN.A00(C78333kU.A00, c27600CyN, c22385Akl, "SendUserContextUpdate called before call object is available. Caching the action to execute later");
            }
        }
        return C0Es.A00;
    }
}
