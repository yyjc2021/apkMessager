package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", m489f = "JsonTreeReader.kt", i = {}, m490l = {115}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.Rdm */
/* loaded from: classes10.dex */
public final class C55247Rdm extends C0V6 implements Function3 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C51126OkY this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55247Rdm(InterfaceC09350Kg interfaceC09350Kg, C51126OkY c51126OkY) {
        super(3, interfaceC09350Kg);
        this.this$0 = c51126OkY;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C55247Rdm c55247Rdm = new C55247Rdm((InterfaceC09350Kg) obj3, this.this$0);
        c55247Rdm.L$0 = obj;
        return c55247Rdm.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C11040So c11040So = (C11040So) this.L$0;
        byte bA05 = this.this$0.A01.A05();
        if (bA05 == 1) {
            return C51126OkY.A02(this.this$0, true);
        }
        if (bA05 == 0) {
            return C51126OkY.A02(this.this$0, false);
        }
        if (bA05 == 6) {
            C51126OkY c51126OkY = this.this$0;
            this.label = 1;
            Object objA00 = C51126OkY.A00(c11040So, this, c51126OkY);
            return objA00 == c0ay ? c0ay : objA00;
        }
        C51126OkY c51126OkY2 = this.this$0;
        if (bA05 == 8) {
            return C51126OkY.A01(c51126OkY2);
        }
        AbstractC1518178l.A02("Can't begin reading element, unexpected token", c51126OkY2.A01);
        throw C0RU.createAndThrow();
    }
}
