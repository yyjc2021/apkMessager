package p000X;

import android.database.ContentObserver;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.DmN */
/* loaded from: classes6.dex */
public final class C29056DmN extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f1476$t;
    public Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29056DmN(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.f1476$t = 15;
    }

    @NeverInline
    public static AnonymousClass189 A00(Object obj, Object obj2, int i) {
        return new AnonymousClass189(new C29056DmN(obj, null, i), obj2, 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C29056DmN c29056DmN;
        Object obj4;
        int i;
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj3;
        switch (this.f1476$t) {
            case 0:
                obj4 = this.A00;
                i = 0;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 1:
                obj4 = this.A00;
                i = 1;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 2:
                obj4 = this.A00;
                i = 2;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 3:
                obj4 = this.A00;
                i = 3;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 4:
                obj4 = this.A00;
                i = 4;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 5:
                obj4 = this.A00;
                i = 5;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 6:
                obj4 = this.A00;
                i = 6;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 7:
                obj4 = this.A00;
                i = 7;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 8:
                obj4 = this.A00;
                i = 8;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 9:
                obj4 = this.A00;
                i = 9;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 10:
                obj4 = this.A00;
                i = 10;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 11:
                obj4 = this.A00;
                i = 11;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 12:
                obj4 = this.A00;
                i = 12;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 13:
                obj4 = this.A00;
                i = 13;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 14:
                obj4 = this.A00;
                i = 14;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 15:
                c29056DmN = new C29056DmN(interfaceC09350Kg);
                c29056DmN.A00 = obj2;
                break;
            case 16:
                obj4 = this.A00;
                i = 16;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 17:
                obj4 = this.A00;
                i = 17;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            case 18:
                obj4 = this.A00;
                i = 18;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
            default:
                obj4 = this.A00;
                i = 19;
                c29056DmN = new C29056DmN(obj4, interfaceC09350Kg, i);
                break;
        }
        return c29056DmN.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        Object value;
        BR9 br9;
        C0K4 c0k4;
        C0K4 c0k42;
        int i = this.f1476$t;
        C0AX.A01(obj);
        switch (i) {
            case 0:
                C28358DWb c28358DWb = (C28358DWb) this.A00;
                int i2 = C28358DWb.A0c;
                AbstractC22356AkH.A0d(c28358DWb).A08(false);
                break;
            case 1:
                C28358DWb c28358DWb2 = (C28358DWb) this.A00;
                int i3 = C28358DWb.A0c;
                c0k42 = c28358DWb2.A0O;
                ((DAV) c0k42.getValue()).A06(null);
                break;
            case 2:
                C28358DWb c28358DWb3 = (C28358DWb) this.A00;
                int i4 = C28358DWb.A0c;
                c0k4 = c28358DWb3.A0O;
                ((DAV) c0k4.getValue()).A05(null);
                break;
            case 3:
                DWZ dwz = (DWZ) this.A00;
                int i5 = DWZ.A0Z;
                c0k42 = dwz.A0O;
                ((DAV) c0k42.getValue()).A06(null);
                break;
            case 4:
                DWZ dwz2 = (DWZ) this.A00;
                int i6 = DWZ.A0Z;
                c0k4 = dwz2.A0O;
                ((DAV) c0k4.getValue()).A05(null);
                break;
            case 5:
                C28357DWa c28357DWa = (C28357DWa) this.A00;
                int i7 = C28357DWa.A0a;
                c0k42 = c28357DWa.A0M;
                ((DAV) c0k42.getValue()).A06(null);
                break;
            case 6:
                C28357DWa c28357DWa2 = (C28357DWa) this.A00;
                int i8 = C28357DWa.A0a;
                c0k4 = c28357DWa2.A0M;
                ((DAV) c0k4.getValue()).A05(null);
                break;
            case 7:
                C0WC c0wc = ((CW3) this.A00).A09;
                while (!c0wc.AH4(c0wc.getValue(), new C23961BSy(false, 1))) {
                }
                break;
            case 8:
                AbstractC22356AkH.A1U(((C23088Awu) this.A00).A0A, C18N.A0g());
                break;
            case 9:
                ((InterfaceC89424Fb) this.A00).AGG(null);
                break;
            case 10:
                MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl = ((C27338Csx) this.A00).A00;
                if (mDCoreThreadMetadataSubscriptionImpl != null) {
                    mDCoreThreadMetadataSubscriptionImpl.A0B.ADv(null);
                    C27545Cx7 c27545Cx7 = mDCoreThreadMetadataSubscriptionImpl.A05;
                    C27077CoU c27077CoU = mDCoreThreadMetadataSubscriptionImpl.A07;
                    C24750yX.A0G(c27077CoU, 0);
                    c27545Cx7.A04.remove(c27077CoU);
                }
                function0 = ((C27338Csx) this.A00).A04;
                function0.invoke();
                break;
            case 11:
                C23139Axq c23139Axq = (C23139Axq) this.A00;
                AbstractC22356AkH.A0g(c23139Axq).A00.A01(C0RG.A0N, null, null, c23139Axq.A07, null, 4L, 22L);
                C23139Axq c23139Axq2 = (C23139Axq) this.A00;
                C0WC c0wc2 = c23139Axq2.A0D;
                do {
                    value = c0wc2.getValue();
                    br9 = (BR9) value;
                } while (!c0wc2.AH4(value, BR9.A00(null, br9.A02, c23139Axq2.A01.getString(2132034530), br9.A00, br9.A04)));
            case 12:
                C26171CVt c26171CVt = (C26171CVt) this.A00;
                int i9 = c26171CVt.A00 - 1;
                c26171CVt.A00 = i9;
                if (i9 == 0) {
                    C78333kU.A00.A04("SessionAudioLevelsProvider", "No more collectors. Stopping audio level updates.", null);
                    InterfaceC880948m interfaceC880948m = ((C26171CVt) this.A00).A06;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    ((C26171CVt) this.A00).A06 = null;
                    break;
                }
                break;
            case 13:
                if (((C27350CtC) this.A00).A03.decrementAndGet() == 0) {
                    C27350CtC c27350CtC = (C27350CtC) this.A00;
                    ContentObserver contentObserver = c27350CtC.A00;
                    if (contentObserver != null) {
                        c27350CtC.A02.getContentResolver().unregisterContentObserver(contentObserver);
                    }
                    C27350CtC c27350CtC2 = (C27350CtC) this.A00;
                    c27350CtC2.A00 = null;
                    Function0 function02 = c27350CtC2.A01;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    ((C27350CtC) this.A00).A01 = null;
                    break;
                }
                break;
            case 14:
                C5O0 c5o0 = (C5O0) this.A00;
                C5O0.A00(c5o0, "AdaptableFlow_onCompletion", new C187248rS(c5o0, 20));
                break;
            case 15:
                Throwable th = (Throwable) this.A00;
                if (th != null) {
                    th.getMessage();
                    break;
                }
                break;
            case 16:
                function0 = (Function0) this.A00;
                function0.invoke();
                break;
            case 17:
                JTa jTa = (JTa) this.A00;
                C42882KPe c42882KPe = jTa.A00;
                if (c42882KPe != null) {
                    jTa.A02.Cpk(c42882KPe);
                }
                jTa.A00 = null;
                break;
            default:
                C42017Jtt c42017Jtt = ((WriteSuggestionsRepository) this.A00).A03;
                C42017Jtt.A03(c42017Jtt, "query_end");
                C42017Jtt.A02(c42017Jtt, "query_end");
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29056DmN(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f1476$t = i;
        this.A00 = obj;
    }
}
