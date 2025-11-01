package p000X;

import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.callclient.gen.CallClient;
import com.facebook.rsys.callmanager.gen.Call;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8sl */
/* loaded from: classes5.dex */
public final class C187898sl extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f540$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C187898sl(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f540$t = i;
        switch (i) {
            case 0:
                cls = C0X2.class;
                str = "commit(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;)V";
                i2 = 1;
                i3 = 2;
                str2 = "commit";
                break;
            case 1:
                cls = C0X2.class;
                str = "commitNow(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;)V";
                i2 = 1;
                i3 = 2;
                str2 = "commitNow";
                break;
            case 2:
                cls = C8SP.class;
                str = "createCallClient(Ljava/lang/String;Lcom/facebook/rsys/callcontext/gen/CallContext;)Lcom/facebook/rsys/callmanager/callclient/gen/CallClient;";
                i2 = 0;
                i3 = 2;
                str2 = "createCallClient";
                break;
            case 3:
                cls = C8SP.class;
                str = "setupCall(Lcom/facebook/rsys/callmanager/gen/Call;Lcom/facebook/rsys/callmanager/callclient/gen/CallClient;)V";
                i2 = 0;
                i3 = 2;
                str2 = "setupCall";
                break;
            default:
                cls = C8SP.class;
                str = "onCallAddedImpl(Lcom/facebook/rsys/callmanager/gen/Call;Lcom/facebook/rsys/callmanager/callclient/gen/CallClient;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onCallAddedImpl";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f540$t) {
            case 0:
                boolean zA1U = AnonymousClass001.A1U(obj);
                Function1 function1 = (Function1) obj2;
                C24750yX.A0G(function1, 1);
                C0A7 c0a7 = new C0A7((C0X0) this.receiver);
                function1.invoke(c0a7);
                if (!zA1U) {
                    c0a7.A06();
                    break;
                } else {
                    c0a7.A07();
                    break;
                }
            case 1:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                Function1 function12 = (Function1) obj2;
                C24750yX.A0G(function12, 1);
                C0A7 c0a72 = new C0A7((C0X0) this.receiver);
                function12.invoke(c0a72);
                if (!zA1U2) {
                    c0a72.A08();
                    break;
                } else {
                    c0a72.A09();
                    break;
                }
            case 2:
                String str = (String) obj;
                CallContext callContext = (CallContext) obj2;
                C24750yX.A0I(str, callContext);
                return C8SP.A00((C8SP) this.receiver, callContext, str);
            case 3:
                Call call = (Call) obj;
                C24750yX.A0G(call, 0);
                C8SP.A02((C8SP) this.receiver, (CallClient) obj2, call);
                break;
            default:
                Call call2 = (Call) obj;
                C24750yX.A0G(call2, 0);
                C8SP.A01((C8SP) this.receiver, (CallClient) obj2, call2);
                break;
        }
        return C0Es.A00;
    }
}
