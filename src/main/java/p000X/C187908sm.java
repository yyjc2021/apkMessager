package p000X;

import android.content.res.Resources;
import android.view.View;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.common.coldstartexperiments.writer.module.FbColdStartExperimentsWriter;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187908sm extends C0L1 implements Function3 {

    /* renamed from: $t */
    public final int f541$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C187908sm(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f541$t = i;
        switch (i) {
            case 0:
                cls = AndroidComposeView.class;
                str = "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z";
                i2 = 0;
                i3 = 3;
                str2 = "startDrag";
                break;
            case 1:
                cls = FbColdStartExperimentsWriter.class;
                str = "report(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V";
                i2 = 0;
                i3 = 3;
                str2 = "report";
                break;
            default:
                cls = C208009u4.class;
                str = "createCallClient(Ljava/lang/String;Lcom/facebook/rsys/callcontext/gen/CallContext;Lcom/facebook/rsys/devxcallagent/gen/DevXAgentCallConfig;)Lcom/facebook/rsys/callmanager/callclient/gen/CallClient;";
                i2 = 0;
                i3 = 3;
                str2 = "createCallClient";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        State stateA00;
        switch (this.f541$t) {
            case 0:
                long j = ((TMv) obj2).A00;
                Resources resources = ((View) this.receiver).getContext().getResources();
                C58757Tc9 c58757Tc9 = new C58757Tc9(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale);
                S3R s3r = new S3R();
                s3r.A01 = c58757Tc9;
                s3r.A00 = j;
                s3r.A02 = (Function1) obj3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw AnonymousClass001.A0R("getClipData");
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                Throwable th = (Throwable) obj3;
                C24750yX.A0G(str, 0);
                C0NH c0nhA0O = C18P.A0O();
                if (th == null) {
                    c0nhA0O.DBI(str, str2);
                } else {
                    c0nhA0O.softReport(str, str2, th);
                }
                return C0Es.A00;
            default:
                String str3 = (String) obj;
                CallContext callContext = (CallContext) obj2;
                boolean zA0V = C24750yX.A0V(str3, callContext);
                C208009u4 c208009u4 = (C208009u4) this.receiver;
                P10 p10 = c208009u4.A03;
                String str4 = p10.A07;
                if (!str3.equals(str4)) {
                    return null;
                }
                C9U2 c9u2 = (C9U2) c208009u4.A05.invoke(obj3);
                C9U6 c9u6 = c208009u4.A04;
                C22687Apn c22687Apn = new C22687Apn(21, p10, c208009u4.A02, c208009u4.A01, c208009u4.A00);
                C21809Aak c21809Aak = C21809Aak.A00;
                C18O.A1L(str4, zA0V ? 1 : 0, c9u2);
                C24750yX.A0G(c21809Aak, 6);
                C8PU c8pu = new C8PU();
                c8pu.A06 = str4;
                c8pu.A02 = callContext;
                c8pu.A01 = c9u2;
                c8pu.A04 = c9u6;
                c8pu.A08 = c22687Apn;
                c8pu.A09 = c21809Aak;
                boolean z = false;
                c8pu.A00 = AbstractC79973nY.A02(str4);
                c8pu.A07 = AnonymousClass016.A00(C0RG.A00, new C191228zL(c8pu, 23));
                AbstractC186988qx abstractC186988qxAZP = c8pu.AZP();
                if (abstractC186988qxAZP != null && (stateA00 = C8QV.A00(abstractC186988qxAZP)) != null && stateA00.callState == 0) {
                    z = true;
                }
                c8pu.A0A = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c8pu;
        }
    }
}
