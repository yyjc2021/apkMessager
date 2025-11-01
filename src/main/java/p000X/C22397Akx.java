package p000X;

import android.graphics.Paint;
import android.os.Message;
import android.view.View;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akx */
/* loaded from: classes6.dex */
public final class C22397Akx extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f877$t;
    public final int A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22397Akx(int i, int i2) {
        super(1);
        this.f877$t = i2;
        this.A00 = i;
    }

    @NeverInline
    private final void A00(C49412Fr c49412Fr) {
        c49412Fr.A03(C30010E4z.A00, AbstractC22355AkG.A1b(c49412Fr));
        int i = this.A00;
        C26207CYo c26207CYo = new C26207CYo();
        c26207CYo.value = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c49412Fr.A03(new C29999E4o(i), new Object[]{c26207CYo});
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0076  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zCrJ;
        int id;
        ArrayList arrayListA0g;
        int i;
        Boolean boolA0K;
        switch (this.f877$t) {
            case 0:
                zCrJ = ((C56410S5e) obj).CrJ(this.A00);
                return Boolean.valueOf(zCrJ);
            case 1:
                id = ((View) obj).getId();
                zCrJ = id != this.A00;
                return Boolean.valueOf(zCrJ);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 16:
            case 17:
            default:
                AbstractC22352AkD.A1P(obj);
                return Integer.valueOf(this.A00);
            case 7:
            case 8:
            case 9:
                return AbstractC22352AkD.A0f(AbstractC22352AkD.A05(this.A00));
            case 10:
                List list = (List) obj;
                if (list == null) {
                    return null;
                }
                int size = list.size();
                ArrayList arrayListA0u = AnonymousClass001.A0u(size);
                for (int i2 = 0; i2 < size; i2++) {
                    arrayListA0u.add(false);
                }
                arrayListA0g = AbstractC12100Xa.A0g(arrayListA0u);
                i = this.A00;
                boolA0K = AnonymousClass001.A0K();
                arrayListA0g.set(i, boolA0K);
                return arrayListA0g;
            case 11:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    return null;
                }
                arrayListA0g = AnonymousClass001.A0v(collection);
                i = this.A00;
                boolA0K = AbstractC22360AkL.A0l(arrayListA0g.get(i));
                arrayListA0g.set(i, boolA0K);
                return arrayListA0g;
            case 12:
                return Integer.valueOf((((Number) obj).intValue() + 1) % this.A00);
            case 13:
                A00((C49412Fr) obj);
                return C0Es.A00;
            case 14:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                MetaAiVoiceStateApi metaAiVoiceStateApi = (MetaAiVoiceStateApi) InterfaceC186928qq.A00(MetaAiVoiceStateApi.CONVERTER, interfaceC186928qq);
                if (metaAiVoiceStateApi != null) {
                    metaAiVoiceStateApi.sendEvent(this.A00);
                }
                return C0Es.A00;
            case 15:
                id = ((Message) obj).what;
                if (id != this.A00) {
                }
                return Boolean.valueOf(zCrJ);
            case 18:
                AbstractC187758sT abstractC187758sT = (AbstractC187758sT) obj;
                C24750yX.A0G(abstractC187758sT, 0);
                abstractC187758sT.A00 = this.A00;
                return C0Es.A00;
            case 19:
                AbstractC187758sT abstractC187758sT2 = (AbstractC187758sT) obj;
                C24750yX.A0G(abstractC187758sT2, 0);
                abstractC187758sT2.A01 = this.A00;
                return C0Es.A00;
            case 20:
                AbstractC22425AlP abstractC22425AlP = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP, 0);
                abstractC22425AlP.A00 = this.A00;
                return C0Es.A00;
            case 21:
                AbstractC22425AlP abstractC22425AlP2 = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP2, 0);
                abstractC22425AlP2.A01 = this.A00;
                return C0Es.A00;
            case 22:
                AbstractC22425AlP abstractC22425AlP3 = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP3, 0);
                abstractC22425AlP3.A02 = this.A00;
                return C0Es.A00;
            case 23:
                AbstractC22425AlP abstractC22425AlP4 = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP4, 0);
                abstractC22425AlP4.A03 = this.A00;
                return C0Es.A00;
            case 24:
                if (AnonymousClass001.A01(obj) > this.A00) {
                }
                return Boolean.valueOf(zCrJ);
            case 25:
                Paint paint = (Paint) obj;
                C24750yX.A0G(paint, 0);
                paint.setAlpha(this.A00);
                return C0Es.A00;
        }
    }
}
