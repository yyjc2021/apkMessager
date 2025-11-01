package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dlp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29027Dlp extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1447$t;
    public int A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29027Dlp(AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1447$t = i;
        this.A01 = aiBotCreationViewModel;
        if (2 - i != 0) {
            this.A02 = str;
            this.A03 = str2;
        } else {
            this.A03 = str;
            this.A02 = str2;
        }
        this.A04 = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AiBotCreationViewModel aiBotCreationViewModel;
        String str;
        String str2;
        boolean z;
        int i;
        Object obj2;
        boolean z2;
        String str3;
        String str4;
        int i2;
        switch (this.f1447$t) {
            case 0:
                obj2 = this.A01;
                z2 = this.A04;
                str3 = this.A03;
                str4 = this.A02;
                i2 = 0;
                return new C29027Dlp(obj2, str3, str4, interfaceC09350Kg, i2, z2);
            case 1:
                obj2 = this.A01;
                z2 = this.A04;
                str3 = this.A03;
                str4 = this.A02;
                i2 = 1;
                return new C29027Dlp(obj2, str3, str4, interfaceC09350Kg, i2, z2);
            case 2:
                aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                str = this.A03;
                str2 = this.A02;
                z = this.A04;
                i = 2;
                break;
            case 3:
                aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                str = this.A02;
                str2 = this.A03;
                z = this.A04;
                i = 3;
                break;
            default:
                str3 = this.A03;
                obj2 = this.A01;
                z2 = this.A04;
                str4 = this.A02;
                i2 = 4;
                return new C29027Dlp(obj2, str3, str4, interfaceC09350Kg, i2, z2);
        }
        return new C29027Dlp(aiBotCreationViewModel, str, str2, interfaceC09350Kg, i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29027Dlp) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        BSa bSa;
        C0AY c0ay;
        Object objA00;
        Object objA08 = obj;
        switch (this.f1447$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA08);
                    return C0Es.A00;
                }
                C0AX.A01(objA08);
                B5T b5t = (B5T) this.A01;
                C0WF c0wf = AbstractC22353AkE.A0Z(b5t.A05).A0b;
                C29031Dlt c29031Dlt = new C29031Dlt(b5t, this.A03, this.A02, (InterfaceC09350Kg) null, 0, this.A04);
                this.A00 = 1;
                objA00 = C0B1.A00(this, c29031Dlt, c0wf);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA08);
                    return C0Es.A00;
                }
                C0AX.A01(objA08);
                B5T b5t2 = (B5T) this.A01;
                Lifecycle.State state = Lifecycle.State.CREATED;
                C29031Dlt c29031Dlt2 = new C29031Dlt(b5t2, this.A03, this.A02, (InterfaceC09350Kg) null, 1, this.A04);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(b5t2, state, c29031Dlt2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 2:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA08);
                    AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                    C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                    AbstractC22353AkE.A17(aiBotCreationViewModel.A00);
                    String str = this.A03;
                    String str2 = this.A02;
                    this.A00 = 1;
                    objA08 = c26186CWx.A01.A08(c26186CWx.A00, str, str2, this);
                    if (objA08 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA08);
                }
                E69 e69 = (E69) objA08;
                if (e69 instanceof BUs) {
                    C0WC c0wc = ((AiBotCreationViewModel) this.A01).A0N;
                    do {
                        value = c0wc.getValue();
                        bSa = (BSa) value;
                    } while (!c0wc.AH4(value, new BSa(bSa.A01, bSa.A05, bSa.A07, bSa.A00, bSa.A03, bSa.A06, ((BUs) e69).A00.A00, bSa.A08, bSa.A02, bSa.A09)));
                }
                boolean z = this.A04;
                AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A01;
                (z ? aiBotCreationViewModel2.A0U : aiBotCreationViewModel2.A0V).D60(e69);
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA08);
                    return C0Es.A00;
                }
                C0AX.A01(objA08);
                AiBotCreationViewModel aiBotCreationViewModel3 = (AiBotCreationViewModel) this.A01;
                C26186CWx c26186CWx2 = aiBotCreationViewModel3.A08;
                Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel3);
                String str3 = this.A02;
                String str4 = this.A03;
                boolean z2 = this.A04;
                this.A00 = 1;
                objA00 = c26186CWx2.A01.A06(contextA00, c26186CWx2.A00, str3, str4, this, z2);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(objA08);
                    String str5 = this.A03;
                    if (C24750yX.areEqual(str5, "featured_characters")) {
                        C37448Hqp c37448Hqp = (C37448Hqp) this.A01;
                        C42021Jtx c42021Jtx = c37448Hqp.A01;
                        int iOrdinal = c37448Hqp.A02.A04.ordinal();
                        int i5 = 10;
                        if (iOrdinal != 1) {
                            i5 = 3;
                            if (iOrdinal != 3) {
                                i5 = 6;
                            }
                        }
                        boolean z3 = this.A04;
                        String str6 = this.A02;
                        this.A00 = 1;
                        objA00 = C42021Jtx.A04(c42021Jtx, null, str6, this, i5, z3, false);
                    } else {
                        boolean zAreEqual = C24750yX.areEqual(str5, "RECENTS_SECTION_ID");
                        C37448Hqp c37448Hqp2 = (C37448Hqp) this.A01;
                        if (zAreEqual) {
                            C42021Jtx c42021Jtx2 = c37448Hqp2.A01;
                            EnumC39809IvG enumC39809IvG = c37448Hqp2.A02.A05;
                            boolean z4 = this.A04;
                            String str7 = this.A02;
                            this.A00 = 2;
                            objA00 = C42021Jtx.A01(c42021Jtx2, enumC39809IvG, null, str7, this, z4, false);
                        } else {
                            C42021Jtx c42021Jtx3 = c37448Hqp2.A01;
                            int iOrdinal2 = c37448Hqp2.A02.A04.ordinal();
                            int i6 = 10;
                            if (iOrdinal2 != 1) {
                                i6 = 3;
                                if (iOrdinal2 != 3) {
                                    i6 = 6;
                                }
                            }
                            Integer num = C0RG.A00;
                            boolean zA00 = D1I.A00();
                            boolean zA01 = D1I.A01();
                            Integer numA0k = AbstractC22352AkD.A0k(i6);
                            boolean z5 = this.A04;
                            String str8 = this.A02;
                            this.A00 = 3;
                            objA00 = C42021Jtx.A02(c42021Jtx3, numA0k, num, str5, null, str8, this, z5, false, zA00, zA01);
                        }
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA08);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29027Dlp(Object obj, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1447$t = i;
        this.A01 = obj;
        this.A04 = z;
        this.A03 = str;
        this.A02 = str2;
    }
}
